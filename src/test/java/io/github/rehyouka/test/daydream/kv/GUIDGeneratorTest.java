package io.github.rehyouka.test.daydream.kv;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.ActiveProfiles;

import java.util.List;

import io.github.rehyouka.jdbc.api.WithoutDataSource;
import io.github.rehyouka.kv.api.GUIDGenerator;
import io.github.rehyouka.test.AbstractApplicationTest;

/**
 * @author william
 * @since 2025/3/30
 */
@WithoutDataSource
class GUIDGeneratorTest extends AbstractApplicationTest {
    @Autowired
    GUIDGenerator generator;
    @Test
    void t0() throws Exception {
        List<String> ids = this.generator.acquireMany("TEST", 3);
        Assertions.assertEquals(3, ids.size());
        System.err.println(ids);
    }
}
