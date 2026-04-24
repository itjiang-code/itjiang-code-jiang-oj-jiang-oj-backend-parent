package com.itjiang.model.dto.user;

import lombok.Data;

import java.io.Serializable;

/**
 * package com.itjiang.jiangoj.common
 *
 * @author 江小康
 * date 2026/4/19 23:09
 * description 用户更新请求
 */
@Data
public class UserUpdateRequest implements Serializable {
    private static final long serialVersionUID = 1L;

    /**
     * id
     */
    private Long id;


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


    /**
     * 用户角色：user/admin/ban
     */
    private String userRole;

}
