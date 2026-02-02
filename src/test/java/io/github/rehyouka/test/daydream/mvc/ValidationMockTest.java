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
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;

import java.util.List;

import io.github.rehyouka.pillow.utils.JsonUtil;
import io.github.rehyouka.test.AbstractMockMvcTest;
import io.github.rehyouka.test.vos.ValidationVo;

/**
 * @author william
 * @since 2025/5/3
 */
class ValidationMockTest extends AbstractMockMvcTest {
    @Autowired
    MockMvc mockMvc;

    @Test
    void t0() throws Exception {
        ValidationVo vo = ValidationVo
                .builder()
                .name("   ")
                .scores(List.of(3, 2, 1))
                .build();
        String jsonString = JsonUtil.stringify(vo);

        this.mockMvc
                .perform(MockMvcRequestBuilders
                        .post("/validation/t0")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(jsonString)
                )
                .andExpect(MockMvcResultMatchers.status().is(400))
                .andExpect(MockMvcResultMatchers.content().string("name cannot be blank"))
        ;
    }
}
