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

package io.github.rehyouka.test.services;


import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.stereotype.Service;

import java.util.Optional;

import io.github.rehyouka.jdbc.api.WithoutDataSource;
import io.github.rehyouka.test.entities.AlbumEntity;
import io.github.rehyouka.test.repos.AlbumsRepo;
import lombok.RequiredArgsConstructor;

/**
 * @author william
 * @since 2025/3/16
 */
@ConditionalOnMissingBean(annotation = WithoutDataSource.class)
@Service
@RequiredArgsConstructor
public class AlbumService {
    private final AlbumsRepo repo;

    public AlbumEntity addOne(AlbumEntity entity) {
        return this.repo.save(entity);
    }

    public Optional<AlbumEntity> getById(Long id) {
        return this.repo.findById(id);
    }
}
