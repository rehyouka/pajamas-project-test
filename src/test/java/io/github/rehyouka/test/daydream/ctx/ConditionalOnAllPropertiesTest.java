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

package io.github.rehyouka.test.daydream.ctx;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.TestPropertySource;

import io.github.rehyouka.test.AbstractApplicationTest;

/**
 * @author william
 * @since 2025/5/2
 */
@TestPropertySource(properties = "io.github.rehyouka.test.daydream.ctx.enableBean1=true")
@Import(ConditionalOnAllPropertiesTestConfiguration.class)
class ConditionalOnAllPropertiesTest extends AbstractApplicationTest {
    @Qualifier("conditionalOnAllPropertiesTestBean1")
    @Autowired(required = false)
    ConditionalOnAllPropertiesTestBean conditionalOnAllPropertiesTestBean1;

    @Qualifier("conditionalOnAllPropertiesTestBean2")
    @Autowired(required = false)
    ConditionalOnAllPropertiesTestBean conditionalOnAllPropertiesTestBean2;

    @Test
    void t0() throws Exception {
        Assertions.assertNotNull(this.conditionalOnAllPropertiesTestBean1);
    }

    @Test
    void t1() throws Exception {
        Assertions.assertNull(this.conditionalOnAllPropertiesTestBean2);
    }
}
