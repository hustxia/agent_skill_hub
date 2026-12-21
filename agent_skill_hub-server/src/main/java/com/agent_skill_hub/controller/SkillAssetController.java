package com.agent_skill_hub.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.agent_skill_hub.dto.SkillAssetPageDTO;
import com.agent_skill_hub.dto.SkillAssetSaveDTO;
import com.agent_skill_hub.service.SkillAssetService;
import com.agent_skill_hub.entity.SkillAsset;
import com.agent_skill_hub.vo.SkillAssetVO;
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
 * 技能资产 Controller
 */
@io.swagger.v3.oas.annotations.tags.Tag(name = "技能资产管理", description = "技能资产管理")
@RestController
@RequestMapping("/skill_asset")
public class SkillAssetController {

    // Service 注入无条件保留（理由见 import 区注释）
    @Autowired
    private SkillAssetService skillAssetService;
    @Autowired
    private com.agent_skill_hub.common.util.DictTexts dictTexts;
    // <gen:begin key="controller-body">

@Operation(summary = "分页查询技能资产")
@PostMapping("/page")
public Result<Page<SkillAssetVO>> page(@RequestBody SkillAssetPageDTO dto) {
    Page<SkillAsset> page = new Page<>(dto.getPageNum(), dto.getPageSize());
    LambdaQueryWrapper<SkillAsset> wrapper = new LambdaQueryWrapper<>();
        wrapper.orderByDesc(SkillAsset::getId);
    skillAssetService.page(page, wrapper);
    Page<SkillAssetVO> voPage = new Page<>();
    BeanUtils.copyProperties(page, voPage);
    List<SkillAssetVO> records = page.getRecords().stream()
            .map(e -> {
                SkillAssetVO vo = new SkillAssetVO();
                BeanUtils.copyProperties(e, vo);
                return vo;
            })
            .toList();
    voPage.setRecords(records);
    return Result.ok(voPage);
}

@Operation(summary = "导出技能资产 Excel（按查询条件过滤；不传条件导出全部）")
@PostMapping("/export")
public ResponseEntity<byte[]> export(@RequestBody(required = false) SkillAssetPageDTO query) throws IOException {
    // 复用列表页的筛选口径：导出的行必须和用户在页面上看到的一致，
    // 否则「筛出 20 条、导出 2000 条」会被当成 bug。
    LambdaQueryWrapper<SkillAsset> wrapper = new LambdaQueryWrapper<>();
    if (query != null) {
    }
    wrapper.orderByDesc(SkillAsset::getId);
    List<SkillAsset> rows = skillAssetService.list(wrapper);
    try (Workbook wb = new XSSFWorkbook(); ByteArrayOutputStream bos = new ByteArrayOutputStream()) {
        Sheet sheet = wb.createSheet("技能资产");
        Row header = sheet.createRow(0);
        header.createCell(0).setCellValue("技能编码");
        header.createCell(1).setCellValue("技能名称");
        header.createCell(2).setCellValue("所属分类");
        header.createCell(3).setCellValue("技能简介");
        header.createCell(4).setCellValue("技能详情");
        header.createCell(5).setCellValue("作者");
        header.createCell(6).setCellValue("最新版本");
        header.createCell(7).setCellValue("开源协议");
        header.createCell(8).setCellValue("状态");
        header.createCell(9).setCellValue("安装次数");
        header.createCell(10).setCellValue("调用次数");
        header.createCell(11).setCellValue("综合评分");
        header.createCell(12).setCellValue("标签");
        header.createCell(13).setCellValue("发布时间");
        int rowIndex = 1;
        for (SkillAsset e : rows) {
            Row row = sheet.createRow(rowIndex++);
            row.createCell(0).setCellValue(cellText(e.getSkillCode()));
            row.createCell(1).setCellValue(cellText(e.getSkillName()));
            row.createCell(2).setCellValue(cellNum(e.getCategoryId()));
            row.createCell(3).setCellValue(cellText(e.getSummary()));
            row.createCell(4).setCellValue(cellText(e.getDescription()));
            row.createCell(5).setCellValue(cellText(e.getAuthor()));
            row.createCell(6).setCellValue(cellText(e.getLatestVersion()));
            row.createCell(7).setCellValue(cellText(e.getLicense()));
            // 字典列导出中文标签，与页面显示一致；null 写空串，不能落成字面量 "null"
            row.createCell(8).setCellValue(e.getStatus() == null ? "" : dictTexts.label("sys_status", String.valueOf(e.getStatus())));
            row.createCell(9).setCellValue(cellNum(e.getInstallCount()));
            row.createCell(10).setCellValue(cellNum(e.getCallCount()));
            row.createCell(11).setCellValue(cellNum(e.getRating()));
            row.createCell(12).setCellValue(cellText(e.getTags()));
            row.createCell(13).setCellValue(cellText(e.getPublishedAt()));
        }
        wb.write(bos);
        String fileName = URLEncoder.encode("技能资产.xlsx", StandardCharsets.UTF_8).replace("+", "%20");
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename*=UTF-8''" + fileName)
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(bos.toByteArray());
    }
}

@Operation(summary = "根据ID查询技能资产")
@GetMapping("/{id}")
public Result<SkillAssetVO> getById(@PathVariable("id") Long id) {
    SkillAsset entity = skillAssetService.getById(id);
    if (entity == null) {
        return Result.ok(null);
    }
    SkillAssetVO vo = new SkillAssetVO();
    BeanUtils.copyProperties(entity, vo);
    return Result.ok(vo);
}

@Operation(summary = "新增技能资产")
@Log(title = "技能资产", type = "INSERT")
@PostMapping
public Result<Void> add(@Valid @RequestBody SkillAssetSaveDTO dto) {
    SkillAsset entity = new SkillAsset();
    BeanUtils.copyProperties(dto, entity);
    skillAssetService.save(entity);
    return Result.ok();
}

@Operation(summary = "修改技能资产")
@Log(title = "技能资产", type = "UPDATE")
@PutMapping
public Result<Void> update(@Valid @RequestBody SkillAssetSaveDTO dto) {
    SkillAsset entity = new SkillAsset();
    BeanUtils.copyProperties(dto, entity);
    skillAssetService.updateById(entity);
    return Result.ok();
}

@Operation(summary = "删除技能资产")
@Log(title = "技能资产", type = "DELETE")
@DeleteMapping("/{id}")
public Result<Void> delete(@PathVariable("id") Long id) {
    skillAssetService.removeById(id);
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