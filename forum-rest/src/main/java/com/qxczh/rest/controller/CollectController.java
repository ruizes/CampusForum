package com.qxczh.rest.controller;

import com.qxczh.common.base.BaseController;
import com.qxczh.common.dto.QuarkResult;
import com.qxczh.common.entity.Collect;
import com.qxczh.common.entity.Posts;
import com.qxczh.common.entity.User;
import com.qxczh.rest.service.CollectService;
import com.qxczh.rest.service.PostsService;
import com.qxczh.rest.service.UserService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Api(value = "收藏接口", description = "帖子收藏功能")
@RestController
@RequestMapping("/collect")
public class CollectController extends BaseController {

    @Autowired
    private CollectService collectService;

    @Autowired
    private UserService userService;

    @Autowired
    private PostsService postsService;

    @ApiOperation("收藏帖子接口")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "token", value = "用户令牌", dataType = "String"),
            @ApiImplicitParam(name = "postsId", value = "帖子ID", dataType = "Integer")
    })
    @PostMapping("/posts/{postsId}")
    public QuarkResult collectPosts(
            @RequestParam String token,
            @PathVariable("postsId") Integer postsId) {
        QuarkResult result = restProcessor(() -> {
            User user = userService.getUserByToken(token);
            if (user == null) return QuarkResult.warn("用户不存在,请先登录！");
            
            Posts posts = postsService.findOne(postsId);
            if (posts == null) return QuarkResult.error("帖子不存在");
            
            Collect collect = collectService.collectPosts(user, posts);
            return QuarkResult.ok(collect);
        });
        return result;
    }

    @ApiOperation("取消收藏帖子接口")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "token", value = "用户令牌", dataType = "String"),
            @ApiImplicitParam(name = "postsId", value = "帖子ID", dataType = "Integer")
    })
    @DeleteMapping("/posts/{postsId}")
    public QuarkResult uncollectPosts(
            @RequestParam String token,
            @PathVariable("postsId") Integer postsId) {
        QuarkResult result = restProcessor(() -> {
            User user = userService.getUserByToken(token);
            if (user == null) return QuarkResult.warn("用户不存在,请先登录！");
            
            Posts posts = postsService.findOne(postsId);
            if (posts == null) return QuarkResult.error("帖子不存在");
            
            collectService.uncollectPosts(user, posts);
            return QuarkResult.ok();
        });
        return result;
    }

    @ApiOperation("判断是否收藏帖子接口")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "token", value = "用户令牌", dataType = "String"),
            @ApiImplicitParam(name = "postsId", value = "帖子ID", dataType = "Integer")
    })
    @GetMapping("/posts/{postsId}/status")
    public QuarkResult isCollected(
            @RequestParam String token,
            @PathVariable("postsId") Integer postsId) {
        QuarkResult result = restProcessor(() -> {
            User user = userService.getUserByToken(token);
            if (user == null) return QuarkResult.warn("用户不存在,请先登录！");
            
            Posts posts = postsService.findOne(postsId);
            if (posts == null) return QuarkResult.error("帖子不存在");
            
            boolean isCollected = collectService.isCollected(user, posts);
            return QuarkResult.ok(isCollected);
        });
        return result;
    }

    @ApiOperation("获取用户收藏列表接口")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "token", value = "用户令牌", dataType = "String"),
            @ApiImplicitParam(name = "page", value = "页码", dataType = "Integer", defaultValue = "1"),
            @ApiImplicitParam(name = "size", value = "每页数量", dataType = "Integer", defaultValue = "10")
    })
    @GetMapping("/user/collects")
    public QuarkResult getUserCollects(
            @RequestParam String token,
            @RequestParam(required = false, defaultValue = "1") int page,
            @RequestParam(required = false, defaultValue = "10") int size) {
        QuarkResult result = restProcessor(() -> {
            User user = userService.getUserByToken(token);
            if (user == null) return QuarkResult.warn("用户不存在,请先登录！");
            
            List<Collect> collects = collectService.getUserCollects(user, page, size);
            return QuarkResult.ok(collects);
        });
        return result;
    }

    @ApiOperation("获取用户收藏帖子列表接口")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "token", value = "用户令牌", dataType = "String"),
            @ApiImplicitParam(name = "page", value = "页码", dataType = "Integer", defaultValue = "1"),
            @ApiImplicitParam(name = "size", value = "每页数量", dataType = "Integer", defaultValue = "10")
    })
    @GetMapping("/user/posts")
    public QuarkResult getUserCollectedPosts(
            @RequestParam String token,
            @RequestParam(required = false, defaultValue = "1") int page,
            @RequestParam(required = false, defaultValue = "10") int size) {
        QuarkResult result = restProcessor(() -> {
            User user = userService.getUserByToken(token);
            if (user == null) return QuarkResult.warn("用户不存在,请先登录！");
            
            List<Posts> postsList = collectService.getUserCollectedPosts(user, page, size);
            return QuarkResult.ok(postsList);
        });
        return result;
    }
}