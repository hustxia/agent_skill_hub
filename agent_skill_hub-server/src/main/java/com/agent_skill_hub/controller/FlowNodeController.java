package com.agent_skill_hub.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.agent_skill_hub.dto.FlowNodePageDTO;
import com.agent_skill_hub.dto.FlowNodeSaveDTO;
import com.agent_skill_hub.service.FlowNodeService;
import com.agent_skill_hub.entity.FlowNode;
import com.agent_skill_hub.vo.FlowNodeVO;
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
 * 工作流节点 Controller
 */
@io.swagger.v3.oas.annotations.tags.Tag(name = "工作流节点管理", description = "工作流节点管理")
@RestController
@RequestMapping("/flow_node")
public class FlowNodeController {

    // Service 注入无条件保留（理由见 import 区注释）
    @Autowired
    private FlowNodeService flowNodeService;
    // <gen:begin key="controller-body">

@Operation(summary = "分页查询工作流节点")
@PostMapping("/page")
public Result<Page<FlowNodeVO>> page(@RequestBody FlowNodePageDTO dto) {
    Page<FlowNode> page = new Page<>(dto.getPageNum(), dto.getPageSize());
    LambdaQueryWrapper<FlowNode> wrapper = new LambdaQueryWrapper<>();
        wrapper.orderByDesc(FlowNode::getId);
    flowNodeService.page(page, wrapper);
    Page<FlowNodeVO> voPage = new Page<>();
    BeanUtils.copyProperties(page, voPage);
    List<FlowNodeVO> records = page.getRecords().stream()
            .map(e -> {
                FlowNodeVO vo = new FlowNodeVO();
                BeanUtils.copyProperties(e, vo);
                return vo;
            })
            .toList();
    voPage.setRecords(records);
    return Result.ok(voPage);
}

@Operation(summary = "导出工作流节点 Excel（按查询条件过滤；不传条件导出全部）")
@PostMapping("/export")
public ResponseEntity<byte[]> export(@RequestBody(required = false) FlowNodePageDTO query) throws IOException {
    // 复用列表页的筛选口径：导出的行必须和用户在页面上看到的一致，
    // 否则「筛出 20 条、导出 2000 条」会被当成 bug。
    LambdaQueryWrapper<FlowNode> wrapper = new LambdaQueryWrapper<>();
    if (query != null) {
    }
    wrapper.orderByDesc(FlowNode::getId);
    List<FlowNode> rows = flowNodeService.list(wrapper);
    try (Workbook wb = new XSSFWorkbook(); ByteArrayOutputStream bos = new ByteArrayOutputStream()) {
        Sheet sheet = wb.createSheet("工作流节点");
        Row header = sheet.createRow(0);
        header.createCell(0).setCellValue("工作流");
        header.createCell(1).setCellValue("节点标识");
        header.createCell(2).setCellValue("节点类型");
        header.createCell(3).setCellValue("节点名称");
        header.createCell(4).setCellValue("关联技能");
        header.createCell(5).setCellValue("节点配置");
        header.createCell(6).setCellValue("X坐标");
        header.createCell(7).setCellValue("Y坐标");
        int rowIndex = 1;
        for (FlowNode e : rows) {
            Row row = sheet.createRow(rowIndex++);
            row.createCell(0).setCellValue(cellNum(e.getFlowId()));
            row.createCell(1).setCellValue(cellText(e.getNodeKey()));
            row.createCell(2).setCellValue(cellText(e.getNodeType()));
            row.createCell(3).setCellValue(cellText(e.getNodeName()));
            row.createCell(4).setCellValue(cellNum(e.getSkillId()));
            row.createCell(5).setCellValue(cellText(e.getConfigJson()));
            row.createCell(6).setCellValue(cellNum(e.getPosX()));
            row.createCell(7).setCellValue(cellNum(e.getPosY()));
        }
        wb.write(bos);
        String fileName = URLEncoder.encode("工作流节点.xlsx", StandardCharsets.UTF_8).replace("+", "%20");
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename*=UTF-8''" + fileName)
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(bos.toByteArray());
    }
}

@Operation(summary = "根据ID查询工作流节点")
@GetMapping("/{id}")
public Result<FlowNodeVO> getById(@PathVariable("id") Long id) {
    FlowNode entity = flowNodeService.getById(id);
    if (entity == null) {
        return Result.ok(null);
    }
    FlowNodeVO vo = new FlowNodeVO();
    BeanUtils.copyProperties(entity, vo);
    return Result.ok(vo);
}

@Operation(summary = "新增工作流节点")
@Log(title = "工作流节点", type = "INSERT")
@PostMapping
public Result<Void> add(@Valid @RequestBody FlowNodeSaveDTO dto) {
    FlowNode entity = new FlowNode();
    BeanUtils.copyProperties(dto, entity);
    flowNodeService.save(entity);
    return Result.ok();
}

@Operation(summary = "修改工作流节点")
@Log(title = "工作流节点", type = "UPDATE")
@PutMapping
public Result<Void> update(@Valid @RequestBody FlowNodeSaveDTO dto) {
    FlowNode entity = new FlowNode();
    BeanUtils.copyProperties(dto, entity);
    flowNodeService.updateById(entity);
    return Result.ok();
}

@Operation(summary = "删除工作流节点")
@Log(title = "工作流节点", type = "DELETE")
@DeleteMapping("/{id}")
public Result<Void> delete(@PathVariable("id") Long id) {
    flowNodeService.removeById(id);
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