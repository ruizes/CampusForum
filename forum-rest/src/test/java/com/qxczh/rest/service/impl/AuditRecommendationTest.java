package com.qxczh.rest.service.impl;

import com.qxczh.common.entity.AuditKeyword;
import com.qxczh.common.entity.AuditRecord;
import com.qxczh.common.entity.Posts;
import com.qxczh.common.entity.User;
import com.qxczh.common.enums.PostsStatusEnum;
import com.qxczh.common.enums.SensitiveTypeEnum;
import com.qxczh.rest.service.AuditService;
import com.qxczh.rest.service.RecommendationService;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import java.util.List;

import static org.junit.Assert.*;

@RunWith(SpringRunner.class)
@SpringBootTest
public class AuditRecommendationTest {

    @Autowired
    private AuditService auditService;

    @Autowired
    private RecommendationService recommendationService;

    @Test
    public void testAuditPosts() {
        // 创建测试用户
        User user = new User();
        user.setId(1);
        user.setUsername("testuser");

        // 创建测试帖子
        Posts posts = new Posts();
        posts.setId(1);
        posts.setTitle("测试帖子标题");
        posts.setContent("这是一个测试帖子内容，包含敏感词习近平");
        posts.setUser(user);

        // 测试AI审核
        AuditRecord auditRecord = auditService.auditPosts(posts, user);
        assertNotNull(auditRecord);
        assertEquals(PostsStatusEnum.FORBIDDEN.getCode(), posts.getStatus());
        assertEquals("内容包含敏感词", auditRecord.getReason());

        System.out.println("AI审核测试完成，帖子状态：" + posts.getStatus() + "，审核原因：" + auditRecord.getReason());
    }

    @Test
    public void testKeywordManagement() {
        // 添加测试关键词
        AuditKeyword keyword = new AuditKeyword();
        keyword.setKeyword("测试敏感词");
        keyword.setType(SensitiveTypeEnum.POLITICS.getType());
        keyword.setStatus(1);

        AuditKeyword savedKeyword = auditService.addKeyword(keyword);
        assertNotNull(savedKeyword);
        assertEquals("测试敏感词", savedKeyword.getKeyword());

        // 获取所有关键词
        List<AuditKeyword> keywords = auditService.getAllKeywords();
        assertTrue(keywords.size() > 0);

        // 更新关键词
        savedKeyword.setStatus(0);
        AuditKeyword updatedKeyword = auditService.updateKeyword(savedKeyword);
        assertEquals(0, updatedKeyword.getStatus());

        // 删除关键词
        auditService.deleteKeyword(savedKeyword.getId());
        AuditKeyword deletedKeyword = auditService.getKeywordById(savedKeyword.getId());
        assertNull(deletedKeyword);

        System.out.println("关键词管理测试完成");
    }

    @Test
    public void testManualAudit() {
        // 创建测试用户
        User user = new User();
        user.setId(1);
        user.setUsername("testuser");

        // 创建测试帖子
        Posts posts = new Posts();
        posts.setId(2);
        posts.setTitle("人工审核测试帖子");
        posts.setContent("这是一个需要人工审核的帖子");
        posts.setUser(user);
        posts.setStatus(PostsStatusEnum.AUDITING.getCode());

        // 测试人工审核通过
        AuditRecord auditRecord = auditService.manualAuditPosts(posts, 1, 1, "内容合规");
        assertNotNull(auditRecord);
        assertEquals(PostsStatusEnum.PUBLISHED.getCode(), posts.getStatus());
        assertEquals("内容合规", auditRecord.getReason());

        System.out.println("人工审核测试完成，帖子状态：" + posts.getStatus() + "，审核原因：" + auditRecord.getReason());
    }

    @Test
    public void testRecommendation() {
        // 创建测试用户
        User user = new User();
        user.setId(1);
        user.setUsername("testuser");

        // 测试基于用户行为的推荐
        List<Posts> recommendedPosts = recommendationService.recommendPostsByUserBehavior(user, 5);
        assertNotNull(recommendedPosts);
        System.out.println("基于用户行为推荐帖子数量：" + recommendedPosts.size());

        // 测试获取用户兴趣标签
        List<String> interestLabels = recommendationService.getUserInterestLabels(user);
        assertNotNull(interestLabels);
        System.out.println("用户兴趣标签：" + interestLabels);
    }
}
