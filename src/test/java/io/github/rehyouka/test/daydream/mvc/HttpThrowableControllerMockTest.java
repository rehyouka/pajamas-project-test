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

package io.github.rehyouka.test.daydream.mvc;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;

import io.github.rehyouka.autoconfigure.configurations.PajamasMvcAutoConfiguration;
import io.github.rehyouka.test.controllers.HttpThrowableController;

/**
 * @author william
 * @since 2025/4/30
 */
@WebMvcTest(HttpThrowableController.class)
@Import(PajamasMvcAutoConfiguration.class)
class HttpThrowableControllerMockTest {
    @Autowired
    MockMvc mockMvc;
    @Test
    void t0() throws Exception {
        this.mockMvc
                .perform(MockMvcRequestBuilders.get("/http-throwable/t0"))
                .andExpect(MockMvcResultMatchers.status().is(500))
                .andExpect(MockMvcResultMatchers.content().string("t0() throws http-throwable"))
        ;
    }
}
