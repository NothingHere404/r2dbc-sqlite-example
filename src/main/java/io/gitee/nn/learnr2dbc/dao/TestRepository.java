package io.gitee.nn.learnr2dbc.dao;

import io.gitee.nn.learnr2dbc.entity.Test;
import org.springframework.data.r2dbc.repository.R2dbcRepository;
import org.springframework.stereotype.Repository;

/**
 * <br>
 * Create by IDEA.
 *
 * @author 李会祥
 * @since 2025/4/14
 */
@Repository
public interface TestRepository extends R2dbcRepository<Test, Integer> {
}
