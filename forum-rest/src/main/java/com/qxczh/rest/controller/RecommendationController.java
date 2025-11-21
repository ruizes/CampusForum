package com.qxczh.rest.controller;

import com.qxczh.common.base.BaseController;
import com.qxczh.common.dto.QuarkResult;
import com.qxczh.common.entity.Posts;
import com.qxczh.common.entity.User;
import com.qxczh.rest.service.PostsService;
import com.qxczh.rest.service.RecommendationService;
import com.qxczh.rest.service.UserService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Api(value = "智能推荐接口", description = "基于用户行为的帖子和用户推荐")
@RestController
@RequestMapping("/recommendation")
public class RecommendationController extends BaseController {

    @Autowired
    private RecommendationService recommendationService;

    @Autowired
    private UserService userService;

    @Autowired
    private PostsService postsService;

    @ApiOperation("根据用户行为推荐帖子接口")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "token", value = "用户令牌", dataType = "String"),
            @ApiImplicitParam(name = "limit", value = "推荐数量", dataType = "Integer", defaultValue = "10")
    })
    @GetMapping("/posts")
    public QuarkResult recommendPostsByUserBehavior(
            @RequestParam String token,
            @RequestParam(required = false, defaultValue = "10") int limit) {
        QuarkResult result = restProcessor(() -> {
            User user = userService.getUserByToken(token);
            if (user == null) return QuarkResult.warn("用户不存在,请先登录！");
            
            List<Posts> recommendedPosts = recommendationService.recommendPostsByUserBehavior(user, limit);
            return QuarkResult.ok(recommendedPosts);
        });
        return result;
    }

    @ApiOperation("根据帖子推荐相似帖子接口")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "postsId", value = "帖子ID", dataType = "Integer"),
            @ApiImplicitParam(name = "limit", value = "推荐数量", dataType = "Integer", defaultValue = "5")
    })
    @GetMapping("/posts/{postsId}/similar")
    public QuarkResult recommendSimilarPosts(
            @PathVariable("postsId") Integer postsId,
            @RequestParam(required = false, defaultValue = "5") int limit) {
        QuarkResult result = restProcessor(() -> {
            Posts posts = postsService.findOne(postsId);
            if (posts == null) return QuarkResult.error("帖子不存在");
            
            List<Posts> similarPosts = recommendationService.recommendSimilarPosts(posts, limit);
            return QuarkResult.ok(similarPosts);
        });
        return result;
    }

    @ApiOperation("根据用户推荐相似用户接口")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "token", value = "用户令牌", dataType = "String"),
            @ApiImplicitParam(name = "limit", value = "推荐数量", dataType = "Integer", defaultValue = "5")
    })
    @GetMapping("/users")
    public QuarkResult recommendSimilarUsers(
            @RequestParam String token,
            @RequestParam(required = false, defaultValue = "5") int limit) {
        QuarkResult result = restProcessor(() -> {
            User user = userService.getUserByToken(token);
            if (user == null) return QuarkResult.warn("用户不存在,请先登录！");
            
            List<User> similarUsers = recommendationService.recommendSimilarUsers(user, limit);
            return QuarkResult.ok(similarUsers);
        });
        return result;
    }

    @ApiOperation("记录用户浏览行为接口")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "token", value = "用户令牌", dataType = "String"),
            @ApiImplicitParam(name = "postsId", value = "帖子ID", dataType = "Integer"),
            @ApiImplicitParam(name = "duration", value = "浏览时长（秒）", dataType = "Integer")
    })
    @PostMapping("/browse")
    public QuarkResult recordUserBrowse(
            @RequestParam String token,
            @RequestParam Integer postsId,
            @RequestParam(required = false) Integer duration) {
        QuarkResult result = restProcessor(() -> {
            User user = userService.getUserByToken(token);
            if (user == null) return QuarkResult.warn("用户不存在,请先登录！");
            
            Posts posts = postsService.findOne(postsId);
            if (posts == null) return QuarkResult.error("帖子不存在");
            
            recommendationService.recordUserBrowse(user, posts, duration);
            return QuarkResult.ok();
        });
        return result;
    }

    @ApiOperation("获取用户兴趣标签接口")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "token", value = "用户令牌", dataType = "String")
    })
    @GetMapping("/interest-labels")
    public QuarkResult getUserInterestLabels(@RequestParam String token) {
        QuarkResult result = restProcessor(() -> {
            User user = userService.getUserByToken(token);
            if (user == null) return QuarkResult.warn("用户不存在,请先登录！");
            
            List<String> interestLabels = recommendationService.getUserInterestLabels(user);
            return QuarkResult.ok(interestLabels);
        });
        return result;
    }
}