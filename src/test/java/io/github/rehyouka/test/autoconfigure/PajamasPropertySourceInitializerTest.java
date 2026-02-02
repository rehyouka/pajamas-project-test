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

package io.github.rehyouka.test.autoconfigure;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import org.springframework.core.env.ConfigurableEnvironment;
import org.springframework.core.env.PropertySource;

import io.github.rehyouka.autoconfigure.bootstrap.PajamasPropertyNames;
import io.github.rehyouka.test.AbstractApplicationTest;
import io.micrometer.common.util.StringUtils;

/**
 * @author william
 * @since 2025/5/2
 */
class PajamasPropertySourceInitializerTest extends AbstractApplicationTest {
    String PROPERTY_SOURCE_NAME = "PROPERTY_SOURCE_PAJAMAS_STARTER";

    @Test
    void t0() throws Exception {
        Assertions.assertInstanceOf(ConfigurableEnvironment.class, this.environment);
        ConfigurableEnvironment configurableEnvironment = (ConfigurableEnvironment) this.environment;
        Assertions.assertTrue(configurableEnvironment.getPropertySources().contains(PROPERTY_SOURCE_NAME));
        PropertySource<?> propertySource = configurableEnvironment.getPropertySources().get(PROPERTY_SOURCE_NAME);

        String bootClassName = (String) propertySource.getProperty(PajamasPropertyNames.BOOT_CLASS_NAME);
        String basePackageApp = (String) propertySource.getProperty(PajamasPropertyNames.BASE_PACKAGE_APP);
        Assertions.assertTrue(StringUtils.isNotBlank(bootClassName));
        Assertions.assertTrue(StringUtils.isNotBlank(basePackageApp));
    }
}
