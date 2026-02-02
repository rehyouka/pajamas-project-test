package io.github.rehyouka.test.daydream.kv;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.aop.support.AopUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.ActiveProfiles;

import io.github.rehyouka.jdbc.api.WithoutDataSource;
import io.github.rehyouka.test.AbstractApplicationTest;
import io.github.rehyouka.test.services.RedissonService;

/**
 * @author william
 * @since 2025/3/30
 */
@WithoutDataSource
@ActiveProfiles("redisson")
class ClusterSynchronizedTest extends AbstractApplicationTest {
    @Autowired
    RedissonService service;

    @Test
    void t0() throws Exception {
        Assertions.assertTrue(AopUtils.isAopProxy(this.service));
    }

    @Test
    void t11() throws Exception {
        this.service.t1();
    }

    @Test
    void t12() throws Exception {
        this.service.t1();
    }
}
