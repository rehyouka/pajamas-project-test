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

import org.apache.commons.collections4.CollectionUtils;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.aop.support.AopUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.annotation.Rollback;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

import io.github.rehyouka.test.AbstractApplicationTest;
import io.github.rehyouka.test.entities.AlbumEntity;
import io.github.rehyouka.test.repos.AlbumsRepo;
import io.github.rehyouka.test.services.AlbumService;
import io.github.rehyouka.test.services.WithoutTxAlbumService;

/**
 * @author william
 * @since 2025/3/16
 */
class TxTest extends AbstractApplicationTest {
    @Autowired
    WithoutTxAlbumService withoutTxAlbumService;
    @Autowired
    AlbumService service;
    @Autowired
    AlbumsRepo repo;

    @Test
    void t0() throws Exception {
        Assertions.assertFalse(AopUtils.isAopProxy(this.withoutTxAlbumService));
    }

    @Test
    public void t1() throws Exception {
        Assertions.assertTrue(AopUtils.isAopProxy(this.service));
    }

    @Rollback
    @Transactional
    @Test
    void t2() {
        AlbumEntity entity = AlbumEntity
                .builder()
                .region("KR")
                .artist("JENNIE")
                .released(2025)
                .title("Ruby")
                .build();
        AlbumEntity aEntity = this.service.addOne(entity);
        Assertions.assertNotNull(aEntity.getId());
    }

    @Test
    void t3() {
        List<AlbumEntity> entities = this.repo.findAll();
        Assertions.assertTrue(CollectionUtils.isNotEmpty(entities) && entities.size() == 1);
    }

    @Disabled
    @Test
    void t4() throws Exception {
        this.service.getById(-1L);
    }
}
