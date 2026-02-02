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

import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import io.github.rehyouka.ctx.api.SelfProxyAware;
import lombok.Setter;
import lombok.extern.slf4j.Slf4j;

/**
 * @author william
 * @since 2025/3/19
 */
@Slf4j
@Service
@Setter
public class SelfProxyAwareService implements SelfProxyAware<SelfProxyAwareService> {
    private SelfProxyAwareService proxy;

    public static final String CACHE_NAME = "a-cache";
    @Cacheable(value = CACHE_NAME, key = "#key")
    public String nextedCall(String key) {
        log.info("TestSelfProxyAwareService.nextedCall({}) was invoked!", key);
        return "nextedCall(" + key + ")";
    }

    public String call(String key) {
        log.info("TestSelfProxyAwareService.call({}) was invoked!", key);
        return this.proxy.nextedCall(key);
    }
}
