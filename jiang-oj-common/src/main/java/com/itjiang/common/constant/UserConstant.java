/**
 * package com.itjiang.jiangoj.constant
 *
 * @author 江小康
 * date 2026/4/19 23:09
 * description
 */
package com.itjiang.common.constant;


/**
 * package com.itjiang.jiangoj.constant
 *
 * @author 江小康
 * date 2026/4/19 23:17
 * description 用户常量
 */
public interface UserConstant {


   /**
     * 用户登录态键
     */
    String USER_LOGIN_STATE = "user_login";

    //  region 权限


   /**
    * 默认权限
    */
    String DEFAULT_ROLE = "user";


    /**
     * 管理员权限
     */
    String ADMIN_ROLE = "admin";


    /**
     * 封号权限
     */
    String BAN_ROLE = "ban";

    // endregion
}

