package com.agent_skill_hub.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.agent_skill_hub.dto.PromptTemplatePageDTO;
import com.agent_skill_hub.dto.PromptTemplateSaveDTO;
import com.agent_skill_hub.service.PromptTemplateService;
import com.agent_skill_hub.entity.PromptTemplate;
import com.agent_skill_hub.vo.PromptTemplateVO;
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
 * 提示词模板 Controller
 */
@io.swagger.v3.oas.annotations.tags.Tag(name = "提示词模板管理", description = "提示词模板管理")
@RestController
@RequestMapping("/prompt_template")
public class PromptTemplateController {

    // Service 注入无条件保留（理由见 import 区注释）
    @Autowired
    private PromptTemplateService promptTemplateService;
    @Autowired
    private com.agent_skill_hub.common.util.DictTexts dictTexts;
    // <gen:begin key="controller-body">

@Operation(summary = "分页查询提示词模板")
@PostMapping("/page")
public Result<Page<PromptTemplateVO>> page(@RequestBody PromptTemplatePageDTO dto) {
    Page<PromptTemplate> page = new Page<>(dto.getPageNum(), dto.getPageSize());
    LambdaQueryWrapper<PromptTemplate> wrapper = new LambdaQueryWrapper<>();
        wrapper.orderByDesc(PromptTemplate::getId);
    promptTemplateService.page(page, wrapper);
    Page<PromptTemplateVO> voPage = new Page<>();
    BeanUtils.copyProperties(page, voPage);
    List<PromptTemplateVO> records = page.getRecords().stream()
            .map(e -> {
                PromptTemplateVO vo = new PromptTemplateVO();
                BeanUtils.copyProperties(e, vo);
                return vo;
            })
            .toList();
    voPage.setRecords(records);
    return Result.ok(voPage);
}

@Operation(summary = "导出提示词模板 Excel（按查询条件过滤；不传条件导出全部）")
@PostMapping("/export")
public ResponseEntity<byte[]> export(@RequestBody(required = false) PromptTemplatePageDTO query) throws IOException {
    // 复用列表页的筛选口径：导出的行必须和用户在页面上看到的一致，
    // 否则「筛出 20 条、导出 2000 条」会被当成 bug。
    LambdaQueryWrapper<PromptTemplate> wrapper = new LambdaQueryWrapper<>();
    if (query != null) {
    }
    wrapper.orderByDesc(PromptTemplate::getId);
    List<PromptTemplate> rows = promptTemplateService.list(wrapper);
    try (Workbook wb = new XSSFWorkbook(); ByteArrayOutputStream bos = new ByteArrayOutputStream()) {
        Sheet sheet = wb.createSheet("提示词模板");
        Row header = sheet.createRow(0);
        header.createCell(0).setCellValue("模板编码");
        header.createCell(1).setCellValue("模板名称");
        header.createCell(2).setCellValue("适用场景");
        header.createCell(3).setCellValue("模型类型");
        header.createCell(4).setCellValue("模板内容");
        header.createCell(5).setCellValue("变量列表");
        header.createCell(6).setCellValue("当前版本");
        header.createCell(7).setCellValue("状态");
        header.createCell(8).setCellValue("使用次数");
        int rowIndex = 1;
        for (PromptTemplate e : rows) {
            Row row = sheet.createRow(rowIndex++);
            row.createCell(0).setCellValue(cellText(e.getTemplateCode()));
            row.createCell(1).setCellValue(cellText(e.getTemplateName()));
            row.createCell(2).setCellValue(cellText(e.getScene()));
            row.createCell(3).setCellValue(cellText(e.getModelType()));
            row.createCell(4).setCellValue(cellText(e.getContent()));
            row.createCell(5).setCellValue(cellText(e.getVariables()));
            row.createCell(6).setCellValue(cellText(e.getVersionNo()));
            // 字典列导出中文标签，与页面显示一致；null 写空串，不能落成字面量 "null"
            row.createCell(7).setCellValue(e.getStatus() == null ? "" : dictTexts.label("sys_status", String.valueOf(e.getStatus())));
            row.createCell(8).setCellValue(cellNum(e.getUsageCount()));
        }
        wb.write(bos);
        String fileName = URLEncoder.encode("提示词模板.xlsx", StandardCharsets.UTF_8).replace("+", "%20");
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename*=UTF-8''" + fileName)
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(bos.toByteArray());
    }
}

@Operation(summary = "根据ID查询提示词模板")
@GetMapping("/{id}")
public Result<PromptTemplateVO> getById(@PathVariable("id") Long id) {
    PromptTemplate entity = promptTemplateService.getById(id);
    if (entity == null) {
        return Result.ok(null);
    }
    PromptTemplateVO vo = new PromptTemplateVO();
    BeanUtils.copyProperties(entity, vo);
    return Result.ok(vo);
}

@Operation(summary = "新增提示词模板")
@Log(title = "提示词模板", type = "INSERT")
@PostMapping
public Result<Void> add(@Valid @RequestBody PromptTemplateSaveDTO dto) {
    PromptTemplate entity = new PromptTemplate();
    BeanUtils.copyProperties(dto, entity);
    promptTemplateService.save(entity);
    return Result.ok();
}

@Operation(summary = "修改提示词模板")
@Log(title = "提示词模板", type = "UPDATE")
@PutMapping
public Result<Void> update(@Valid @RequestBody PromptTemplateSaveDTO dto) {
    PromptTemplate entity = new PromptTemplate();
    BeanUtils.copyProperties(dto, entity);
    promptTemplateService.updateById(entity);
    return Result.ok();
}

@Operation(summary = "删除提示词模板")
@Log(title = "提示词模板", type = "DELETE")
@DeleteMapping("/{id}")
public Result<Void> delete(@PathVariable("id") Long id) {
    promptTemplateService.removeById(id);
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