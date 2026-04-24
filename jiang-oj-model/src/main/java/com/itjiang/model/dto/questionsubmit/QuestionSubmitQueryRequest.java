package com.itjiang.model.dto.questionsubmit;

import com.baomidou.mybatisplus.annotation.TableField;
import com.itjiang.common.common.PageRequest;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;

/**
 * package com.itjiang.jiangoj.model.dto.questionsubmit
 *
 * @author 江小康
 * date 2026/4/21 9:53
 * description 查询请求
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class QuestionSubmitQueryRequest  extends PageRequest implements Serializable {

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;

    /**
     * 编程语言
     */
    private String language;

    /**
     * 提交状态
     */
    private Integer status;

    /**
     * 题目 id
     */
    private Long questionId;

    /**
     * 用户 id
     */
    private Long userId;
}
