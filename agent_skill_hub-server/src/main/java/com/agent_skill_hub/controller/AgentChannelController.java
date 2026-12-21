package com.agent_skill_hub.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.agent_skill_hub.dto.AgentChannelPageDTO;
import com.agent_skill_hub.dto.AgentChannelSaveDTO;
import com.agent_skill_hub.service.AgentChannelService;
import com.agent_skill_hub.entity.AgentChannel;
import com.agent_skill_hub.vo.AgentChannelVO;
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
 * 智能体渠道 Controller
 */
@io.swagger.v3.oas.annotations.tags.Tag(name = "智能体渠道管理", description = "智能体渠道管理")
@RestController
@RequestMapping("/agent_channel")
public class AgentChannelController {

    // Service 注入无条件保留（理由见 import 区注释）
    @Autowired
    private AgentChannelService agentChannelService;
    @Autowired
    private com.agent_skill_hub.common.util.DictTexts dictTexts;
    // <gen:begin key="controller-body">

@Operation(summary = "分页查询智能体渠道")
@PostMapping("/page")
public Result<Page<AgentChannelVO>> page(@RequestBody AgentChannelPageDTO dto) {
    Page<AgentChannel> page = new Page<>(dto.getPageNum(), dto.getPageSize());
    LambdaQueryWrapper<AgentChannel> wrapper = new LambdaQueryWrapper<>();
        wrapper.orderByDesc(AgentChannel::getId);
    agentChannelService.page(page, wrapper);
    Page<AgentChannelVO> voPage = new Page<>();
    BeanUtils.copyProperties(page, voPage);
    List<AgentChannelVO> records = page.getRecords().stream()
            .map(e -> {
                AgentChannelVO vo = new AgentChannelVO();
                BeanUtils.copyProperties(e, vo);
                return vo;
            })
            .toList();
    voPage.setRecords(records);
    return Result.ok(voPage);
}

@Operation(summary = "导出智能体渠道 Excel（按查询条件过滤；不传条件导出全部）")
@PostMapping("/export")
public ResponseEntity<byte[]> export(@RequestBody(required = false) AgentChannelPageDTO query) throws IOException {
    // 复用列表页的筛选口径：导出的行必须和用户在页面上看到的一致，
    // 否则「筛出 20 条、导出 2000 条」会被当成 bug。
    LambdaQueryWrapper<AgentChannel> wrapper = new LambdaQueryWrapper<>();
    if (query != null) {
    }
    wrapper.orderByDesc(AgentChannel::getId);
    List<AgentChannel> rows = agentChannelService.list(wrapper);
    try (Workbook wb = new XSSFWorkbook(); ByteArrayOutputStream bos = new ByteArrayOutputStream()) {
        Sheet sheet = wb.createSheet("智能体渠道");
        Row header = sheet.createRow(0);
        header.createCell(0).setCellValue("智能体");
        header.createCell(1).setCellValue("渠道类型");
        header.createCell(2).setCellValue("渠道名称");
        header.createCell(3).setCellValue("接入地址");
        header.createCell(4).setCellValue("状态");
        header.createCell(5).setCellValue("最近心跳");
        int rowIndex = 1;
        for (AgentChannel e : rows) {
            Row row = sheet.createRow(rowIndex++);
            row.createCell(0).setCellValue(cellNum(e.getAgentId()));
            row.createCell(1).setCellValue(cellText(e.getChannelType()));
            row.createCell(2).setCellValue(cellText(e.getChannelName()));
            row.createCell(3).setCellValue(cellText(e.getEndpoint()));
            // 字典列导出中文标签，与页面显示一致；null 写空串，不能落成字面量 "null"
            row.createCell(4).setCellValue(e.getStatus() == null ? "" : dictTexts.label("sys_status", String.valueOf(e.getStatus())));
            row.createCell(5).setCellValue(cellText(e.getLastHeartbeat()));
        }
        wb.write(bos);
        String fileName = URLEncoder.encode("智能体渠道.xlsx", StandardCharsets.UTF_8).replace("+", "%20");
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename*=UTF-8''" + fileName)
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(bos.toByteArray());
    }
}

@Operation(summary = "根据ID查询智能体渠道")
@GetMapping("/{id}")
public Result<AgentChannelVO> getById(@PathVariable("id") Long id) {
    AgentChannel entity = agentChannelService.getById(id);
    if (entity == null) {
        return Result.ok(null);
    }
    AgentChannelVO vo = new AgentChannelVO();
    BeanUtils.copyProperties(entity, vo);
    return Result.ok(vo);
}

@Operation(summary = "新增智能体渠道")
@Log(title = "智能体渠道", type = "INSERT")
@PostMapping
public Result<Void> add(@Valid @RequestBody AgentChannelSaveDTO dto) {
    AgentChannel entity = new AgentChannel();
    BeanUtils.copyProperties(dto, entity);
    agentChannelService.save(entity);
    return Result.ok();
}

@Operation(summary = "修改智能体渠道")
@Log(title = "智能体渠道", type = "UPDATE")
@PutMapping
public Result<Void> update(@Valid @RequestBody AgentChannelSaveDTO dto) {
    AgentChannel entity = new AgentChannel();
    BeanUtils.copyProperties(dto, entity);
    agentChannelService.updateById(entity);
    return Result.ok();
}

@Operation(summary = "删除智能体渠道")
@Log(title = "智能体渠道", type = "DELETE")
@DeleteMapping("/{id}")
public Result<Void> delete(@PathVariable("id") Long id) {
    agentChannelService.removeById(id);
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