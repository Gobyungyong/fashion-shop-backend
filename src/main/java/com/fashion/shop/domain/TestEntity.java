package com.fashion.shop.domain;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;


@Entity
@Table(name = "test_connection")
@Getter
@NoArgsConstructor
public class TestEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String message;

    public TestEntity(String message) {
        this.message = message;
    }

    public void updateMessage(String message){
        this.message = message;
    }
}
