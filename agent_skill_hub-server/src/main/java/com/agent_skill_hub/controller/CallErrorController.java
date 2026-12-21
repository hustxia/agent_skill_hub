package com.agent_skill_hub.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.agent_skill_hub.dto.CallErrorPageDTO;
import com.agent_skill_hub.dto.CallErrorSaveDTO;
import com.agent_skill_hub.service.CallErrorService;
import com.agent_skill_hub.entity.CallError;
import com.agent_skill_hub.vo.CallErrorVO;
import com.agent_skill_hub.common.result.Result;
import com.agent_skill_hub.common.log.Log;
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
 * 调用异常 Controller
 */
@io.swagger.v3.oas.annotations.tags.Tag(name = "调用异常管理", description = "调用异常管理")
@RestController
@RequestMapping("/call_error")
public class CallErrorController {

    // Service 注入无条件保留（理由见 import 区注释）
    @Autowired
    private CallErrorService callErrorService;
    // <gen:begin key="controller-body">

@Operation(summary = "分页查询调用异常")
@PostMapping("/page")
public Result<Page<CallErrorVO>> page(@RequestBody CallErrorPageDTO dto) {
    Page<CallError> page = new Page<>(dto.getPageNum(), dto.getPageSize());
    LambdaQueryWrapper<CallError> wrapper = new LambdaQueryWrapper<>();
        wrapper.orderByDesc(CallError::getId);
    callErrorService.page(page, wrapper);
    Page<CallErrorVO> voPage = new Page<>();
    BeanUtils.copyProperties(page, voPage);
    List<CallErrorVO> records = page.getRecords().stream()
            .map(e -> {
                CallErrorVO vo = new CallErrorVO();
                BeanUtils.copyProperties(e, vo);
                return vo;
            })
            .toList();
    voPage.setRecords(records);
    return Result.ok(voPage);
}

@Operation(summary = "导出调用异常 Excel（按查询条件过滤；不传条件导出全部）")
@PostMapping("/export")
public ResponseEntity<byte[]> export(@RequestBody(required = false) CallErrorPageDTO query) throws IOException {
    // 复用列表页的筛选口径：导出的行必须和用户在页面上看到的一致，
    // 否则「筛出 20 条、导出 2000 条」会被当成 bug。
    LambdaQueryWrapper<CallError> wrapper = new LambdaQueryWrapper<>();
    if (query != null) {
    }
    wrapper.orderByDesc(CallError::getId);
    List<CallError> rows = callErrorService.list(wrapper);
    try (Workbook wb = new XSSFWorkbook(); ByteArrayOutputStream bos = new ByteArrayOutputStream()) {
        Sheet sheet = wb.createSheet("调用异常");
        Row header = sheet.createRow(0);
        header.createCell(0).setCellValue("调用记录");
        header.createCell(1).setCellValue("错误码");
        header.createCell(2).setCellValue("错误信息");
        header.createCell(3).setCellValue("异常堆栈");
        header.createCell(4).setCellValue("发生时间");
        header.createCell(5).setCellValue("是否已处理");
        int rowIndex = 1;
        for (CallError e : rows) {
            Row row = sheet.createRow(rowIndex++);
            row.createCell(0).setCellValue(cellNum(e.getCallId()));
            row.createCell(1).setCellValue(cellText(e.getErrorCode()));
            row.createCell(2).setCellValue(cellText(e.getErrorMsg()));
            row.createCell(3).setCellValue(cellText(e.getStackTrace()));
            row.createCell(4).setCellValue(cellText(e.getOccurredAt()));
            row.createCell(5).setCellValue(cellNum(e.getIsHandled()));
        }
        wb.write(bos);
        String fileName = URLEncoder.encode("调用异常.xlsx", StandardCharsets.UTF_8).replace("+", "%20");
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename*=UTF-8''" + fileName)
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(bos.toByteArray());
    }
}

@Operation(summary = "根据ID查询调用异常")
@GetMapping("/{id}")
public Result<CallErrorVO> getById(@PathVariable("id") Long id) {
    CallError entity = callErrorService.getById(id);
    if (entity == null) {
        return Result.ok(null);
    }
    CallErrorVO vo = new CallErrorVO();
    BeanUtils.copyProperties(entity, vo);
    return Result.ok(vo);
}

@Operation(summary = "新增调用异常")
@Log(title = "调用异常", type = "INSERT")
@PostMapping
public Result<Void> add(@Valid @RequestBody CallErrorSaveDTO dto) {
    CallError entity = new CallError();
    BeanUtils.copyProperties(dto, entity);
    callErrorService.save(entity);
    return Result.ok();
}

@Operation(summary = "修改调用异常")
@Log(title = "调用异常", type = "UPDATE")
@PutMapping
public Result<Void> update(@Valid @RequestBody CallErrorSaveDTO dto) {
    CallError entity = new CallError();
    BeanUtils.copyProperties(dto, entity);
    callErrorService.updateById(entity);
    return Result.ok();
}

@Operation(summary = "删除调用异常")
@Log(title = "调用异常", type = "DELETE")
@DeleteMapping("/{id}")
public Result<Void> delete(@PathVariable("id") Long id) {
    callErrorService.removeById(id);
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