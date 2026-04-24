/**
 * package com.itjiang.jiangoj.model.dto.post
 *
 * @author 江小康
 * date 2026/4/19 23:09
 * description
 */
package com.itjiang.model.dto.question;


import com.itjiang.common.common.PageRequest;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;
import java.util.List;

/**
 * package com.itjiang.jiangoj.common
 *
 * @author 江小康
 * date 2026/4/19 23:09
 * description 查询请求
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class QuestionQueryRequest extends PageRequest implements Serializable {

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
     * 创建用户 id
     */
    private Long userId;


}
