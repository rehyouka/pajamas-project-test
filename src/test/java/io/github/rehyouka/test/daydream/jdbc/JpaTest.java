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
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.annotation.Rollback;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collections;
import java.util.Date;
import java.util.List;

import io.github.rehyouka.test.AbstractApplicationTest;
import io.github.rehyouka.test.entities.AlbumEntity;
import io.github.rehyouka.test.repos.AlbumsRepo;


/**
 * @author william
 * @since 2025/5/2
 */
public class JpaTest extends AbstractApplicationTest {
    @Autowired
    AlbumsRepo repo;

    @Rollback
    @Transactional
    @Test
    public void t0() throws Exception {
        AlbumEntity entity = AlbumEntity
                .builder()
                .region("US")
                .artist("Dijon")
                .released(2025)
                .title("Baby")
                .build();

        AlbumEntity saved = this.repo.save(entity);

        Assertions.assertNotNull(saved.getId());
        Assertions.assertNotNull(saved.getCreateDate());
        Assertions.assertNotNull(saved.getUpdateDate());
        Assertions.assertEquals(0L, saved.getDel());
        Assertions.assertEquals(0, saved.getVer());
        Assertions.assertEquals(0L, saved.getCreateUserId());
        Assertions.assertEquals(0L, saved.getUpdateUserId());
    }

    @Test
    void t1() throws Exception {
        List<AlbumEntity> entities = this.repo.findAllActiveRecordsByIds(Collections.singletonList(-1L));
        Assertions.assertTrue(CollectionUtils.isNotEmpty(entities) && entities.size() == 1);
    }

    @Rollback
    @Transactional
    @Test
    void t2() throws Exception {
        AlbumEntity entity = this.repo.save(AlbumEntity
                .builder()
                .region("JP")
                .artist("Aimer")
                .released(2017)
                .title("BEST SELECTION \"blanc\"")
                .build());
        System.out.println("saved=" + entity + "; delDate=" + this.extractDelDate(entity));
        Long id = entity.getId();

        entity = this.repo.findActiveEntityById(id).orElse(null);
        System.out.println("found=" + entity + "; delDate=" + this.extractDelDate(entity));

        int affectRows = this.repo.deleteByIdSoftly(id);
        System.out.println("affectRows=" + affectRows + "; delDate=" + this.extractDelDate(entity));

        entity = this.repo.findById(id).orElse(null);
        System.err.println("found=" + entity + "; delDate=" + this.extractDelDate(entity));
    }

    Date extractDelDate(AlbumEntity entity) {
        return entity != null ? entity.getDelDate() : null;
    }
}
