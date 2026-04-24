/**
 * package com.itjiang.jiangoj.utils
 *
 * @author 江小康
 * date 2026/4/19 23:09
 * description
 */
package com.itjiang.common.utils;

import org.apache.commons.lang3.StringUtils;

/**
 * package com.itjiang.jiangoj.common
 *
 * @author 江小康
 * date 2026/4/19 23:09
 * description sql工具类
 */
public class SqlUtils {

    /**
     * 校验排序字段是否合法（防止 SQL 注入）
     *
     * @param sortField
     * @return
     */
    public static boolean validSortField(String sortField) {
        if (StringUtils.isBlank(sortField)) {
            return false;
        }
        return !StringUtils.containsAny(sortField, "=", "(", ")", " ");
    }
}
