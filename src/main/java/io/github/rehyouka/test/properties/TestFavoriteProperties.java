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

package io.github.rehyouka.test.properties;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.cloud.context.config.annotation.RefreshScope;

import java.util.ArrayList;
import java.util.Collection;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

/**
 * @author william
 * @since 2027/1/1
 */
@RefreshScope
@ConfigurationProperties(prefix = "io.github.rehyouka.test.favorite")
@Data
public class TestFavoriteProperties {
    private Collection<String> mysteriousCode = new ArrayList<>();
    @Valid
    private Collection<Isekai> isekais = new ArrayList<>();
    @Data
    public static class Isekai {
        @NotBlank
        private String name;
        @NotNull
        @Min(1950)
        private Integer year;
    }
}
