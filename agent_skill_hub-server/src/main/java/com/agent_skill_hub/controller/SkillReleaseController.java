package com.agent_skill_hub.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.agent_skill_hub.dto.SkillReleasePageDTO;
import com.agent_skill_hub.dto.SkillReleaseSaveDTO;
import com.agent_skill_hub.service.SkillReleaseService;
import com.agent_skill_hub.entity.SkillRelease;
import com.agent_skill_hub.vo.SkillReleaseVO;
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
 * 技能发布 Controller
 */
@io.swagger.v3.oas.annotations.tags.Tag(name = "技能发布管理", description = "技能发布管理")
@RestController
@RequestMapping("/skill_release")
public class SkillReleaseController {

    // Service 注入无条件保留（理由见 import 区注释）
    @Autowired
    private SkillReleaseService skillReleaseService;
    @Autowired
    private com.agent_skill_hub.common.util.DictTexts dictTexts;
    // <gen:begin key="controller-body">

@Operation(summary = "分页查询技能发布")
@PostMapping("/page")
public Result<Page<SkillReleaseVO>> page(@RequestBody SkillReleasePageDTO dto) {
    Page<SkillRelease> page = new Page<>(dto.getPageNum(), dto.getPageSize());
    LambdaQueryWrapper<SkillRelease> wrapper = new LambdaQueryWrapper<>();
        wrapper.orderByDesc(SkillRelease::getId);
    skillReleaseService.page(page, wrapper);
    Page<SkillReleaseVO> voPage = new Page<>();
    BeanUtils.copyProperties(page, voPage);
    List<SkillReleaseVO> records = page.getRecords().stream()
            .map(e -> {
                SkillReleaseVO vo = new SkillReleaseVO();
                BeanUtils.copyProperties(e, vo);
                return vo;
            })
            .toList();
    voPage.setRecords(records);
    return Result.ok(voPage);
}

@Operation(summary = "导出技能发布 Excel（按查询条件过滤；不传条件导出全部）")
@PostMapping("/export")
public ResponseEntity<byte[]> export(@RequestBody(required = false) SkillReleasePageDTO query) throws IOException {
    // 复用列表页的筛选口径：导出的行必须和用户在页面上看到的一致，
    // 否则「筛出 20 条、导出 2000 条」会被当成 bug。
    LambdaQueryWrapper<SkillRelease> wrapper = new LambdaQueryWrapper<>();
    if (query != null) {
    }
    wrapper.orderByDesc(SkillRelease::getId);
    List<SkillRelease> rows = skillReleaseService.list(wrapper);
    try (Workbook wb = new XSSFWorkbook(); ByteArrayOutputStream bos = new ByteArrayOutputStream()) {
        Sheet sheet = wb.createSheet("技能发布");
        Row header = sheet.createRow(0);
        header.createCell(0).setCellValue("技能");
        header.createCell(1).setCellValue("发布单号");
        header.createCell(2).setCellValue("发布渠道");
        header.createCell(3).setCellValue("发布说明");
        header.createCell(4).setCellValue("状态");
        header.createCell(5).setCellValue("发布时间");
        int rowIndex = 1;
        for (SkillRelease e : rows) {
            Row row = sheet.createRow(rowIndex++);
            row.createCell(0).setCellValue(cellNum(e.getSkillId()));
            row.createCell(1).setCellValue(cellText(e.getReleaseNo()));
            row.createCell(2).setCellValue(cellText(e.getReleaseChannel()));
            row.createCell(3).setCellValue(cellText(e.getReleaseNote()));
            // 字典列导出中文标签，与页面显示一致；null 写空串，不能落成字面量 "null"
            row.createCell(4).setCellValue(e.getStatus() == null ? "" : dictTexts.label("sys_status", String.valueOf(e.getStatus())));
            row.createCell(5).setCellValue(cellText(e.getReleasedAt()));
        }
        wb.write(bos);
        String fileName = URLEncoder.encode("技能发布.xlsx", StandardCharsets.UTF_8).replace("+", "%20");
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename*=UTF-8''" + fileName)
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(bos.toByteArray());
    }
}

@Operation(summary = "根据ID查询技能发布")
@GetMapping("/{id}")
public Result<SkillReleaseVO> getById(@PathVariable("id") Long id) {
    SkillRelease entity = skillReleaseService.getById(id);
    if (entity == null) {
        return Result.ok(null);
    }
    SkillReleaseVO vo = new SkillReleaseVO();
    BeanUtils.copyProperties(entity, vo);
    return Result.ok(vo);
}

@Operation(summary = "新增技能发布")
@Log(title = "技能发布", type = "INSERT")
@PostMapping
public Result<Void> add(@Valid @RequestBody SkillReleaseSaveDTO dto) {
    SkillRelease entity = new SkillRelease();
    BeanUtils.copyProperties(dto, entity);
    skillReleaseService.save(entity);
    return Result.ok();
}

@Operation(summary = "修改技能发布")
@Log(title = "技能发布", type = "UPDATE")
@PutMapping
public Result<Void> update(@Valid @RequestBody SkillReleaseSaveDTO dto) {
    SkillRelease entity = new SkillRelease();
    BeanUtils.copyProperties(dto, entity);
    skillReleaseService.updateById(entity);
    return Result.ok();
}

@Operation(summary = "删除技能发布")
@Log(title = "技能发布", type = "DELETE")
@DeleteMapping("/{id}")
public Result<Void> delete(@PathVariable("id") Long id) {
    skillReleaseService.removeById(id);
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