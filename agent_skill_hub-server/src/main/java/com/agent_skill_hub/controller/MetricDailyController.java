package com.agent_skill_hub.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.agent_skill_hub.dto.MetricDailyPageDTO;
import com.agent_skill_hub.dto.MetricDailySaveDTO;
import com.agent_skill_hub.service.MetricDailyService;
import com.agent_skill_hub.entity.MetricDaily;
import com.agent_skill_hub.vo.MetricDailyVO;
import com.agent_skill_hub.common.result.Result;
import com.agent_skill_hub.common.log.Log;
import io.swagger.v3.oas.annotations.Operation;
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
import org.springframework.web.bind.annotation.RestController;
import java.util.ArrayList;
import java.util.List;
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
 * 每日指标 Controller
 */
@io.swagger.v3.oas.annotations.tags.Tag(name = "每日指标管理", description = "每日指标管理")
@RestController
@RequestMapping("/metric_daily")
public class MetricDailyController {

    // Service 注入无条件保留（理由见 import 区注释）
    @Autowired
    private MetricDailyService metricDailyService;
    // <gen:begin key="controller-body">

@Operation(summary = "分页查询每日指标")
@PostMapping("/page")
public Result<Page<MetricDailyVO>> page(@RequestBody MetricDailyPageDTO dto) {
    Page<MetricDaily> page = new Page<>(dto.getPageNum(), dto.getPageSize());
    LambdaQueryWrapper<MetricDaily> wrapper = new LambdaQueryWrapper<>();
        wrapper.orderByDesc(MetricDaily::getId);
    metricDailyService.page(page, wrapper);
    Page<MetricDailyVO> voPage = new Page<>();
    BeanUtils.copyProperties(page, voPage);
    List<MetricDailyVO> records = page.getRecords().stream()
            .map(e -> {
                MetricDailyVO vo = new MetricDailyVO();
                BeanUtils.copyProperties(e, vo);
                return vo;
            })
            .toList();
    voPage.setRecords(records);
    return Result.ok(voPage);
}

@Operation(summary = "导出每日指标 Excel（按查询条件过滤；不传条件导出全部）")
@PostMapping("/export")
public ResponseEntity<byte[]> export(@RequestBody(required = false) MetricDailyPageDTO query) throws IOException {
    // 复用列表页的筛选口径：导出的行必须和用户在页面上看到的一致，
    // 否则「筛出 20 条、导出 2000 条」会被当成 bug。
    LambdaQueryWrapper<MetricDaily> wrapper = new LambdaQueryWrapper<>();
    if (query != null) {
    }
    wrapper.orderByDesc(MetricDaily::getId);
    List<MetricDaily> rows = metricDailyService.list(wrapper);
    try (Workbook wb = new XSSFWorkbook(); ByteArrayOutputStream bos = new ByteArrayOutputStream()) {
        Sheet sheet = wb.createSheet("每日指标");
        Row header = sheet.createRow(0);
        header.createCell(0).setCellValue("统计日期");
        header.createCell(1).setCellValue("新增技能数");
        header.createCell(2).setCellValue("活跃智能体数");
        header.createCell(3).setCellValue("总调用量");
        header.createCell(4).setCellValue("成功率");
        header.createCell(5).setCellValue("平均耗时");
        int rowIndex = 1;
        for (MetricDaily e : rows) {
            Row row = sheet.createRow(rowIndex++);
            row.createCell(0).setCellValue(cellText(e.getStatDate()));
            row.createCell(1).setCellValue(cellNum(e.getNewSkills()));
            row.createCell(2).setCellValue(cellNum(e.getActiveAgents()));
            row.createCell(3).setCellValue(cellNum(e.getTotalCalls()));
            row.createCell(4).setCellValue(cellNum(e.getSuccessRate()));
            row.createCell(5).setCellValue(cellNum(e.getAvgLatency()));
        }
        wb.write(bos);
        String fileName = URLEncoder.encode("每日指标.xlsx", StandardCharsets.UTF_8).replace("+", "%20");
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename*=UTF-8''" + fileName)
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(bos.toByteArray());
    }
}

@Operation(summary = "根据ID查询每日指标")
@GetMapping("/{id}")
public Result<MetricDailyVO> getById(@PathVariable("id") Long id) {
    MetricDaily entity = metricDailyService.getById(id);
    if (entity == null) {
        return Result.ok(null);
    }
    MetricDailyVO vo = new MetricDailyVO();
    BeanUtils.copyProperties(entity, vo);
    return Result.ok(vo);
}

@Operation(summary = "新增每日指标")
@Log(title = "每日指标", type = "INSERT")
@PostMapping
public Result<Void> add(@RequestBody MetricDailySaveDTO dto) {
    MetricDaily entity = new MetricDaily();
    BeanUtils.copyProperties(dto, entity);
    metricDailyService.save(entity);
    return Result.ok();
}

@Operation(summary = "修改每日指标")
@Log(title = "每日指标", type = "UPDATE")
@PutMapping
public Result<Void> update(@RequestBody MetricDailySaveDTO dto) {
    MetricDaily entity = new MetricDaily();
    BeanUtils.copyProperties(dto, entity);
    metricDailyService.updateById(entity);
    return Result.ok();
}

@Operation(summary = "删除每日指标")
@Log(title = "每日指标", type = "DELETE")
@DeleteMapping("/{id}")
public Result<Void> delete(@PathVariable("id") Long id) {
    metricDailyService.removeById(id);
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