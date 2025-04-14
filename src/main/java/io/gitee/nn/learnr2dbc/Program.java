package io.gitee.nn.learnr2dbc;

import cn.dev33.satoken.SaManager;
import io.r2dbc.spi.Connection;
import io.r2dbc.spi.ConnectionFactories;
import io.r2dbc.spi.ConnectionFactory;
import org.reactivestreams.Publisher;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.r2dbc.repository.config.EnableR2dbcRepositories;
import reactor.core.publisher.Mono;

/**
 * <br>
 * Create by IDEA.
 *
 * @author 李会祥
 * @since 2025/4/8
 */
@EnableR2dbcRepositories
@SpringBootApplication
public class Program {
    public static void main(String[] args) {
//        SpringApplication.run(Program.class, args);
//        System.out.println(SaManager.getConfig());
        ConnectionFactory connectionFactory = ConnectionFactories.get("r2dbc:sqlite:///:memory:");

        Publisher<? extends Connection> connectionPublisher = connectionFactory.create();
        Mono.from(connectionPublisher)
                .flatMapMany(connection -> connection.createStatement("select 1").execute())
                .doOnNext(System.out::println)
                .subscribe();
    }
}
