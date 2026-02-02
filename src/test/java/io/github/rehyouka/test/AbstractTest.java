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

package io.github.rehyouka.test;

import org.springframework.test.context.TestPropertySource;

import io.github.rehyouka.autoconfigure.bootstrap.PajamasPropertyNames;

/**
 * @author william
 * @since 2025/5/3
 */
@TestPropertySource(properties = {
        PajamasPropertyNames.BOOT_CLASS_NAME + "=io.github.rehyouka.test.PajamasTestApplication",
        PajamasPropertyNames.BASE_PACKAGE_APP + "=io.github.rehyouka.test"
})
public abstract class AbstractTest {
}
