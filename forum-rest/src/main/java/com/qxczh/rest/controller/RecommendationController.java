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
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@Api(value = "推荐接口", description = "基于用户行为的智能推荐")
@RestController
@RequestMapping("/recommendation")
public class RecommendationController extends BaseController {

    @Autowired
    private RecommendationService recommendationService;

    @ApiOperation("根据用户ID推荐相关帖子")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "userId", value = "用户ID", dataType = "Integer"),
            @ApiImplicitParam(name = "pageNo", value = "页码[从1开始]", dataType = "int"),
            @ApiImplicitParam(name = "length", value = "返回结果数量[默认20]", dataType = "int")
    })
    @GetMapping("/posts/{userId}")
    public QuarkResult recommendPostsForUser(
            @PathVariable("userId") Integer userId,
            @RequestParam(required = false, defaultValue = "1") int pageNo,
            @RequestParam(required = false, defaultValue = "20") int length) {
        QuarkResult result = restProcessor(() -> {
            Page<Posts> page = recommendationService.recommendPostsForUser(userId, pageNo - 1, length);
            return QuarkResult.ok(page.getContent(), page.getTotalElements(), page.getNumberOfElements());
        });
        return result;
    }

    @ApiOperation("根据用户ID推荐相关用户")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "userId", value = "用户ID", dataType = "Integer"),
            @ApiImplicitParam(name = "pageNo", value = "页码[从1开始]", dataType = "int"),
            @ApiImplicitParam(name = "length", value = "返回结果数量[默认20]", dataType = "int")
    })
    @GetMapping("/users/{userId}")
    public QuarkResult recommendUsersForUser(
            @PathVariable("userId") Integer userId,
            @RequestParam(required = false, defaultValue = "1") int pageNo,
            @RequestParam(required = false, defaultValue = "20") int length) {
        QuarkResult result = restProcessor(() -> {
            Page<User> page = recommendationService.recommendUsersForUser(userId, pageNo - 1, length);
            return QuarkResult.ok(page.getContent(), page.getTotalElements(), page.getNumberOfElements());
        });
        return result;
    }

    @ApiOperation("根据帖子ID推荐相关帖子")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "postsId", value = "帖子ID", dataType = "Integer"),
            @ApiImplicitParam(name = "limit", value = "推荐数量[默认10]", dataType = "int")
    })
    @GetMapping("/related/{postsId}")
    public QuarkResult recommendPostsForPosts(
            @PathVariable("postsId") Integer postsId,
            @RequestParam(required = false, defaultValue = "10") int limit) {
        QuarkResult result = restProcessor(() -> {
            List<Posts> postsList = recommendationService.recommendPostsForPosts(postsId, limit);
            return QuarkResult.ok(postsList);
        });
        return result;
    }
}
