package com.agent_skill_hub.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.agent_skill_hub.dto.PromptVariablePageDTO;
import com.agent_skill_hub.dto.PromptVariableSaveDTO;
import com.agent_skill_hub.service.PromptVariableService;
import com.agent_skill_hub.entity.PromptVariable;
import com.agent_skill_hub.vo.PromptVariableVO;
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
 * 模板变量 Controller
 */
@io.swagger.v3.oas.annotations.tags.Tag(name = "模板变量管理", description = "模板变量管理")
@RestController
@RequestMapping("/prompt_variable")
public class PromptVariableController {

    // Service 注入无条件保留（理由见 import 区注释）
    @Autowired
    private PromptVariableService promptVariableService;
    // <gen:begin key="controller-body">
    @Autowired
    private JdbcTemplate jdbcTemplate;

@Operation(summary = "分页查询模板变量")
@PostMapping("/page")
public Result<Page<PromptVariableVO>> page(@RequestBody PromptVariablePageDTO dto) {
    Page<PromptVariable> page = new Page<>(dto.getPageNum(), dto.getPageSize());
    LambdaQueryWrapper<PromptVariable> wrapper = new LambdaQueryWrapper<>();
        wrapper.orderByDesc(PromptVariable::getId);
    promptVariableService.page(page, wrapper);
    Page<PromptVariableVO> voPage = new Page<>();
    BeanUtils.copyProperties(page, voPage);
    List<PromptVariableVO> records = page.getRecords().stream()
            .map(e -> {
                PromptVariableVO vo = new PromptVariableVO();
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

@Operation(summary = "导出模板变量 Excel（按查询条件过滤；不传条件导出全部）")
@PostMapping("/export")
public ResponseEntity<byte[]> export(@RequestBody(required = false) PromptVariablePageDTO query) throws IOException {
    // 复用列表页的筛选口径：导出的行必须和用户在页面上看到的一致，
    // 否则「筛出 20 条、导出 2000 条」会被当成 bug。
    LambdaQueryWrapper<PromptVariable> wrapper = new LambdaQueryWrapper<>();
    if (query != null) {
    }
    wrapper.orderByDesc(PromptVariable::getId);
    List<PromptVariable> rows = promptVariableService.list(wrapper);
    try (Workbook wb = new XSSFWorkbook(); ByteArrayOutputStream bos = new ByteArrayOutputStream()) {
        Sheet sheet = wb.createSheet("模板变量");
        Row header = sheet.createRow(0);
        header.createCell(0).setCellValue("模板");
        header.createCell(1).setCellValue("变量名");
        header.createCell(2).setCellValue("变量类型");
        header.createCell(3).setCellValue("默认值");
        header.createCell(4).setCellValue("是否必填");
        header.createCell(5).setCellValue("变量说明");
        int rowIndex = 1;
        for (PromptVariable e : rows) {
            Row row = sheet.createRow(rowIndex++);
            row.createCell(0).setCellValue(cellNum(e.getTemplateId()));
            row.createCell(1).setCellValue(cellText(e.getVarName()));
            row.createCell(2).setCellValue(cellText(e.getVarType()));
            row.createCell(3).setCellValue(cellText(e.getDefaultValue()));
            row.createCell(4).setCellValue(cellNum(e.getIsRequired()));
            row.createCell(5).setCellValue(cellText(e.getDescription()));
        }
        wb.write(bos);
        String fileName = URLEncoder.encode("模板变量.xlsx", StandardCharsets.UTF_8).replace("+", "%20");
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename*=UTF-8''" + fileName)
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(bos.toByteArray());
    }
}

@Operation(summary = "根据ID查询模板变量")
@GetMapping("/{id}")
public Result<PromptVariableVO> getById(@PathVariable("id") Long id) {
    PromptVariable entity = promptVariableService.getById(id);
    if (entity == null) {
        return Result.ok(null);
    }
    PromptVariableVO vo = new PromptVariableVO();
    BeanUtils.copyProperties(entity, vo);
    return Result.ok(vo);
}

@Operation(summary = "新增模板变量")
@Log(title = "模板变量", type = "INSERT")
@PostMapping
public Result<Void> add(@Valid @RequestBody PromptVariableSaveDTO dto) {
    PromptVariable entity = new PromptVariable();
    BeanUtils.copyProperties(dto, entity);
    promptVariableService.save(entity);
    return Result.ok();
}

@Operation(summary = "修改模板变量")
@Log(title = "模板变量", type = "UPDATE")
@PutMapping
public Result<Void> update(@Valid @RequestBody PromptVariableSaveDTO dto) {
    PromptVariable entity = new PromptVariable();
    BeanUtils.copyProperties(dto, entity);
    promptVariableService.updateById(entity);
    return Result.ok();
}

@Operation(summary = "删除模板变量")
@Log(title = "模板变量", type = "DELETE")
@DeleteMapping("/{id}")
public Result<Void> delete(@PathVariable("id") Long id) {
    promptVariableService.removeById(id);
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