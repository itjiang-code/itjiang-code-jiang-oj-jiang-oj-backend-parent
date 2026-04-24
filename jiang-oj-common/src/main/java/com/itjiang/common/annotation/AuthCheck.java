/**
 * package com.itjiang.jiangoj.annotation
 *
 * @author 江小康
 * date 2026/4/19 23:09
 * description
 */
package com.itjiang.common.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;


/**
 * package com.itjiang.jiangoj.common
 *
 * @author 江小康
 * date 2026/4/19 23:09
 * description 权限校验注解
 */
@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
public @interface AuthCheck {

    /**
     * 必须有某个角色
     *
     * @return
     */
    String mustRole() default "";

}

