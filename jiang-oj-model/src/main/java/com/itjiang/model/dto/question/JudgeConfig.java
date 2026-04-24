package com.itjiang.model.dto.question;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * package com.itjiang.jiangoj.model.dto.question
 *
 * @author 江小康
 * date 2026/4/20 22:11
 * description 题目配置
 */
@Data
public class JudgeConfig {

    /**
     * 时间限制(ms)
     */
    private long timeLimit;

    /**
     * 内存限制(kb)
     */
    private long memoryLimit;

    /**
     * 堆栈限制(kb)
     */
    private long stackLimit;


}
