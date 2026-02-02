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
