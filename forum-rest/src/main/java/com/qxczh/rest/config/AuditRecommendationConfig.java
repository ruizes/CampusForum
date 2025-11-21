package com.qxczh.rest.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.EnableScheduling;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@Configuration
@EnableScheduling
public class AuditRecommendationConfig {

    /**
     * 线程池配置，用于异步处理审核和推荐任务
     */
    @Bean(name = "auditRecommendationExecutor")
    public ExecutorService auditRecommendationExecutor() {
        return Executors.newFixedThreadPool(10);
    }

    /**
     * 敏感词匹配的正则表达式构建
     * @param keywords 敏感词列表
     * @return 正则表达式字符串
     */
    public String buildKeywordRegex(String... keywords) {
        if (keywords == null || keywords.length == 0) {
            return "";
        }
        // 对关键词进行转义，避免正则表达式特殊字符的影响
        StringBuilder regexBuilder = new StringBuilder();
        for (int i = 0; i < keywords.length; i++) {
            if (i > 0) {
                regexBuilder.append("|");
            }
            regexBuilder.append(escapeRegex(keywords[i]));
        }
        return regexBuilder.toString();
    }

    /**
     * 转义正则表达式中的特殊字符
     * @param input 输入字符串
     * @return 转义后的字符串
     */
    private String escapeRegex(String input) {
        if (input == null) {
            return "";
        }
        // 正则表达式中的特殊字符
        String regexSpecialChars = "\\.+*?[^]$(){}=!<>|:-";
        StringBuilder escaped = new StringBuilder();
        for (char c : input.toCharArray()) {
            if (regexSpecialChars.indexOf(c) != -1) {
                escaped.append('\\');
            }
            escaped.append(c);
        }
        return escaped.toString();
    }
}