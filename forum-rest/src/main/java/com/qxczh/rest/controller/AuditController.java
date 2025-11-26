package com.qxczh.rest.controller;

import com.qxczh.common.base.BaseController;
import com.qxczh.common.dto.QuarkResult;
import com.qxczh.common.entity.AuditKeyword;
import com.qxczh.common.entity.AuditRecord;
import com.qxczh.rest.service.AuditService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Api(value = "审核接口", description = "帖子审核，关键词管理，审核记录查看")
@RestController
@RequestMapping("/audit")
public class AuditController extends BaseController {

    @Autowired
    private AuditService auditService;

    @ApiOperation("添加审核关键词")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "keyword", value = "关键词内容", dataType = "String"),
            @ApiImplicitParam(name = "type", value = "关键词类型", dataType = "String"),
            @ApiImplicitParam(name = "creator", value = "创建者", dataType = "String")
    })
    @PostMapping("/keyword")
    public QuarkResult addKeyword(AuditKeyword keyword) {
        QuarkResult result = restProcessor(() -> {
            AuditKeyword savedKeyword = auditService.addKeyword(keyword);
            return QuarkResult.ok(savedKeyword);
        });
        return result;
    }

    @ApiOperation("删除审核关键词")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "id", value = "关键词ID", dataType = "Integer")
    })
    @DeleteMapping("/keyword/{id}")
    public QuarkResult deleteKeyword(@PathVariable("id") Integer id) {
        QuarkResult result = restProcessor(() -> {
            auditService.deleteKeyword(id);
            return QuarkResult.ok();
        });
        return result;
    }

    @ApiOperation("更新审核关键词")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "id", value = "关键词ID", dataType = "Integer"),
            @ApiImplicitParam(name = "keyword", value = "关键词内容", dataType = "String"),
            @ApiImplicitParam(name = "type", value = "关键词类型", dataType = "String"),
            @ApiImplicitParam(name = "enabled", value = "是否启用", dataType = "Boolean")
    })
    @PutMapping("/keyword/{id}")
    public QuarkResult updateKeyword(@PathVariable("id") Integer id, AuditKeyword keyword) {
        QuarkResult result = restProcessor(() -> {
            keyword.setId(id);
            AuditKeyword updatedKeyword = auditService.updateKeyword(keyword);
            return QuarkResult.ok(updatedKeyword);
        });
        return result;
    }

    @ApiOperation("查询所有审核关键词")
    @GetMapping("/keywords")
    public QuarkResult getAllKeywords() {
        QuarkResult result = restProcessor(() -> {
            List<AuditKeyword> keywords = auditService.getAllKeywords();
            return QuarkResult.ok(keywords);
        });
        return result;
    }

    @ApiOperation("分页查询审核记录")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "pageNo", value = "页码[从1开始]", dataType = "int"),
            @ApiImplicitParam(name = "length", value = "返回结果数量[默认20]", dataType = "int")
    })
    @GetMapping("/records")
    public QuarkResult getAuditRecords(
            @RequestParam(required = false, defaultValue = "1") int pageNo,
            @RequestParam(required = false, defaultValue = "20") int length) {
        QuarkResult result = restProcessor(() -> {
            Page<AuditRecord> page = auditService.getAuditRecordsByPage(pageNo - 1, length);
            return QuarkResult.ok(page.getContent(), page.getTotalElements(), page.getNumberOfElements());
        });
        return result;
    }
}
