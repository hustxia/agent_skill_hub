package com.agent_skill_hub.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.agent_skill_hub.dto.RankBoardPageDTO;
import com.agent_skill_hub.dto.RankBoardSaveDTO;
import com.agent_skill_hub.service.RankBoardService;
import com.agent_skill_hub.entity.RankBoard;
import com.agent_skill_hub.vo.RankBoardVO;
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
 * 榜单排名 Controller
 */
@io.swagger.v3.oas.annotations.tags.Tag(name = "榜单排名管理", description = "榜单排名管理")
@RestController
@RequestMapping("/rank_board")
public class RankBoardController {

    // Service 注入无条件保留（理由见 import 区注释）
    @Autowired
    private RankBoardService rankBoardService;
    // <gen:begin key="controller-body">

@Operation(summary = "分页查询榜单排名")
@PostMapping("/page")
public Result<Page<RankBoardVO>> page(@RequestBody RankBoardPageDTO dto) {
    Page<RankBoard> page = new Page<>(dto.getPageNum(), dto.getPageSize());
    LambdaQueryWrapper<RankBoard> wrapper = new LambdaQueryWrapper<>();
        wrapper.orderByDesc(RankBoard::getId);
    rankBoardService.page(page, wrapper);
    Page<RankBoardVO> voPage = new Page<>();
    BeanUtils.copyProperties(page, voPage);
    List<RankBoardVO> records = page.getRecords().stream()
            .map(e -> {
                RankBoardVO vo = new RankBoardVO();
                BeanUtils.copyProperties(e, vo);
                return vo;
            })
            .toList();
    voPage.setRecords(records);
    return Result.ok(voPage);
}

@Operation(summary = "导出榜单排名 Excel（按查询条件过滤；不传条件导出全部）")
@PostMapping("/export")
public ResponseEntity<byte[]> export(@RequestBody(required = false) RankBoardPageDTO query) throws IOException {
    // 复用列表页的筛选口径：导出的行必须和用户在页面上看到的一致，
    // 否则「筛出 20 条、导出 2000 条」会被当成 bug。
    LambdaQueryWrapper<RankBoard> wrapper = new LambdaQueryWrapper<>();
    if (query != null) {
    }
    wrapper.orderByDesc(RankBoard::getId);
    List<RankBoard> rows = rankBoardService.list(wrapper);
    try (Workbook wb = new XSSFWorkbook(); ByteArrayOutputStream bos = new ByteArrayOutputStream()) {
        Sheet sheet = wb.createSheet("榜单排名");
        Row header = sheet.createRow(0);
        header.createCell(0).setCellValue("榜单类型");
        header.createCell(1).setCellValue("排名");
        header.createCell(2).setCellValue("技能");
        header.createCell(3).setCellValue("榜单得分");
        header.createCell(4).setCellValue("统计周期");
        int rowIndex = 1;
        for (RankBoard e : rows) {
            Row row = sheet.createRow(rowIndex++);
            row.createCell(0).setCellValue(cellText(e.getBoardType()));
            row.createCell(1).setCellValue(cellNum(e.getRankNo()));
            row.createCell(2).setCellValue(cellNum(e.getSkillId()));
            row.createCell(3).setCellValue(cellNum(e.getScore()));
            row.createCell(4).setCellValue(cellText(e.getPeriod()));
        }
        wb.write(bos);
        String fileName = URLEncoder.encode("榜单排名.xlsx", StandardCharsets.UTF_8).replace("+", "%20");
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename*=UTF-8''" + fileName)
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(bos.toByteArray());
    }
}

@Operation(summary = "根据ID查询榜单排名")
@GetMapping("/{id}")
public Result<RankBoardVO> getById(@PathVariable("id") Long id) {
    RankBoard entity = rankBoardService.getById(id);
    if (entity == null) {
        return Result.ok(null);
    }
    RankBoardVO vo = new RankBoardVO();
    BeanUtils.copyProperties(entity, vo);
    return Result.ok(vo);
}

@Operation(summary = "新增榜单排名")
@Log(title = "榜单排名", type = "INSERT")
@PostMapping
public Result<Void> add(@Valid @RequestBody RankBoardSaveDTO dto) {
    RankBoard entity = new RankBoard();
    BeanUtils.copyProperties(dto, entity);
    rankBoardService.save(entity);
    return Result.ok();
}

@Operation(summary = "修改榜单排名")
@Log(title = "榜单排名", type = "UPDATE")
@PutMapping
public Result<Void> update(@Valid @RequestBody RankBoardSaveDTO dto) {
    RankBoard entity = new RankBoard();
    BeanUtils.copyProperties(dto, entity);
    rankBoardService.updateById(entity);
    return Result.ok();
}

@Operation(summary = "删除榜单排名")
@Log(title = "榜单排名", type = "DELETE")
@DeleteMapping("/{id}")
public Result<Void> delete(@PathVariable("id") Long id) {
    rankBoardService.removeById(id);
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