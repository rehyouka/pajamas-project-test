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

package io.github.rehyouka.test.daydream.captcha;

import com.google.code.kaptcha.util.Config;

import org.apache.commons.lang3.StringUtils;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import io.github.rehyouka.captcha.api.Puzzling;
import io.github.rehyouka.captcha.textProducer.SimpleArithmeticTextProducer;
import io.github.rehyouka.captcha.utils.KaptchaProperties;

/**
 * @author william
 * @since 2025/4/30
 */
class PuzzlingTest {
    static Puzzling puzzling;

    static {
        KaptchaProperties properties = new KaptchaProperties();
        properties.setSimpleArithmeticTextProducerBaseValue("0");
        properties.setSimpleArithmeticTextProducerStep("1");
        properties.setSimpleArithmeticTextProducerTimes("9");
        Config config = properties.toConfig();

        puzzling = new SimpleArithmeticTextProducer();
        ((SimpleArithmeticTextProducer) puzzling).setConfig(config);
    }

    @Test
    public void t0() throws Exception {
        String puzzle = puzzling.puzzle();
        String solve = puzzling.solve(puzzle);
        Assertions.assertTrue(StringUtils.isNotBlank(puzzle));
        Assertions.assertTrue(StringUtils.isNotBlank(solve));
    }
}
