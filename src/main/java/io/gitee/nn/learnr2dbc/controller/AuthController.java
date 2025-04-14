package io.gitee.nn.learnr2dbc.controller;

import cn.dev33.satoken.reactor.context.SaReactorHolder;
import cn.dev33.satoken.stp.StpUtil;
import cn.dev33.satoken.util.SaResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

/**
 * <br>
 * Create by IDEA.
 *
 * @author 李会祥
 * @since 2025/4/14
 */
@RestController
@RequestMapping("/auth")
public class AuthController {
    @GetMapping("/login")
    public Mono<SaResult> doLogin(String name, String password) {
        return SaReactorHolder.sync(() -> {
            if ("admin".equals(name) && "123456".equals(password)) {
                StpUtil.login(10001);
                return SaResult.ok("登录成功");
            }
            return SaResult.error("登录失败");
        });
    }
    
    @GetMapping("/logout")
    public Mono<SaResult> doLogout() {
        return SaReactorHolder.sync(() -> {
            StpUtil.logout();
            return SaResult.ok("注销成功");
        });
    }
}
