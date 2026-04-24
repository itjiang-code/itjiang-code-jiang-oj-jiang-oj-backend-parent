/**
 * package com.itjiang.jiangoj.model.dto.user
 *
 * @author 江小康
 * date 2026/4/19 23:09
 * description
 */
package com.itjiang.model.dto.user;

import lombok.Data;

import java.io.Serializable;

/**
 * package com.itjiang.jiangoj.common
 *
 * @author 江小康
 * date 2026/4/19 23:09
 * description 用户更新个人信息请求
 */
@Data
public class UserUpdateMyRequest implements Serializable {
    private static final long serialVersionUID = 1L;


    /**
     * 用户昵称
     */
    private String userName;


    /**
     * 用户头像
     */
    private String userAvatar;


    /**
     * 简介
     */
    private String userProfile;
    
}
