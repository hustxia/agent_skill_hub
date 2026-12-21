package com.agent_skill_hub.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.agent_skill_hub.dto.CallStatPageDTO;
import com.agent_skill_hub.dto.CallStatSaveDTO;
import com.agent_skill_hub.service.CallStatService;
import com.agent_skill_hub.entity.CallStat;
import com.agent_skill_hub.vo.CallStatVO;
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
 * 调用统计 Controller
 */
@io.swagger.v3.oas.annotations.tags.Tag(name = "调用统计管理", description = "调用统计管理")
@RestController
@RequestMapping("/call_stat")
public class CallStatController {

    // Service 注入无条件保留（理由见 import 区注释）
    @Autowired
    private CallStatService callStatService;
    // <gen:begin key="controller-body">

@Operation(summary = "分页查询调用统计")
@PostMapping("/page")
public Result<Page<CallStatVO>> page(@RequestBody CallStatPageDTO dto) {
    Page<CallStat> page = new Page<>(dto.getPageNum(), dto.getPageSize());
    LambdaQueryWrapper<CallStat> wrapper = new LambdaQueryWrapper<>();
        wrapper.orderByDesc(CallStat::getId);
    callStatService.page(page, wrapper);
    Page<CallStatVO> voPage = new Page<>();
    BeanUtils.copyProperties(page, voPage);
    List<CallStatVO> records = page.getRecords().stream()
            .map(e -> {
                CallStatVO vo = new CallStatVO();
                BeanUtils.copyProperties(e, vo);
                return vo;
            })
            .toList();
    voPage.setRecords(records);
    return Result.ok(voPage);
}

@Operation(summary = "导出调用统计 Excel（按查询条件过滤；不传条件导出全部）")
@PostMapping("/export")
public ResponseEntity<byte[]> export(@RequestBody(required = false) CallStatPageDTO query) throws IOException {
    // 复用列表页的筛选口径：导出的行必须和用户在页面上看到的一致，
    // 否则「筛出 20 条、导出 2000 条」会被当成 bug。
    LambdaQueryWrapper<CallStat> wrapper = new LambdaQueryWrapper<>();
    if (query != null) {
    }
    wrapper.orderByDesc(CallStat::getId);
    List<CallStat> rows = callStatService.list(wrapper);
    try (Workbook wb = new XSSFWorkbook(); ByteArrayOutputStream bos = new ByteArrayOutputStream()) {
        Sheet sheet = wb.createSheet("调用统计");
        Row header = sheet.createRow(0);
        header.createCell(0).setCellValue("统计日期");
        header.createCell(1).setCellValue("技能");
        header.createCell(2).setCellValue("调用次数");
        header.createCell(3).setCellValue("成功次数");
        header.createCell(4).setCellValue("失败次数");
        header.createCell(5).setCellValue("平均耗时");
        int rowIndex = 1;
        for (CallStat e : rows) {
            Row row = sheet.createRow(rowIndex++);
            row.createCell(0).setCellValue(cellText(e.getStatDate()));
            row.createCell(1).setCellValue(cellNum(e.getSkillId()));
            row.createCell(2).setCellValue(cellNum(e.getCallCount()));
            row.createCell(3).setCellValue(cellNum(e.getSuccessCount()));
            row.createCell(4).setCellValue(cellNum(e.getFailCount()));
            row.createCell(5).setCellValue(cellNum(e.getAvgLatency()));
        }
        wb.write(bos);
        String fileName = URLEncoder.encode("调用统计.xlsx", StandardCharsets.UTF_8).replace("+", "%20");
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename*=UTF-8''" + fileName)
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(bos.toByteArray());
    }
}

@Operation(summary = "根据ID查询调用统计")
@GetMapping("/{id}")
public Result<CallStatVO> getById(@PathVariable("id") Long id) {
    CallStat entity = callStatService.getById(id);
    if (entity == null) {
        return Result.ok(null);
    }
    CallStatVO vo = new CallStatVO();
    BeanUtils.copyProperties(entity, vo);
    return Result.ok(vo);
}

@Operation(summary = "新增调用统计")
@Log(title = "调用统计", type = "INSERT")
@PostMapping
public Result<Void> add(@RequestBody CallStatSaveDTO dto) {
    CallStat entity = new CallStat();
    BeanUtils.copyProperties(dto, entity);
    callStatService.save(entity);
    return Result.ok();
}

@Operation(summary = "修改调用统计")
@Log(title = "调用统计", type = "UPDATE")
@PutMapping
public Result<Void> update(@RequestBody CallStatSaveDTO dto) {
    CallStat entity = new CallStat();
    BeanUtils.copyProperties(dto, entity);
    callStatService.updateById(entity);
    return Result.ok();
}

@Operation(summary = "删除调用统计")
@Log(title = "调用统计", type = "DELETE")
@DeleteMapping("/{id}")
public Result<Void> delete(@PathVariable("id") Long id) {
    callStatService.removeById(id);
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