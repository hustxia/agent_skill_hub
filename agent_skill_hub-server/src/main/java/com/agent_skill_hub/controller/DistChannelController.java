package com.agent_skill_hub.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.agent_skill_hub.dto.DistChannelPageDTO;
import com.agent_skill_hub.dto.DistChannelSaveDTO;
import com.agent_skill_hub.service.DistChannelService;
import com.agent_skill_hub.entity.DistChannel;
import com.agent_skill_hub.vo.DistChannelVO;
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
 * 分发渠道 Controller
 */
@io.swagger.v3.oas.annotations.tags.Tag(name = "分发渠道管理", description = "分发渠道管理")
@RestController
@RequestMapping("/dist_channel")
public class DistChannelController {

    // Service 注入无条件保留（理由见 import 区注释）
    @Autowired
    private DistChannelService distChannelService;
    @Autowired
    private com.agent_skill_hub.common.util.DictTexts dictTexts;
    // <gen:begin key="controller-body">

@Operation(summary = "分页查询分发渠道")
@PostMapping("/page")
public Result<Page<DistChannelVO>> page(@RequestBody DistChannelPageDTO dto) {
    Page<DistChannel> page = new Page<>(dto.getPageNum(), dto.getPageSize());
    LambdaQueryWrapper<DistChannel> wrapper = new LambdaQueryWrapper<>();
        wrapper.orderByDesc(DistChannel::getId);
    distChannelService.page(page, wrapper);
    Page<DistChannelVO> voPage = new Page<>();
    BeanUtils.copyProperties(page, voPage);
    List<DistChannelVO> records = page.getRecords().stream()
            .map(e -> {
                DistChannelVO vo = new DistChannelVO();
                BeanUtils.copyProperties(e, vo);
                return vo;
            })
            .toList();
    voPage.setRecords(records);
    return Result.ok(voPage);
}

@Operation(summary = "导出分发渠道 Excel（按查询条件过滤；不传条件导出全部）")
@PostMapping("/export")
public ResponseEntity<byte[]> export(@RequestBody(required = false) DistChannelPageDTO query) throws IOException {
    // 复用列表页的筛选口径：导出的行必须和用户在页面上看到的一致，
    // 否则「筛出 20 条、导出 2000 条」会被当成 bug。
    LambdaQueryWrapper<DistChannel> wrapper = new LambdaQueryWrapper<>();
    if (query != null) {
    }
    wrapper.orderByDesc(DistChannel::getId);
    List<DistChannel> rows = distChannelService.list(wrapper);
    try (Workbook wb = new XSSFWorkbook(); ByteArrayOutputStream bos = new ByteArrayOutputStream()) {
        Sheet sheet = wb.createSheet("分发渠道");
        Row header = sheet.createRow(0);
        header.createCell(0).setCellValue("渠道编码");
        header.createCell(1).setCellValue("渠道名称");
        header.createCell(2).setCellValue("渠道类型");
        header.createCell(3).setCellValue("渠道说明");
        header.createCell(4).setCellValue("状态");
        int rowIndex = 1;
        for (DistChannel e : rows) {
            Row row = sheet.createRow(rowIndex++);
            row.createCell(0).setCellValue(cellText(e.getChannelCode()));
            row.createCell(1).setCellValue(cellText(e.getChannelName()));
            row.createCell(2).setCellValue(cellText(e.getChannelType()));
            row.createCell(3).setCellValue(cellText(e.getDescription()));
            // 字典列导出中文标签，与页面显示一致；null 写空串，不能落成字面量 "null"
            row.createCell(4).setCellValue(e.getStatus() == null ? "" : dictTexts.label("sys_status", String.valueOf(e.getStatus())));
        }
        wb.write(bos);
        String fileName = URLEncoder.encode("分发渠道.xlsx", StandardCharsets.UTF_8).replace("+", "%20");
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename*=UTF-8''" + fileName)
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(bos.toByteArray());
    }
}

@Operation(summary = "根据ID查询分发渠道")
@GetMapping("/{id}")
public Result<DistChannelVO> getById(@PathVariable("id") Long id) {
    DistChannel entity = distChannelService.getById(id);
    if (entity == null) {
        return Result.ok(null);
    }
    DistChannelVO vo = new DistChannelVO();
    BeanUtils.copyProperties(entity, vo);
    return Result.ok(vo);
}

@Operation(summary = "新增分发渠道")
@Log(title = "分发渠道", type = "INSERT")
@PostMapping
public Result<Void> add(@Valid @RequestBody DistChannelSaveDTO dto) {
    DistChannel entity = new DistChannel();
    BeanUtils.copyProperties(dto, entity);
    distChannelService.save(entity);
    return Result.ok();
}

@Operation(summary = "修改分发渠道")
@Log(title = "分发渠道", type = "UPDATE")
@PutMapping
public Result<Void> update(@Valid @RequestBody DistChannelSaveDTO dto) {
    DistChannel entity = new DistChannel();
    BeanUtils.copyProperties(dto, entity);
    distChannelService.updateById(entity);
    return Result.ok();
}

@Operation(summary = "删除分发渠道")
@Log(title = "分发渠道", type = "DELETE")
@DeleteMapping("/{id}")
public Result<Void> delete(@PathVariable("id") Long id) {
    distChannelService.removeById(id);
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