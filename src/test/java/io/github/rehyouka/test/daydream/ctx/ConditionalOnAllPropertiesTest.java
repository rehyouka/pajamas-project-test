package io.github.rehyouka.test.daydream.ctx;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.TestPropertySource;

import io.github.rehyouka.test.AbstractApplicationTest;

/**
 * @author william
 * @since 2025/5/2
 */
@TestPropertySource(properties = "io.github.rehyouka.test.daydream.ctx.enableBean1=true")
@Import(ConditionalOnAllPropertiesTestConfiguration.class)
class ConditionalOnAllPropertiesTest extends AbstractApplicationTest {
    @Qualifier("conditionalOnAllPropertiesTestBean1")
    @Autowired(required = false)
    ConditionalOnAllPropertiesTestBean conditionalOnAllPropertiesTestBean1;

    @Qualifier("conditionalOnAllPropertiesTestBean2")
    @Autowired(required = false)
    ConditionalOnAllPropertiesTestBean conditionalOnAllPropertiesTestBean2;

    @Test
    void t0() throws Exception {
        Assertions.assertNotNull(this.conditionalOnAllPropertiesTestBean1);
    }

    @Test
    void t1() throws Exception {
        Assertions.assertNull(this.conditionalOnAllPropertiesTestBean2);
    }
}
