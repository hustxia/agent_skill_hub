package com.agent_skill_hub.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.agent_skill_hub.dto.EvalTaskPageDTO;
import com.agent_skill_hub.dto.EvalTaskSaveDTO;
import com.agent_skill_hub.service.EvalTaskService;
import com.agent_skill_hub.entity.EvalTask;
import com.agent_skill_hub.vo.EvalTaskVO;
import com.agent_skill_hub.common.result.Result;
import com.agent_skill_hub.common.exception.BusinessException;
import com.agent_skill_hub.common.log.Log;
import org.springframework.jdbc.core.JdbcTemplate;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import java.util.ArrayList;
import java.util.List;
import java.util.LinkedHashMap;
import java.util.Map;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.math.BigDecimal;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * 评测任务 Controller
 */
@io.swagger.v3.oas.annotations.tags.Tag(name = "评测任务管理", description = "评测任务管理")
@RestController
@RequestMapping("/eval_task")
public class EvalTaskController {

    // Service 注入无条件保留（理由见 import 区注释）
    @Autowired
    private EvalTaskService evalTaskService;
    @Autowired
    private com.agent_skill_hub.common.util.DictTexts dictTexts;
    // <gen:begin key="controller-body">
    @Autowired
    private JdbcTemplate jdbcTemplate;

@Operation(summary = "分页查询评测任务")
@PostMapping("/page")
public Result<Page<EvalTaskVO>> page(@RequestBody EvalTaskPageDTO dto) {
    Page<EvalTask> page = new Page<>(dto.getPageNum(), dto.getPageSize());
    LambdaQueryWrapper<EvalTask> wrapper = new LambdaQueryWrapper<>();
        wrapper.orderByDesc(EvalTask::getId);
    evalTaskService.page(page, wrapper);
    Page<EvalTaskVO> voPage = new Page<>();
    BeanUtils.copyProperties(page, voPage);
    List<EvalTaskVO> records = page.getRecords().stream()
            .map(e -> {
                EvalTaskVO vo = new EvalTaskVO();
                BeanUtils.copyProperties(e, vo);
                return vo;
            })
            .toList();
    voPage.setRecords(records);
    return Result.ok(voPage);
}

@Operation(summary = "关联下拉选项（通用，按 ref_table 远程搜索）")
@GetMapping("/options")
public Result<List<Map<String, Object>>> options(@RequestParam("refTable") String refTable,
                                                @RequestParam(value = "label", required = false) String label,
                                                @RequestParam(value = "keyword", required = false) String keyword) {
    if (refTable == null || !refTable.matches("[A-Za-z0-9_]+")) {
        throw new BusinessException(400, "非法关联表名");
    }
    String labelCol = label == null || !label.matches("[A-Za-z0-9_]+") ? "name" : label;
    String base = "SELECT id, " + labelCol + " AS label FROM " + refTable;
    String like = keyword == null || keyword.isBlank() ? null : "%" + keyword.trim() + "%";
    // 无关键字是「列表页翻译 ID 为名称」，要一次拉够；有关键字是下拉搜索，20 条足够
    int limit = like == null ? 500 : 20;
    String sql = base + " WHERE deleted = 0" + (like == null ? "" : " AND " + labelCol + " LIKE ?")
            + " ORDER BY id DESC LIMIT " + limit;
    try {
        return Result.ok(like == null
                ? jdbcTemplate.queryForList(sql)
                : jdbcTemplate.queryForList(sql, like));
    } catch (Exception e) {
        // 关联表没有 deleted 列（如关联表）时降级为不带软删条件
        String fallback = base + (like == null ? "" : " WHERE " + labelCol + " LIKE ?")
                + " ORDER BY id DESC LIMIT " + limit;
        return Result.ok(like == null
                ? jdbcTemplate.queryForList(fallback)
                : jdbcTemplate.queryForList(fallback, like));
    }
}

@Operation(summary = "导出评测任务 Excel（按查询条件过滤；不传条件导出全部）")
@PostMapping("/export")
public ResponseEntity<byte[]> export(@RequestBody(required = false) EvalTaskPageDTO query) throws IOException {
    // 复用列表页的筛选口径：导出的行必须和用户在页面上看到的一致，
    // 否则「筛出 20 条、导出 2000 条」会被当成 bug。
    LambdaQueryWrapper<EvalTask> wrapper = new LambdaQueryWrapper<>();
    if (query != null) {
    }
    wrapper.orderByDesc(EvalTask::getId);
    List<EvalTask> rows = evalTaskService.list(wrapper);
    try (Workbook wb = new XSSFWorkbook(); ByteArrayOutputStream bos = new ByteArrayOutputStream()) {
        Sheet sheet = wb.createSheet("评测任务");
        Row header = sheet.createRow(0);
        header.createCell(0).setCellValue("任务名称");
        header.createCell(1).setCellValue("评测集");
        header.createCell(2).setCellValue("技能版本");
        header.createCell(3).setCellValue("评测模型");
        header.createCell(4).setCellValue("任务状态");
        header.createCell(5).setCellValue("开始时间");
        header.createCell(6).setCellValue("结束时间");
        header.createCell(7).setCellValue("综合得分");
        int rowIndex = 1;
        for (EvalTask e : rows) {
            Row row = sheet.createRow(rowIndex++);
            row.createCell(0).setCellValue(cellText(e.getTaskName()));
            row.createCell(1).setCellValue(cellNum(e.getDatasetId()));
            row.createCell(2).setCellValue(cellText(e.getSkillVersion()));
            row.createCell(3).setCellValue(cellText(e.getModelName()));
            // 字典列导出中文标签，与页面显示一致；null 写空串，不能落成字面量 "null"
            row.createCell(4).setCellValue(e.getStatus() == null ? "" : dictTexts.label("sys_status", String.valueOf(e.getStatus())));
            row.createCell(5).setCellValue(cellText(e.getStartTime()));
            row.createCell(6).setCellValue(cellText(e.getEndTime()));
            row.createCell(7).setCellValue(cellNum(e.getScore()));
        }
        wb.write(bos);
        String fileName = URLEncoder.encode("评测任务.xlsx", StandardCharsets.UTF_8).replace("+", "%20");
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename*=UTF-8''" + fileName)
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(bos.toByteArray());
    }
}

@Operation(summary = "根据ID查询评测任务")
@GetMapping("/{id}")
public Result<EvalTaskVO> getById(@PathVariable("id") Long id) {
    EvalTask entity = evalTaskService.getById(id);
    if (entity == null) {
        return Result.ok(null);
    }
    EvalTaskVO vo = new EvalTaskVO();
    BeanUtils.copyProperties(entity, vo);
    return Result.ok(vo);
}

@Operation(summary = "新增评测任务")
@Log(title = "评测任务", type = "INSERT")
@PostMapping
public Result<Void> add(@Valid @RequestBody EvalTaskSaveDTO dto) {
    EvalTask entity = new EvalTask();
    BeanUtils.copyProperties(dto, entity);
    evalTaskService.save(entity);
    return Result.ok();
}

@Operation(summary = "修改评测任务")
@Log(title = "评测任务", type = "UPDATE")
@PutMapping
public Result<Void> update(@Valid @RequestBody EvalTaskSaveDTO dto) {
    EvalTask entity = new EvalTask();
    BeanUtils.copyProperties(dto, entity);
    evalTaskService.updateById(entity);
    return Result.ok();
}

@Operation(summary = "删除评测任务")
@Log(title = "评测任务", type = "DELETE")
@DeleteMapping("/{id}")
public Result<Void> delete(@PathVariable("id") Long id) {
    evalTaskService.removeById(id);
    return Result.ok();
}
    // <gen:end key="controller-body">

    private static String cellText(Object value) {
        return value == null ? "" : String.valueOf(value);
    }

    private static double cellNum(Object value) {
        return value instanceof Number number ? number.doubleValue() : 0D;
    }

    private static String text(Row row, Integer col) {
        if (col == null || row == null) {
            return null;
        }
        String value = cellText(row.getCell(col)).trim();
        return value.isEmpty() ? null : value;
    }
    // ===== 以下为手写区：自定义接口写在这里，重新生成不会被覆盖 =====
}