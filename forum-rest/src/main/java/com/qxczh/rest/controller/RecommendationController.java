package com.qxczh.rest.controller;

import com.qxczh.common.base.BaseController;
import com.qxczh.common.dto.QuarkResult;
import com.qxczh.common.entity.Posts;
import com.qxczh.common.entity.User;
import com.qxczh.rest.service.RecommendationService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@Api(value = "智能推荐接口", description = "根据用户行为推荐相关帖子和用户")
@RestController
@RequestMapping("/recommendation")
public class RecommendationController extends BaseController {

    @Autowired
    private RecommendationService recommendationService;

    @ApiOperation("根据用户ID推荐相关帖子")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "userId", value = "用户ID", dataType = "int", required = true),
            @ApiImplicitParam(name = "limit", value = "推荐数量", dataType = "int", required = false, defaultValue = "10")
    })
    @GetMapping("/posts/{userId}")
    public QuarkResult recommendPostsForUser(
            @PathVariable("userId") Integer userId,
            @PathVariable(required = false, defaultValue = "10") int limit) {
        QuarkResult result = restProcessor(() -> {
            List<Posts> recommendedPosts = recommendationService.recommendPostsForUser(userId, limit);
            return QuarkResult.ok(recommendedPosts);
        });

        return result;
    }

    @ApiOperation("根据用户ID推荐相关用户")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "userId", value = "用户ID", dataType = "int", required = true),
            @ApiImplicitParam(name = "limit", value = "推荐数量", dataType = "int", required = false, defaultValue = "10")
    })
    @GetMapping("/users/{userId}")
    public QuarkResult recommendUsersForUser(
            @PathVariable("userId") Integer userId,
            @PathVariable(required = false, defaultValue = "10") int limit) {
        QuarkResult result = restProcessor(() -> {
            List<User> recommendedUsers = recommendationService.recommendUsersForUser(userId, limit);
            return QuarkResult.ok(recommendedUsers);
        });

        return result;
    }

    @ApiOperation("根据帖子ID推荐相关帖子")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "postsId", value = "帖子ID", dataType = "int", required = true),
            @ApiImplicitParam(name = "limit", value = "推荐数量", dataType = "int", required = false, defaultValue = "10")
    })
    @GetMapping("/related-posts/{postsId}")
    public QuarkResult recommendRelatedPosts(
            @PathVariable("postsId") Integer postsId,
            @PathVariable(required = false, defaultValue = "10") int limit) {
        QuarkResult result = restProcessor(() -> {
            List<Posts> recommendedPosts = recommendationService.recommendRelatedPosts(postsId, limit);
            return QuarkResult.ok(recommendedPosts);
        });

        return result;
    }
}
