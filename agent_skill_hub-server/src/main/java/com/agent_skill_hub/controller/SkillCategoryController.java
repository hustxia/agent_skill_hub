package com.agent_skill_hub.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.agent_skill_hub.dto.SkillCategoryPageDTO;
import com.agent_skill_hub.dto.SkillCategorySaveDTO;
import com.agent_skill_hub.service.SkillCategoryService;
import com.agent_skill_hub.entity.SkillCategory;
import com.agent_skill_hub.vo.SkillCategoryVO;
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
 * 技能分类 Controller
 */
@io.swagger.v3.oas.annotations.tags.Tag(name = "技能分类管理", description = "技能分类管理")
@RestController
@RequestMapping("/skill_category")
public class SkillCategoryController {

    // Service 注入无条件保留（理由见 import 区注释）
    @Autowired
    private SkillCategoryService skillCategoryService;
    // <gen:begin key="controller-body">

@Operation(summary = "分页查询技能分类")
@PostMapping("/page")
public Result<Page<SkillCategoryVO>> page(@RequestBody SkillCategoryPageDTO dto) {
    Page<SkillCategory> page = new Page<>(dto.getPageNum(), dto.getPageSize());
    LambdaQueryWrapper<SkillCategory> wrapper = new LambdaQueryWrapper<>();
        wrapper.orderByDesc(SkillCategory::getId);
    skillCategoryService.page(page, wrapper);
    Page<SkillCategoryVO> voPage = new Page<>();
    BeanUtils.copyProperties(page, voPage);
    List<SkillCategoryVO> records = page.getRecords().stream()
            .map(e -> {
                SkillCategoryVO vo = new SkillCategoryVO();
                BeanUtils.copyProperties(e, vo);
                return vo;
            })
            .toList();
    voPage.setRecords(records);
    return Result.ok(voPage);
}

@Operation(summary = "导出技能分类 Excel（按查询条件过滤；不传条件导出全部）")
@PostMapping("/export")
public ResponseEntity<byte[]> export(@RequestBody(required = false) SkillCategoryPageDTO query) throws IOException {
    // 复用列表页的筛选口径：导出的行必须和用户在页面上看到的一致，
    // 否则「筛出 20 条、导出 2000 条」会被当成 bug。
    LambdaQueryWrapper<SkillCategory> wrapper = new LambdaQueryWrapper<>();
    if (query != null) {
    }
    wrapper.orderByDesc(SkillCategory::getId);
    List<SkillCategory> rows = skillCategoryService.list(wrapper);
    try (Workbook wb = new XSSFWorkbook(); ByteArrayOutputStream bos = new ByteArrayOutputStream()) {
        Sheet sheet = wb.createSheet("技能分类");
        Row header = sheet.createRow(0);
        header.createCell(0).setCellValue("上级分类");
        header.createCell(1).setCellValue("分类名称");
        header.createCell(2).setCellValue("分类编码");
        header.createCell(3).setCellValue("分类图标");
        header.createCell(4).setCellValue("排序");
        header.createCell(5).setCellValue("分类说明");
        int rowIndex = 1;
        for (SkillCategory e : rows) {
            Row row = sheet.createRow(rowIndex++);
            row.createCell(0).setCellValue(cellNum(e.getParentId()));
            row.createCell(1).setCellValue(cellText(e.getCategoryName()));
            row.createCell(2).setCellValue(cellText(e.getCategoryCode()));
            row.createCell(3).setCellValue(cellText(e.getIcon()));
            row.createCell(4).setCellValue(cellNum(e.getSortNo()));
            row.createCell(5).setCellValue(cellText(e.getDescription()));
        }
        wb.write(bos);
        String fileName = URLEncoder.encode("技能分类.xlsx", StandardCharsets.UTF_8).replace("+", "%20");
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename*=UTF-8''" + fileName)
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(bos.toByteArray());
    }
}

@Operation(summary = "根据ID查询技能分类")
@GetMapping("/{id}")
public Result<SkillCategoryVO> getById(@PathVariable("id") Long id) {
    SkillCategory entity = skillCategoryService.getById(id);
    if (entity == null) {
        return Result.ok(null);
    }
    SkillCategoryVO vo = new SkillCategoryVO();
    BeanUtils.copyProperties(entity, vo);
    return Result.ok(vo);
}

@Operation(summary = "新增技能分类")
@Log(title = "技能分类", type = "INSERT")
@PostMapping
public Result<Void> add(@Valid @RequestBody SkillCategorySaveDTO dto) {
    SkillCategory entity = new SkillCategory();
    BeanUtils.copyProperties(dto, entity);
    skillCategoryService.save(entity);
    return Result.ok();
}

@Operation(summary = "修改技能分类")
@Log(title = "技能分类", type = "UPDATE")
@PutMapping
public Result<Void> update(@Valid @RequestBody SkillCategorySaveDTO dto) {
    SkillCategory entity = new SkillCategory();
    BeanUtils.copyProperties(dto, entity);
    skillCategoryService.updateById(entity);
    return Result.ok();
}

@Operation(summary = "删除技能分类")
@Log(title = "技能分类", type = "DELETE")
@DeleteMapping("/{id}")
public Result<Void> delete(@PathVariable("id") Long id) {
    skillCategoryService.removeById(id);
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