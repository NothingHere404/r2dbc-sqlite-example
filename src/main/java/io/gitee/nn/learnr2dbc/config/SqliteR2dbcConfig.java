package io.gitee.nn.learnr2dbc.config;

import io.gitee.n__n.sqlite.spring.data.r2dbc.support.SqliteMappingR2dbcConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.r2dbc.convert.MappingR2dbcConverter;
import org.springframework.data.r2dbc.convert.R2dbcCustomConversions;
import org.springframework.data.r2dbc.mapping.R2dbcMappingContext;

/**
 * <br>
 * Create by IDEA.
 *
 * @author 李会祥
 * @since 2025/4/14
 */
@Configuration(proxyBeanMethods = false)
public class SqliteR2dbcConfig {
    @Bean
    public MappingR2dbcConverter r2dbcConverter(R2dbcMappingContext mappingContext, R2dbcCustomConversions r2dbcCustomConversions) {
        return new SqliteMappingR2dbcConverter(mappingContext, r2dbcCustomConversions);
    }
}
