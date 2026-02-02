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

import org.springframework.stereotype.Service;

import io.github.rehyouka.autoconfigure.bootstrap.PajamasPropertyNames;
import io.github.rehyouka.strtmpl.annotation.StringBinding;
import io.github.rehyouka.strtmpl.annotation.StringSlot;
import io.github.rehyouka.strtmpl.annotation.StringTemplate;
import io.github.rehyouka.strtmpl.api.StringContext;
import lombok.AllArgsConstructor;
import lombok.Data;

/**
 * @author william
 * @since 2025/3/26
 */
@Service
public class BindingService {
    @StringTemplate(raw =
            "this application named {}, its base-package is {" + PajamasPropertyNames.BASE_PACKAGE_APP + "}, test " +
                    "json print out : {obj,json,pretty}..., this is a {keyword} pop song! Note: {_current_ms}.")
    public String test(StringBinding binding, @StringSlot(key = "obj") TestJsonObj testJsonObj,
                       StringContext... contexts) {
        return binding.getFinalString();
    }

    @Data
    @AllArgsConstructor
    public static class TestJsonObj {
        private String name;
        private int age;
    }
}
