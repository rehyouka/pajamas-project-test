/*
 * Copyright 2026 the original author or authors.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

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
