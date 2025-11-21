package com.qxczh.rest.controller;

import com.qxczh.common.base.BaseController;
import com.qxczh.common.dto.QuarkResult;
import com.qxczh.common.entity.AuditKeyword;
import com.qxczh.common.entity.AuditRecord;
import com.qxczh.common.entity.Posts;
import com.qxczh.rest.service.AuditService;
import com.qxczh.rest.service.PostsService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Api(value = "审核接口", description = "帖子审核、关键词管理")
@RestController
@RequestMapping("/audit")
public class AuditController extends BaseController {

    @Autowired
    private AuditService auditService;

    @Autowired
    private PostsService postsService;

    @ApiOperation("AI审核帖子接口")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "postsId", value = "帖子ID", dataType = "Integer"),
    })
    @PostMapping("/ai-audit/{postsId}")
    public QuarkResult aiAuditPosts(@PathVariable("postsId") Integer postsId) {
        QuarkResult result = restProcessor(() -> {
            Posts posts = postsService.findOne(postsId);
            if (posts == null) return QuarkResult.error("帖子不存在");
            
            AuditRecord auditRecord = auditService.auditPosts(posts, posts.getUser());
            return QuarkResult.ok(auditRecord);
        });
        return result;
    }

    @ApiOperation("人工审核帖子接口")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "postsId", value = "帖子ID", dataType = "Integer"),
            @ApiImplicitParam(name = "auditorId", value = "审核人员ID", dataType = "Integer"),
            @ApiImplicitParam(name = "result", value = "审核结果（1：通过，2：拦截，3：待审核）", dataType = "Integer"),
            @ApiImplicitParam(name = "reason", value = "审核原因", dataType = "String")
    })
    @PostMapping("/manual-audit/{postsId}")
    public QuarkResult manualAuditPosts(
            @PathVariable("postsId") Integer postsId,
            @RequestParam Integer auditorId,
            @RequestParam Integer result,
            @RequestParam(required = false) String reason) {
        QuarkResult resultObj = restProcessor(() -> {
            Posts posts = postsService.findOne(postsId);
            if (posts == null) return QuarkResult.error("帖子不存在");
            
            AuditRecord auditRecord = auditService.manualAuditPosts(posts, auditorId, result, reason);
            return QuarkResult.ok(auditRecord);
        });
        return resultObj;
    }

    @ApiOperation("添加审核关键词接口")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "keyword", value = "关键词内容", dataType = "String"),
            @ApiImplicitParam(name = "type", value = "关键词类型（1：敏感词，2：广告词，3：违规词等）", dataType = "Integer"),
            @ApiImplicitParam(name = "status", value = "状态（1：启用，0：禁用）", dataType = "Integer")
    })
    @PostMapping("/keyword")
    public QuarkResult addKeyword(AuditKeyword keyword) {
        QuarkResult result = restProcessor(() -> {
            AuditKeyword savedKeyword = auditService.addKeyword(keyword);
            return QuarkResult.ok(savedKeyword);
        });
        return result;
    }

    @ApiOperation("删除审核关键词接口")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "id", value = "关键词ID", dataType = "Integer"),
    })
    @DeleteMapping("/keyword/{id}")
    public QuarkResult deleteKeyword(@PathVariable("id") Integer id) {
        QuarkResult result = restProcessor(() -> {
            auditService.deleteKeyword(id);
            return QuarkResult.ok();
        });
        return result;
    }

    @ApiOperation("更新审核关键词接口")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "id", value = "关键词ID", dataType = "Integer"),
            @ApiImplicitParam(name = "keyword", value = "关键词内容", dataType = "String"),
            @ApiImplicitParam(name = "type", value = "关键词类型（1：敏感词，2：广告词，3：违规词等）", dataType = "Integer"),
            @ApiImplicitParam(name = "status", value = "状态（1：启用，0：禁用）", dataType = "Integer")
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

    @ApiOperation("获取所有审核关键词接口")
    @GetMapping("/keywords")
    public QuarkResult getAllKeywords() {
        QuarkResult result = restProcessor(() -> {
            List<AuditKeyword> keywords = auditService.getAllKeywords();
            return QuarkResult.ok(keywords);
        });
        return result;
    }

    @ApiOperation("获取启用的审核关键词接口")
    @GetMapping("/keywords/enabled")
    public QuarkResult getEnabledKeywords() {
        QuarkResult result = restProcessor(() -> {
            List<AuditKeyword> keywords = auditService.getEnabledKeywords();
            return QuarkResult.ok(keywords);
        });
        return result;
    }

    @ApiOperation("获取审核记录接口")
    @GetMapping("/records")
    public QuarkResult getAuditRecords() {
        QuarkResult result = restProcessor(() -> {
            List<AuditRecord> records = auditService.getAuditRecords();
            return QuarkResult.ok(records);
        });
        return result;
    }

    @ApiOperation("根据帖子获取审核记录接口")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "postsId", value = "帖子ID", dataType = "Integer"),
    })
    @GetMapping("/records/{postsId}")
    public QuarkResult getAuditRecordsByPosts(@PathVariable("postsId") Integer postsId) {
        QuarkResult result = restProcessor(() -> {
            Posts posts = postsService.findOne(postsId);
            if (posts == null) return QuarkResult.error("帖子不存在");
            
            List<AuditRecord> records = auditService.getAuditRecordsByPosts(posts);
            return QuarkResult.ok(records);
        });
        return result;
    }
}