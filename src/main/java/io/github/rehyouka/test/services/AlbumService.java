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
import org.springframework.orm.ObjectOptimisticLockingFailureException;
import org.springframework.retry.annotation.Backoff;
import org.springframework.retry.annotation.Retryable;
import org.springframework.stereotype.Service;

import java.util.Optional;

import io.github.rehyouka.jdbc.api.WithoutDataSource;
import io.github.rehyouka.test.entities.AlbumEntity;
import io.github.rehyouka.test.repos.AlbumsRepo;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * @author william
 * @since 2025/3/16
 */
@ConditionalOnMissingBean(annotation = WithoutDataSource.class)
@Service
@Slf4j
@RequiredArgsConstructor
public class AlbumService {
    private final AlbumsRepo repo;

    public AlbumEntity addOne(AlbumEntity entity) {
        return this.repo.save(entity);
    }

    public Optional<AlbumEntity> getById(Long id) {
        return this.repo.findById(id);
    }

    @Retryable(
            retryFor = ObjectOptimisticLockingFailureException.class,
            maxAttempts = 3,
            backoff = @Backoff(delay = 400L)
    )
    public void delayedAutoIncrementCount(Long id, Long delayInMs) throws InterruptedException {
        AlbumEntity entity = this.repo.findById(id).orElse(null);
        log.info("entity found is " + this.entity2String(entity));
        if (entity != null) {
            entity.setCount(entity.getCount()+1);
            if (delayInMs != null) {
                Thread.sleep(delayInMs);
            }
            entity = this.repo.save(entity);
            log.info("entity saved is " + this.entity2String(entity));
        }
    }

    public void getOne(Long id) {
        AlbumEntity entity = this.repo.findById(id).orElse(null);
        log.info("entity is " + this.entity2String(entity));
    }

    String entity2String(AlbumEntity albumEntity) {
        return albumEntity != null
                ? albumEntity + "; ver=" + albumEntity.getVer() + "; updateDate=" + albumEntity.getUpdateDate()
                : null;
    }
}
