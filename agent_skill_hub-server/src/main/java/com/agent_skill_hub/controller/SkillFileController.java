package com.agent_skill_hub.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.agent_skill_hub.dto.SkillFilePageDTO;
import com.agent_skill_hub.dto.SkillFileSaveDTO;
import com.agent_skill_hub.service.SkillFileService;
import com.agent_skill_hub.entity.SkillFile;
import com.agent_skill_hub.vo.SkillFileVO;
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
 * 技能文件 Controller
 */
@io.swagger.v3.oas.annotations.tags.Tag(name = "技能文件管理", description = "技能文件管理")
@RestController
@RequestMapping("/skill_file")
public class SkillFileController {

    // Service 注入无条件保留（理由见 import 区注释）
    @Autowired
    private SkillFileService skillFileService;
    // <gen:begin key="controller-body">

@Operation(summary = "分页查询技能文件")
@PostMapping("/page")
public Result<Page<SkillFileVO>> page(@RequestBody SkillFilePageDTO dto) {
    Page<SkillFile> page = new Page<>(dto.getPageNum(), dto.getPageSize());
    LambdaQueryWrapper<SkillFile> wrapper = new LambdaQueryWrapper<>();
        wrapper.orderByDesc(SkillFile::getId);
    skillFileService.page(page, wrapper);
    Page<SkillFileVO> voPage = new Page<>();
    BeanUtils.copyProperties(page, voPage);
    List<SkillFileVO> records = page.getRecords().stream()
            .map(e -> {
                SkillFileVO vo = new SkillFileVO();
                BeanUtils.copyProperties(e, vo);
                return vo;
            })
            .toList();
    voPage.setRecords(records);
    return Result.ok(voPage);
}

@Operation(summary = "导出技能文件 Excel（按查询条件过滤；不传条件导出全部）")
@PostMapping("/export")
public ResponseEntity<byte[]> export(@RequestBody(required = false) SkillFilePageDTO query) throws IOException {
    // 复用列表页的筛选口径：导出的行必须和用户在页面上看到的一致，
    // 否则「筛出 20 条、导出 2000 条」会被当成 bug。
    LambdaQueryWrapper<SkillFile> wrapper = new LambdaQueryWrapper<>();
    if (query != null) {
    }
    wrapper.orderByDesc(SkillFile::getId);
    List<SkillFile> rows = skillFileService.list(wrapper);
    try (Workbook wb = new XSSFWorkbook(); ByteArrayOutputStream bos = new ByteArrayOutputStream()) {
        Sheet sheet = wb.createSheet("技能文件");
        Row header = sheet.createRow(0);
        header.createCell(0).setCellValue("技能");
        header.createCell(1).setCellValue("版本");
        header.createCell(2).setCellValue("文件名");
        header.createCell(3).setCellValue("文件路径");
        header.createCell(4).setCellValue("文件类型");
        header.createCell(5).setCellValue("文件大小");
        header.createCell(6).setCellValue("内容哈希");
        int rowIndex = 1;
        for (SkillFile e : rows) {
            Row row = sheet.createRow(rowIndex++);
            row.createCell(0).setCellValue(cellNum(e.getSkillId()));
            row.createCell(1).setCellValue(cellNum(e.getVersionId()));
            row.createCell(2).setCellValue(cellText(e.getFileName()));
            row.createCell(3).setCellValue(cellText(e.getFilePath()));
            row.createCell(4).setCellValue(cellText(e.getFileType()));
            row.createCell(5).setCellValue(cellNum(e.getFileSize()));
            row.createCell(6).setCellValue(cellText(e.getContentHash()));
        }
        wb.write(bos);
        String fileName = URLEncoder.encode("技能文件.xlsx", StandardCharsets.UTF_8).replace("+", "%20");
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename*=UTF-8''" + fileName)
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(bos.toByteArray());
    }
}

@Operation(summary = "根据ID查询技能文件")
@GetMapping("/{id}")
public Result<SkillFileVO> getById(@PathVariable("id") Long id) {
    SkillFile entity = skillFileService.getById(id);
    if (entity == null) {
        return Result.ok(null);
    }
    SkillFileVO vo = new SkillFileVO();
    BeanUtils.copyProperties(entity, vo);
    return Result.ok(vo);
}

@Operation(summary = "新增技能文件")
@Log(title = "技能文件", type = "INSERT")
@PostMapping
public Result<Void> add(@Valid @RequestBody SkillFileSaveDTO dto) {
    SkillFile entity = new SkillFile();
    BeanUtils.copyProperties(dto, entity);
    skillFileService.save(entity);
    return Result.ok();
}

@Operation(summary = "修改技能文件")
@Log(title = "技能文件", type = "UPDATE")
@PutMapping
public Result<Void> update(@Valid @RequestBody SkillFileSaveDTO dto) {
    SkillFile entity = new SkillFile();
    BeanUtils.copyProperties(dto, entity);
    skillFileService.updateById(entity);
    return Result.ok();
}

@Operation(summary = "删除技能文件")
@Log(title = "技能文件", type = "DELETE")
@DeleteMapping("/{id}")
public Result<Void> delete(@PathVariable("id") Long id) {
    skillFileService.removeById(id);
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