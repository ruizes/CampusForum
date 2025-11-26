package com.qxczh.rest.controller;

import com.qxczh.common.base.BaseController;
import com.qxczh.common.dto.QuarkResult;
import com.qxczh.common.entity.Posts;
import com.qxczh.rest.service.AIAuditService;
import com.qxczh.rest.service.PostsService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Api(value = "AI审核接口", description = "违规关键词管理和审核记录查看")
@RestController
@RequestMapping("/ai-audit")
public class AIAuditController extends BaseController {

    @Autowired
    private AIAuditService aiAuditService;

    @Autowired
    private PostsService postsService;

    @ApiOperation("获取所有违规关键词")
    @GetMapping("/keywords")
    public QuarkResult getKeywords() {
        QuarkResult result = restProcessor(() -> {
            Iterable<String> keywords = aiAuditService.getKeywords();
            return QuarkResult.ok(keywords);
        });

        return result;
    }

    @ApiOperation("添加违规关键词")
    @ApiImplicitParam(name = "keyword", value = "违规关键词", dataType = "String", required = true)
    @PostMapping("/keywords")
    public QuarkResult addKeyword(@RequestParam String keyword) {
        QuarkResult result = restProcessor(() -> {
            aiAuditService.addKeyword(keyword);
            return QuarkResult.ok("关键词添加成功");
        });

        return result;
    }

    @ApiOperation("删除违规关键词")
    @ApiImplicitParam(name = "keyword", value = "违规关键词", dataType = "String", required = true)
    @DeleteMapping("/keywords")
    public QuarkResult removeKeyword(@RequestParam String keyword) {
        QuarkResult result = restProcessor(() -> {
            aiAuditService.removeKeyword(keyword);
            return QuarkResult.ok("关键词删除成功");
        });

        return result;
    }

    @ApiOperation("查看审核记录")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "auditStatus", value = "审核状态：0-待审核，1-审核通过，2-审核驳回", dataType = "int", required = false),
            @ApiImplicitParam(name = "pageNo", value = "页码[从1开始]", dataType = "int", required = false, defaultValue = "1"),
            @ApiImplicitParam(name = "length", value = "返回结果数量[默认20]", dataType = "int", required = false, defaultValue = "20")
    })
    @GetMapping("/records")
    public QuarkResult getAuditRecords(
            @RequestParam(required = false) Integer auditStatus,
            @RequestParam(required = false, defaultValue = "1") int pageNo,
            @RequestParam(required = false, defaultValue = "20") int length) {
        QuarkResult result = restProcessor(() -> {
            // 这里需要根据审核状态查询帖子记录，暂时返回所有帖子
            // 实际实现中应该添加一个根据审核状态查询的方法到PostsService
            Page<Posts> page = postsService.getPostsByPage("", "", pageNo - 1, length);
            return QuarkResult.ok(page.getContent(), page.getTotalElements(), page.getNumberOfElements());
        });

        return result;
    }
}