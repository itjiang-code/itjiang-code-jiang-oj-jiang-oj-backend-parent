/**
 * package com.itjiang.jiangoj.mapper
 *
 * @author 江小康
 * date 2026/4/19 23:09
 * description
 */
package com.itjiang.jiangojuserservice.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.itjiang.model.entity.User;
import org.apache.ibatis.annotations.Mapper;

/**
 * package com.itjiang.jiangoj.common
 *
 * @author 江小康
 * date 2026/4/19 23:09
 * description 用户数据库操作
 */
@Mapper
public interface UserMapper extends BaseMapper<User> {

}




