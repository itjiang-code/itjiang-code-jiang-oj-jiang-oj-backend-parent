/**
 * package com.itjiang.jiangoj.model.dto.post
 *
 * @author 江小康
 * date 2026/4/19 23:09
 * description
 */
package com.itjiang.model.dto.question;

import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
 * package com.itjiang.jiangoj.common
 *
 * @author 江小康
 * date 2026/4/19 23:09
 * description 编辑请求
 */
@Data
public class QuestionEditRequest implements Serializable {

    private static final long serialVersionUID = 1L;


    /**
     * id
     */
    private Long id;


    /**
     * 标题
     */
    private String title;


    /**
     * 内容
     */
    private String content;


    /**
     * 标签列表
     */
    private List<String> tags;


    /**
     * 题目答案
     */
    private String answer;


    /**
     * 判题用例（json 数组）
     */
    private List<JudgeCase> judgeCase;


    /**
     * 判题配置（json 对象）
     */
    private JudgeConfig judgeConfig;


}
