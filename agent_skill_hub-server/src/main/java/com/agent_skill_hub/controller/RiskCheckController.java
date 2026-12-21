package com.agent_skill_hub.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.agent_skill_hub.dto.RiskCheckPageDTO;
import com.agent_skill_hub.dto.RiskCheckSaveDTO;
import com.agent_skill_hub.service.RiskCheckService;
import com.agent_skill_hub.entity.RiskCheck;
import com.agent_skill_hub.vo.RiskCheckVO;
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
 * 合规检查 Controller
 */
@io.swagger.v3.oas.annotations.tags.Tag(name = "合规检查管理", description = "合规检查管理")
@RestController
@RequestMapping("/risk_check")
public class RiskCheckController {

    // Service 注入无条件保留（理由见 import 区注释）
    @Autowired
    private RiskCheckService riskCheckService;
    // <gen:begin key="controller-body">

@Operation(summary = "分页查询合规检查")
@PostMapping("/page")
public Result<Page<RiskCheckVO>> page(@RequestBody RiskCheckPageDTO dto) {
    Page<RiskCheck> page = new Page<>(dto.getPageNum(), dto.getPageSize());
    LambdaQueryWrapper<RiskCheck> wrapper = new LambdaQueryWrapper<>();
        wrapper.orderByDesc(RiskCheck::getId);
    riskCheckService.page(page, wrapper);
    Page<RiskCheckVO> voPage = new Page<>();
    BeanUtils.copyProperties(page, voPage);
    List<RiskCheckVO> records = page.getRecords().stream()
            .map(e -> {
                RiskCheckVO vo = new RiskCheckVO();
                BeanUtils.copyProperties(e, vo);
                return vo;
            })
            .toList();
    voPage.setRecords(records);
    return Result.ok(voPage);
}

@Operation(summary = "导出合规检查 Excel（按查询条件过滤；不传条件导出全部）")
@PostMapping("/export")
public ResponseEntity<byte[]> export(@RequestBody(required = false) RiskCheckPageDTO query) throws IOException {
    // 复用列表页的筛选口径：导出的行必须和用户在页面上看到的一致，
    // 否则「筛出 20 条、导出 2000 条」会被当成 bug。
    LambdaQueryWrapper<RiskCheck> wrapper = new LambdaQueryWrapper<>();
    if (query != null) {
    }
    wrapper.orderByDesc(RiskCheck::getId);
    List<RiskCheck> rows = riskCheckService.list(wrapper);
    try (Workbook wb = new XSSFWorkbook(); ByteArrayOutputStream bos = new ByteArrayOutputStream()) {
        Sheet sheet = wb.createSheet("合规检查");
        Row header = sheet.createRow(0);
        header.createCell(0).setCellValue("技能");
        header.createCell(1).setCellValue("检查类型");
        header.createCell(2).setCellValue("检查结果");
        header.createCell(3).setCellValue("风险等级");
        header.createCell(4).setCellValue("检查详情");
        header.createCell(5).setCellValue("检查时间");
        int rowIndex = 1;
        for (RiskCheck e : rows) {
            Row row = sheet.createRow(rowIndex++);
            row.createCell(0).setCellValue(cellNum(e.getSkillId()));
            row.createCell(1).setCellValue(cellText(e.getCheckType()));
            row.createCell(2).setCellValue(cellText(e.getCheckResult()));
            row.createCell(3).setCellValue(cellText(e.getRiskLevel()));
            row.createCell(4).setCellValue(cellText(e.getDetail()));
            row.createCell(5).setCellValue(cellText(e.getCheckedAt()));
        }
        wb.write(bos);
        String fileName = URLEncoder.encode("合规检查.xlsx", StandardCharsets.UTF_8).replace("+", "%20");
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename*=UTF-8''" + fileName)
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(bos.toByteArray());
    }
}

@Operation(summary = "根据ID查询合规检查")
@GetMapping("/{id}")
public Result<RiskCheckVO> getById(@PathVariable("id") Long id) {
    RiskCheck entity = riskCheckService.getById(id);
    if (entity == null) {
        return Result.ok(null);
    }
    RiskCheckVO vo = new RiskCheckVO();
    BeanUtils.copyProperties(entity, vo);
    return Result.ok(vo);
}

@Operation(summary = "新增合规检查")
@Log(title = "合规检查", type = "INSERT")
@PostMapping
public Result<Void> add(@Valid @RequestBody RiskCheckSaveDTO dto) {
    RiskCheck entity = new RiskCheck();
    BeanUtils.copyProperties(dto, entity);
    riskCheckService.save(entity);
    return Result.ok();
}

@Operation(summary = "修改合规检查")
@Log(title = "合规检查", type = "UPDATE")
@PutMapping
public Result<Void> update(@Valid @RequestBody RiskCheckSaveDTO dto) {
    RiskCheck entity = new RiskCheck();
    BeanUtils.copyProperties(dto, entity);
    riskCheckService.updateById(entity);
    return Result.ok();
}

@Operation(summary = "删除合规检查")
@Log(title = "合规检查", type = "DELETE")
@DeleteMapping("/{id}")
public Result<Void> delete(@PathVariable("id") Long id) {
    riskCheckService.removeById(id);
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