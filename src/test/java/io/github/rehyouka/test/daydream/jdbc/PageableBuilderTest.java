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

package io.github.rehyouka.test.daydream.jdbc;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

import java.util.Optional;

import io.github.rehyouka.jdbc.api.PageableBuilder;
import io.github.rehyouka.test.AbstractApplicationTest;
import io.github.rehyouka.test.entities.AlbumEntity;
import io.github.rehyouka.test.repos.AlbumsRepo;

/**
 * @author william
 * @since 2025/5/3
 */
class PageableBuilderTest extends AbstractApplicationTest {
    @Autowired
    AlbumsRepo repo;

    @Test
    void t0() throws Exception {
        Pageable pageable = PageableBuilder
                .builder()
                .paging(0, 10)
                .sorting(Sort.Direction.DESC, "createDate")
                .build();
        Page<AlbumEntity> page = this.repo.findAll(pageable);
        Assertions.assertNotNull(page);
        Assertions.assertEquals(1, page.getContent().size());
        Optional<AlbumEntity> optionalEntity = page.get().findFirst();
        Assertions.assertTrue(optionalEntity.isPresent());
        Assertions.assertEquals(-1L, optionalEntity.get().getId());
    }
}
