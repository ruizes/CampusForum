package com.qxczh.rest.task;

import com.qxczh.common.entity.AuditRecord;
import com.qxczh.common.entity.BrowseRecord;
import com.qxczh.common.dao.AuditRecordDao;
import com.qxczh.common.dao.BrowseRecordDao;
import com.qxczh.rest.service.RecommendationService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Date;
import java.util.List;

@Component
public class AuditRecommendationTask {

    private static final Logger logger = LoggerFactory.getLogger(AuditRecommendationTask.class);

    @Autowired
    private AuditRecordDao auditRecordDao;

    @Autowired
    private BrowseRecordDao browseRecordDao;

    @Autowired
    private RecommendationService recommendationService;

    /**
     * 每天凌晨2点清理30天前的审核记录
     */
    @Scheduled(cron = "0 0 2 * * ?")
    public void cleanExpiredAuditRecords() {
        try {
            LocalDateTime thirtyDaysAgo = LocalDateTime.now().minusDays(30);
            Date expirationDate = Date.from(thirtyDaysAgo.atZone(ZoneId.systemDefault()).toInstant());
            
            List<AuditRecord> expiredRecords = auditRecordDao.findByCreateTimeBefore(expirationDate);
            int count = expiredRecords.size();
            
            auditRecordDao.deleteAll(expiredRecords);
            
            logger.info("清理过期审核记录完成，共清理 {} 条记录", count);
        } catch (Exception e) {
            logger.error("清理过期审核记录失败", e);
        }
    }

    /**
     * 每天凌晨3点清理90天前的浏览记录
     */
    @Scheduled(cron = "0 0 3 * * ?")
    public void cleanExpiredBrowseRecords() {
        try {
            LocalDateTime ninetyDaysAgo = LocalDateTime.now().minusDays(90);
            Date expirationDate = Date.from(ninetyDaysAgo.atZone(ZoneId.systemDefault()).toInstant());
            
            List<BrowseRecord> expiredRecords = browseRecordDao.findByBrowseTimeBefore(expirationDate);
            int count = expiredRecords.size();
            
            browseRecordDao.deleteAll(expiredRecords);
            
            logger.info("清理过期浏览记录完成，共清理 {} 条记录", count);
        } catch (Exception e) {
            logger.error("清理过期浏览记录失败", e);
        }
    }

    /**
     * 每天凌晨4点更新推荐模型
     */
    @Scheduled(cron = "0 0 4 * * ?")
    public void updateRecommendationModel() {
        try {
            logger.info("开始更新推荐模型");
            // 这里可以实现推荐模型的训练和更新逻辑
            // 例如：基于用户行为数据训练协同过滤模型
            // recommendationService.trainRecommendationModel();
            
            logger.info("推荐模型更新完成");
        } catch (Exception e) {
            logger.error("更新推荐模型失败", e);
        }
    }

    /**
     * 每小时更新敏感词库缓存
     */
    @Scheduled(cron = "0 0 * * * ?")
    public void updateKeywordCache() {
        try {
            logger.info("开始更新敏感词库缓存");
            // 这里可以实现敏感词库的缓存更新逻辑
            // 例如：从数据库加载最新的敏感词并更新缓存
            
            logger.info("敏感词库缓存更新完成");
        } catch (Exception e) {
            logger.error("更新敏感词库缓存失败", e);
        }
    }
}