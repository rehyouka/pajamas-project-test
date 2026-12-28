package io.github.rehyouka.test.daydream.jdbc;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.Optional;

import io.github.rehyouka.test.AbstractApplicationTest;
import io.github.rehyouka.test.entities.AlbumEntity;
import io.github.rehyouka.test.services.AlbumService;

/**
 * @author william
 * @since 2026/12/28
 */
class OptimisticLockTest extends AbstractApplicationTest {
    @Autowired
    AlbumService service;

    @DisplayName("ObjectOptimisticLockingFailureException")
    @Test
    void t0() throws Exception {
        this.runWithThread(-1L, 1000L);
        this.runWithThread(-1L, null);
        Thread.sleep(3000L);
        this.service.getOne(-1L);
    }

    void runWithThread(Long id, Long delayInMs) {
        new Thread(new Runnable() {
            @Override
            public void run() {
                try {
                    service.delayedAutoIncrementCount(id, delayInMs);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        }).start();
    }
}
