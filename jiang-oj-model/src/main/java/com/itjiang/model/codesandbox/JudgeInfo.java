package com.itjiang.model.codesandbox;

import lombok.Data;

/**
 * package com.itjiang.jiangoj.model.dto.question
 *
 * @author 江小康
 * date 2026/4/20 22:11
 * description 判题信息
 */
@Data
public class JudgeInfo {

    /**
     * 程序执行信息
     */
    private String message;

    /**
     * 消耗的内存
     */
    private Long memory;

    /**
     * 消耗的时间
     */
    private Long time;
}
