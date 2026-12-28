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

package io.github.rehyouka.test.daydream.ctx;

//import org.junit.jupiter.api.Assertions;
//import org.junit.jupiter.api.Test;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.cache.Cache;
//import org.springframework.cache.CacheManager;
import org.springframework.cache.annotation.EnableCaching;
//import org.springframework.cache.caffeine.CaffeineCacheManager;

import io.github.rehyouka.test.AbstractApplicationTest;
//import io.github.rehyouka.test.services.NonSelfProxyAwareService;
//import io.github.rehyouka.test.services.SelfProxyAwareService;

/**
 * @author william
 * @since 2025/5/2
 */
@EnableCaching
class SelfProxyAwareTest extends AbstractApplicationTest {
/*    static String KEY = "SelfProxyAwareTest-KEY";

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
    }*/
}
