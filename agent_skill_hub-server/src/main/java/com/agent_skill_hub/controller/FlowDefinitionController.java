package com.agent_skill_hub.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.agent_skill_hub.dto.FlowDefinitionPageDTO;
import com.agent_skill_hub.dto.FlowDefinitionSaveDTO;
import com.agent_skill_hub.service.FlowDefinitionService;
import com.agent_skill_hub.entity.FlowDefinition;
import com.agent_skill_hub.vo.FlowDefinitionVO;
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
 * 工作流定义 Controller
 */
@io.swagger.v3.oas.annotations.tags.Tag(name = "工作流定义管理", description = "工作流定义管理")
@RestController
@RequestMapping("/flow_definition")
public class FlowDefinitionController {

    // Service 注入无条件保留（理由见 import 区注释）
    @Autowired
    private FlowDefinitionService flowDefinitionService;
    @Autowired
    private com.agent_skill_hub.common.util.DictTexts dictTexts;
    // <gen:begin key="controller-body">

@Operation(summary = "分页查询工作流定义")
@PostMapping("/page")
public Result<Page<FlowDefinitionVO>> page(@RequestBody FlowDefinitionPageDTO dto) {
    Page<FlowDefinition> page = new Page<>(dto.getPageNum(), dto.getPageSize());
    LambdaQueryWrapper<FlowDefinition> wrapper = new LambdaQueryWrapper<>();
        wrapper.orderByDesc(FlowDefinition::getId);
    flowDefinitionService.page(page, wrapper);
    Page<FlowDefinitionVO> voPage = new Page<>();
    BeanUtils.copyProperties(page, voPage);
    List<FlowDefinitionVO> records = page.getRecords().stream()
            .map(e -> {
                FlowDefinitionVO vo = new FlowDefinitionVO();
                BeanUtils.copyProperties(e, vo);
                return vo;
            })
            .toList();
    voPage.setRecords(records);
    return Result.ok(voPage);
}

@Operation(summary = "导出工作流定义 Excel（按查询条件过滤；不传条件导出全部）")
@PostMapping("/export")
public ResponseEntity<byte[]> export(@RequestBody(required = false) FlowDefinitionPageDTO query) throws IOException {
    // 复用列表页的筛选口径：导出的行必须和用户在页面上看到的一致，
    // 否则「筛出 20 条、导出 2000 条」会被当成 bug。
    LambdaQueryWrapper<FlowDefinition> wrapper = new LambdaQueryWrapper<>();
    if (query != null) {
    }
    wrapper.orderByDesc(FlowDefinition::getId);
    List<FlowDefinition> rows = flowDefinitionService.list(wrapper);
    try (Workbook wb = new XSSFWorkbook(); ByteArrayOutputStream bos = new ByteArrayOutputStream()) {
        Sheet sheet = wb.createSheet("工作流定义");
        Row header = sheet.createRow(0);
        header.createCell(0).setCellValue("流程编码");
        header.createCell(1).setCellValue("工作流名称");
        header.createCell(2).setCellValue("流程说明");
        header.createCell(3).setCellValue("流程图定义");
        header.createCell(4).setCellValue("版本号");
        header.createCell(5).setCellValue("状态");
        header.createCell(6).setCellValue("负责人");
        int rowIndex = 1;
        for (FlowDefinition e : rows) {
            Row row = sheet.createRow(rowIndex++);
            row.createCell(0).setCellValue(cellText(e.getFlowCode()));
            row.createCell(1).setCellValue(cellText(e.getFlowName()));
            row.createCell(2).setCellValue(cellText(e.getDescription()));
            row.createCell(3).setCellValue(cellText(e.getGraphJson()));
            row.createCell(4).setCellValue(cellText(e.getVersionNo()));
            // 字典列导出中文标签，与页面显示一致；null 写空串，不能落成字面量 "null"
            row.createCell(5).setCellValue(e.getStatus() == null ? "" : dictTexts.label("sys_status", String.valueOf(e.getStatus())));
            row.createCell(6).setCellValue(cellText(e.getOwner()));
        }
        wb.write(bos);
        String fileName = URLEncoder.encode("工作流定义.xlsx", StandardCharsets.UTF_8).replace("+", "%20");
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename*=UTF-8''" + fileName)
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(bos.toByteArray());
    }
}

@Operation(summary = "根据ID查询工作流定义")
@GetMapping("/{id}")
public Result<FlowDefinitionVO> getById(@PathVariable("id") Long id) {
    FlowDefinition entity = flowDefinitionService.getById(id);
    if (entity == null) {
        return Result.ok(null);
    }
    FlowDefinitionVO vo = new FlowDefinitionVO();
    BeanUtils.copyProperties(entity, vo);
    return Result.ok(vo);
}

@Operation(summary = "新增工作流定义")
@Log(title = "工作流定义", type = "INSERT")
@PostMapping
public Result<Void> add(@Valid @RequestBody FlowDefinitionSaveDTO dto) {
    FlowDefinition entity = new FlowDefinition();
    BeanUtils.copyProperties(dto, entity);
    flowDefinitionService.save(entity);
    return Result.ok();
}

@Operation(summary = "修改工作流定义")
@Log(title = "工作流定义", type = "UPDATE")
@PutMapping
public Result<Void> update(@Valid @RequestBody FlowDefinitionSaveDTO dto) {
    FlowDefinition entity = new FlowDefinition();
    BeanUtils.copyProperties(dto, entity);
    flowDefinitionService.updateById(entity);
    return Result.ok();
}

@Operation(summary = "删除工作流定义")
@Log(title = "工作流定义", type = "DELETE")
@DeleteMapping("/{id}")
public Result<Void> delete(@PathVariable("id") Long id) {
    flowDefinitionService.removeById(id);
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