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
 * description 用户创建请求
 */
@Data
public class UserAddRequest implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 用户昵称
     */
    private String userName;


    /**
     * 账号
     */
    private String userAccount;


    /**
     * 用户头像
     */
    private String userAvatar;


    /**
     * 用户角色: user, admin
     */
    private String userRole;


}
