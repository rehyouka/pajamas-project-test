/*
 * Copyright 2027 the original author or authors.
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

package io.github.rehyouka.test.configurations;

import org.springframework.boot.SpringBootConfiguration;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;

import io.github.rehyouka.ctx.api.PropertyChangedListener;
import io.github.rehyouka.test.listeners.FavoritePropertyChangedListener;
import io.github.rehyouka.test.listeners.IsekaiPropertyChangedListener;
import io.github.rehyouka.test.properties.TestFavoriteProperties;
import lombok.RequiredArgsConstructor;

/**
 * @author william
 * @since 2027/1/1
 */
@EnableConfigurationProperties(TestFavoriteProperties.class)
@SpringBootConfiguration
@RequiredArgsConstructor
public class TestFavoriteConfiguration {
    private final TestFavoriteProperties properties;

    @Bean("favoritePropertyChangedListener")
    public PropertyChangedListener favoritePropertyChangedListener() {
        return new FavoritePropertyChangedListener(this.properties, this.properties);
    }

    @Bean("isekaiPropertyChangedListener")
    public PropertyChangedListener isekaiPropertyChangedListener() {
        return new IsekaiPropertyChangedListener(this.properties, this.properties.getIsekais());
    }
}
