package io.gitee.nn.learnr2dbc.controller;

import io.gitee.nn.learnr2dbc.dao.TestRepository;
import io.gitee.nn.learnr2dbc.entity.Test;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

/**
 * <br>
 * Create by IDEA.
 *
 * @author 李会祥
 * @since 2025/4/11
 */
@RestController
@RequiredArgsConstructor
public class TestController {
    private final TestRepository testRepository;

    @GetMapping("/test2")
    public Flux<Test> getTestList() {
        return testRepository.findAll();
    }
}
