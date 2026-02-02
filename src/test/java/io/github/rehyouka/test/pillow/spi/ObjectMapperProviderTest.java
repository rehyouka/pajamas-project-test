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

package io.github.rehyouka.test.pillow.spi;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import io.github.rehyouka.pillow.utils.JsonUtil;
import io.github.rehyouka.pillow.utils.VmUtil;

/**
 * @author william
 * @since 2025/4/30
 */
class ObjectMapperProviderTest {
    @Test
    public void t0() throws Exception {
        String expectedJsonString =
                "{" + VmUtil.SEPARATOR_LINE +
                "  \"name\" : \"william\"," + VmUtil.SEPARATOR_LINE +
                "  \"age\" : 26" + VmUtil.SEPARATOR_LINE +
                "}";
        TestJsonObject jsonObject = new TestJsonObject("william", 26);
        String actualJsonString = JsonUtil.stringify(jsonObject);
        Assertions.assertEquals(expectedJsonString, actualJsonString);
    }
}
