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

import org.springframework.context.annotation.Bean;

import io.github.rehyouka.ctx.property.ConditionalOnAllProperties;

/**
 * @author william
 * @since 2025/5/2
 */
public class ConditionalOnAllPropertiesTestConfiguration {
    @ConditionalOnAllProperties({
            @ConditionalOnAllProperties.Property(
                    name = "io.github.rehyouka.test.daydream.ctx.enableBeans",
                    havingValue = "true",
                    matchIfMissing = true
            ),
            @ConditionalOnAllProperties.Property(
                    name = "io.github.rehyouka.test.daydream.ctx.enableBean1",
                    havingValue = "true"
            ),
    })
    @Bean
    public ConditionalOnAllPropertiesTestBean conditionalOnAllPropertiesTestBean1() {
        return new ConditionalOnAllPropertiesTestBean();
    }

    @ConditionalOnAllProperties({
            @ConditionalOnAllProperties.Property(
                    name = "io.github.rehyouka.test.daydream.ctx.enableBeans",
                    havingValue = "true",
                    matchIfMissing = true
            ),
            @ConditionalOnAllProperties.Property(
                    name = "io.github.rehyouka.test.daydream.ctx.enableBean2",
                    havingValue = "true"
            ),
    })
    @Bean
    public ConditionalOnAllPropertiesTestBean conditionalOnAllPropertiesTestBean2() {
        return new ConditionalOnAllPropertiesTestBean();
    }
}
