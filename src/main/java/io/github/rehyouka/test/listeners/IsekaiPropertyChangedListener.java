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

package io.github.rehyouka.test.listeners;

import org.jetbrains.annotations.Nullable;

import java.util.Collection;

import io.github.rehyouka.ctx.property.AbstractPropertyChangedListener;
import io.github.rehyouka.pillow.utils.JsonUtil;
import io.github.rehyouka.test.properties.TestFavoriteProperties;
import lombok.AllArgsConstructor;

/**
 * @author william
 * @since 2027/1/1
 */
@AllArgsConstructor
public class IsekaiPropertyChangedListener extends AbstractPropertyChangedListener<Collection<TestFavoriteProperties.Isekai>> {
    private final TestFavoriteProperties properties;
    private Collection<TestFavoriteProperties.Isekai> isekais;

    @Override
    protected void onChanged(@Nullable Collection<TestFavoriteProperties.Isekai> previousProperty,
                             @Nullable Collection<TestFavoriteProperties.Isekai> currentProperty) throws Exception {
        System.out.println("previousProperty is " + previousProperty);
        System.out.println("currentProperty is " + currentProperty);
    }

    @Nullable
    @Override
    protected Collection<TestFavoriteProperties.Isekai> fetchPreviousProperty() {
        return this.isekais;
    }

    @Nullable
    @Override
    protected Collection<TestFavoriteProperties.Isekai> fetchCurrentProperty() {
        return this.properties.getIsekais();
    }

    @Override
    protected void backupProperty(@Nullable Collection<TestFavoriteProperties.Isekai> currentProperty) throws Exception {
        this.isekais = JsonUtil.objectifyList(JsonUtil.stringify(currentProperty), TestFavoriteProperties.Isekai.class);
    }
}
