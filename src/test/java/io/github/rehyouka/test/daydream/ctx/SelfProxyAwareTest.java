package io.github.rehyouka.test.daydream.ctx;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.Cache;
import org.springframework.cache.CacheManager;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.cache.caffeine.CaffeineCacheManager;

import io.github.rehyouka.test.AbstractApplicationTest;
import io.github.rehyouka.test.services.NonSelfProxyAwareService;
import io.github.rehyouka.test.services.SelfProxyAwareService;

/**
 * @author william
 * @since 2025/5/2
 */
@EnableCaching
class SelfProxyAwareTest extends AbstractApplicationTest {
    static String KEY = "SelfProxyAwareTest-KEY";

    @Autowired
    SelfProxyAwareService service;
    @Autowired
    NonSelfProxyAwareService nonService;
    @Autowired(required = false)
    CacheManager cacheManager;

    @Test
    void t0() throws Exception {
        Assertions.assertInstanceOf(CaffeineCacheManager.class, this.cacheManager);
    }

    @Test
    void t1() throws Exception {
        String expectedCallResult = "nextedCall("+KEY+")";
        String actualCallResult = this.service.call(KEY);
        Assertions.assertEquals(expectedCallResult, actualCallResult);

        Cache cache = this.cacheManager.getCache(SelfProxyAwareService.CACHE_NAME);
        Cache.ValueWrapper valueWrapper = cache.get(KEY);
        Assertions.assertEquals(expectedCallResult, valueWrapper.get());

        cache.clear();
    }

    @Test
    void t2() throws Exception {
        String expectedCallResult = "nextedCall("+KEY+")";
        String actualCallResult = this.nonService.call(KEY);
        Assertions.assertEquals(expectedCallResult, actualCallResult);

        Cache cache = this.cacheManager.getCache(NonSelfProxyAwareService.CACHE_NAME);
        Cache.ValueWrapper valueWrapper = cache.get(KEY);
        Assertions.assertNull(valueWrapper);
    }
}
