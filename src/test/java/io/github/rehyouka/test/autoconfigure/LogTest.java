package io.github.rehyouka.test.autoconfigure;

import org.junit.jupiter.api.Test;

import io.github.rehyouka.test.AbstractApplicationTest;
import lombok.extern.slf4j.Slf4j;

/**
 * @author william
 * @since 2025/4/16
 */
@Slf4j
class LogTest extends AbstractApplicationTest {
    @Test
    void t0() throws Exception {
        log.info("test...");
    }
}
