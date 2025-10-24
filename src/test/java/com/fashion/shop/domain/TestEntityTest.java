package com.fashion.shop.domain;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;
import org.springframework.test.context.ActiveProfiles;

@DataJpaTest
@ActiveProfiles("test")
@DisplayName("TestEntity JPA 매핑 테스트")
public class TestEntityTest {

    @Autowired
    private TestEntityManager entityManager;

    @Test
    @DisplayName("Entity를 저장하고 조회할 수 있다.")
    void Entity를_저장하고_조회할_수_있다(){
        TestEntity entity = new TestEntity("Hello, world");

        TestEntity savedEntity = entityManager.persistAndFlush(entity);
        entityManager.clear();

        TestEntity foundEntity = entityManager.find(TestEntity.class, savedEntity.getId());

        assertThat(foundEntity).isNotNull();
        assertThat(foundEntity.getId()).isEqualTo(savedEntity.getId());
        assertThat(foundEntity.getMessage()).isEqualTo(savedEntity.getMessage());
    }

    @Test
    @DisplayName("ID가 자동으로 생성된다.")
    void ID가_자동으로_생성된다(){
        TestEntity entity = new TestEntity("Test Message");

        TestEntity savedEntity = entityManager.persistAndFlush(entity);
        entityManager.clear();

        assertThat(savedEntity.getId()).isNotNull();
        assertThat(savedEntity.getId()).isGreaterThan(0L);
    }

    @Test
    @DisplayName("Message 필드를 업데이트 할 수 있다.")
    void Message_필드를_업데이트_할_수_있다(){
        TestEntity entity = new TestEntity("Original Message");
        TestEntity savedEntity = entityManager.persistAndFlush(entity);
        Long id = savedEntity.getId();

        entityManager.clear();
        TestEntity foundEntity = entityManager.find(TestEntity.class, id);
        foundEntity.updateMessage("Updated Message");
        entityManager.flush();

        entityManager.clear();
        TestEntity updatedEntity = entityManager.find(TestEntity.class, id);
        assertThat(updatedEntity.getMessage()).isEqualTo("Updated Message");
    }
}
