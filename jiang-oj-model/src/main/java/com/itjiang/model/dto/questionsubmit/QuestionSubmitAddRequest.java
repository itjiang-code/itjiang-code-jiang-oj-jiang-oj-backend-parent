/**
 * package com.itjiang.jiangoj.model.dto.post
 *
 * @author 江小康
 * date 2026/4/19 23:09
 * description
 */
package com.itjiang.model.dto.questionsubmit;

import com.baomidou.mybatisplus.annotation.TableField;
import lombok.Data;

import java.io.Serializable;

/**
 * package com.itjiang.jiangoj.common
 *
 * @author 江小康
 * date 2026/4/19 23:09
 * description 创建请求
 */
@Data
public class QuestionSubmitAddRequest implements Serializable {

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;

    /**
     * 编程语言
     */
    private String language;


    /**
     * 用户代码
     */
    private String code;


    /**
     * 题目 id
     */
    private Long questionId;


}
