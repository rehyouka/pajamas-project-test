package io.github.rehyouka.test.services;

import org.springframework.stereotype.Service;

import java.util.concurrent.TimeUnit;

import io.github.rehyouka.kv.api.ClusterSynchronized;
import lombok.extern.slf4j.Slf4j;

/**
 * @author william
 * @since 2025/3/30
 */
@Slf4j
@Service
public class RedissonService {
    @ClusterSynchronized
    public void t1() throws InterruptedException {
        log.info("@ClusterSynchronized.t1() start sleeping.");
        TimeUnit.SECONDS.sleep(30);
        log.info("@ClusterSynchronized.t1() sleep completely.");
    }
}
