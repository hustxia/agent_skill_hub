package com.agent_skill_hub.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.agent_skill_hub.dto.SkillTagRelPageDTO;
import com.agent_skill_hub.dto.SkillTagRelSaveDTO;
import com.agent_skill_hub.service.SkillTagRelService;
import com.agent_skill_hub.entity.SkillTagRel;
import com.agent_skill_hub.vo.SkillTagRelVO;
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
 * 标签关联 Controller
 */
@io.swagger.v3.oas.annotations.tags.Tag(name = "标签关联管理", description = "标签关联管理")
@RestController
@RequestMapping("/skill_tag_rel")
public class SkillTagRelController {

    // Service 注入无条件保留（理由见 import 区注释）
    @Autowired
    private SkillTagRelService skillTagRelService;
    // <gen:begin key="controller-body">

@Operation(summary = "分页查询标签关联")
@PostMapping("/page")
public Result<Page<SkillTagRelVO>> page(@RequestBody SkillTagRelPageDTO dto) {
    Page<SkillTagRel> page = new Page<>(dto.getPageNum(), dto.getPageSize());
    LambdaQueryWrapper<SkillTagRel> wrapper = new LambdaQueryWrapper<>();
        wrapper.orderByDesc(SkillTagRel::getId);
    skillTagRelService.page(page, wrapper);
    Page<SkillTagRelVO> voPage = new Page<>();
    BeanUtils.copyProperties(page, voPage);
    List<SkillTagRelVO> records = page.getRecords().stream()
            .map(e -> {
                SkillTagRelVO vo = new SkillTagRelVO();
                BeanUtils.copyProperties(e, vo);
                return vo;
            })
            .toList();
    voPage.setRecords(records);
    return Result.ok(voPage);
}

@Operation(summary = "导出标签关联 Excel（按查询条件过滤；不传条件导出全部）")
@PostMapping("/export")
public ResponseEntity<byte[]> export(@RequestBody(required = false) SkillTagRelPageDTO query) throws IOException {
    // 复用列表页的筛选口径：导出的行必须和用户在页面上看到的一致，
    // 否则「筛出 20 条、导出 2000 条」会被当成 bug。
    LambdaQueryWrapper<SkillTagRel> wrapper = new LambdaQueryWrapper<>();
    if (query != null) {
    }
    wrapper.orderByDesc(SkillTagRel::getId);
    List<SkillTagRel> rows = skillTagRelService.list(wrapper);
    try (Workbook wb = new XSSFWorkbook(); ByteArrayOutputStream bos = new ByteArrayOutputStream()) {
        Sheet sheet = wb.createSheet("标签关联");
        Row header = sheet.createRow(0);
        header.createCell(0).setCellValue("标签");
        header.createCell(1).setCellValue("技能");
        int rowIndex = 1;
        for (SkillTagRel e : rows) {
            Row row = sheet.createRow(rowIndex++);
            row.createCell(0).setCellValue(cellNum(e.getTagId()));
            row.createCell(1).setCellValue(cellNum(e.getSkillId()));
        }
        wb.write(bos);
        String fileName = URLEncoder.encode("标签关联.xlsx", StandardCharsets.UTF_8).replace("+", "%20");
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename*=UTF-8''" + fileName)
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(bos.toByteArray());
    }
}

@Operation(summary = "根据ID查询标签关联")
@GetMapping("/{id}")
public Result<SkillTagRelVO> getById(@PathVariable("id") Long id) {
    SkillTagRel entity = skillTagRelService.getById(id);
    if (entity == null) {
        return Result.ok(null);
    }
    SkillTagRelVO vo = new SkillTagRelVO();
    BeanUtils.copyProperties(entity, vo);
    return Result.ok(vo);
}

@Operation(summary = "新增标签关联")
@Log(title = "标签关联", type = "INSERT")
@PostMapping
public Result<Void> add(@RequestBody SkillTagRelSaveDTO dto) {
    SkillTagRel entity = new SkillTagRel();
    BeanUtils.copyProperties(dto, entity);
    skillTagRelService.save(entity);
    return Result.ok();
}

@Operation(summary = "修改标签关联")
@Log(title = "标签关联", type = "UPDATE")
@PutMapping
public Result<Void> update(@RequestBody SkillTagRelSaveDTO dto) {
    SkillTagRel entity = new SkillTagRel();
    BeanUtils.copyProperties(dto, entity);
    skillTagRelService.updateById(entity);
    return Result.ok();
}

@Operation(summary = "删除标签关联")
@Log(title = "标签关联", type = "DELETE")
@DeleteMapping("/{id}")
public Result<Void> delete(@PathVariable("id") Long id) {
    skillTagRelService.removeById(id);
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