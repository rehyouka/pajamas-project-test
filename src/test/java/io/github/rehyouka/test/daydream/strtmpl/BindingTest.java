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

package io.github.rehyouka.test.daydream.strtmpl;

import org.apache.commons.lang3.StringUtils;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import io.github.rehyouka.pillow.utils.VmUtil;
import io.github.rehyouka.strtmpl.annotation.StringBinding;
import io.github.rehyouka.strtmpl.contexts.MapContext;
import io.github.rehyouka.test.AbstractApplicationTest;
import io.github.rehyouka.test.services.BindingService;

/**
 * @author william
 * @since 2025/3/26
 */
class BindingTest extends AbstractApplicationTest {
    @Autowired
    BindingService service;

    @Test
    void t0() throws Exception {
        String expectedFinalStringPrefix = "this application named pajamas-project-test, its base-package is " +
                "io.github.rehyouka.test, test json print out : {" + VmUtil.SEPARATOR_LINE +
                "  \"name\" : \"william\"," + VmUtil.SEPARATOR_LINE +
                "  \"age\" : 26" + VmUtil.SEPARATOR_LINE +
                "}..., this is a stupid pop song! Note: ";

        MapContext context1 = new MapContext();
        context1.put("0", "pajamas-project-test");

        MapContext context2 = new MapContext();
        context2.put("keyword", "smart");

        BindingService.TestJsonObj testJsonObj = new BindingService.TestJsonObj("william", 26);

        StringBinding binding = new StringBinding();
        binding.addContext(context1);
        binding.addContext(new MapContext("keyword", "stupid"));

        String actualFinalString = this.service.test(binding, testJsonObj, context2);
        Assertions.assertTrue(StringUtils.startsWith(actualFinalString, expectedFinalStringPrefix));
    }
}
