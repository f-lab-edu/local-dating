package com.local_dating.user_service.config;

import com.querydsl.jpa.impl.JPAQueryFactory;
import jakarta.persistence.EntityManager;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/** 복잡한 조회에서 사용할 QueryDSL JPAQueryFactory를 제공한다. */
@Configuration(proxyBeanMethods = false)
public class QueryDslConfig {
    @Bean
    JPAQueryFactory jpaQueryFactory(EntityManager entityManager) {
        // Spring이 관리하는 트랜잭션 연동 EntityManager를 사용한다.
        return new JPAQueryFactory(entityManager);
    }
}
