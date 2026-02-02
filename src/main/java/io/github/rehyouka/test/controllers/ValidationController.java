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

package io.github.rehyouka.test.controllers;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import io.github.rehyouka.mvc.api.PajamasValidated;
import io.github.rehyouka.test.vos.ValidationVo;

/**
 * @author william
 * @since 2025/3/17
 */
@RequestMapping("/validation")
@RestController
public class ValidationController {
    @PostMapping("/t0")
    public void t0(@PajamasValidated(enableFailFast = false) @RequestBody ValidationVo vo) {
    }
}
