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
import java.util.List;

import io.github.rehyouka.auth.entities.UserEntity;
import io.github.rehyouka.auth.repos.UsersRepo;
import io.github.rehyouka.test.AbstractApplicationTest;


/**
 * @author william
 * @since 2025/5/2
 */
class JpaTest extends AbstractApplicationTest {
    @Autowired
    UsersRepo repo;

    @Rollback
    @Transactional
    @Test
    void t0() throws Exception {
        UserEntity entity = UserEntity
                .builder()
                .username("william")
                .password("{noop}william")
                .email("william@pajamas.com")
                .build();
        this.repo.save(entity);
        Long id = entity.getId();

        Assertions.assertNotNull(id);
        Assertions.assertNotNull(entity.getCreateDate());
        Assertions.assertNotNull(entity.getUpdateDate());
        Assertions.assertEquals(0L, entity.getDel());
        Assertions.assertEquals(0, entity.getVer());
        Assertions.assertEquals(0L, entity.getCreateUserId());
        Assertions.assertEquals(0L, entity.getUpdateUserId());
    }

    @Test
    void t1() throws Exception {
        List<UserEntity> entities = this.repo.findAllActiveRecordsByIds(Collections.singletonList(-1L));
        Assertions.assertTrue(CollectionUtils.isNotEmpty(entities) && entities.size() == 1);
    }
}
