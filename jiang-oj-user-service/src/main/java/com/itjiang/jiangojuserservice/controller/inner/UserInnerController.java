package com.itjiang.jiangojuserservice.controller.inner;

import com.itjiang.jiangojserviceclient.service.UserFeignClient;
import com.itjiang.jiangojuserservice.service.UserService;
import com.itjiang.model.entity.User;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Collection;
import java.util.List;

/**
 * package com.itjiang.jiangojuserservice.inner
 *
 * @author 江小康
 * date 2026/4/24 21:35
 * description 该服务式给内部调用的,不是给前端的
 */
@RestController
@RequestMapping("/inner")
public class UserInnerController implements UserFeignClient {

    @Resource
    private UserService userService;

    @Override
    @GetMapping("/get/id")
    public User getById(@RequestParam("userId") Long userId) {
        return userService.getById( userId);
    }

    @Override
    @GetMapping("/list/ids")
    public List<User> listByIds(@RequestParam ("idList") Collection< Long> idList) {
        return userService.listByIds(idList);
    }
}
