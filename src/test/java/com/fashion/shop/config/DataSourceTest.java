package com.fashion.shop.config;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.SQLException;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import static org.assertj.core.api.Assertions.assertThat;


@SpringBootTest
@ActiveProfiles("test")
@DisplayName("데이터베이스 연결 테스트")
public class DataSourceTest {

    @Autowired
    private DataSource dataSource;

    @Test
    @DisplayName("DataSource가 정상적으로 주입된다.")
    void dataSource가_주입된다(){
        assertThat(dataSource).isNotNull();
    }

    @Test
    @DisplayName("데이터베이스 연결을 획득할 수 있다.")
    void 데이터베이스_연결을_획득할_수_있다() throws SQLException {
        try(Connection connection = dataSource.getConnection()) {
            assertThat(connection).isNotNull();
            assertThat(connection.isClosed()).isFalse();
        }
    }

    @Test
    @DisplayName("HikariCP Connection Pool이 설정되어 있다.")
    void HikariCP가_설정되어_있다(){
        assertThat(dataSource.getClass().getName()).contains("HikariDataSource");
    }

}
