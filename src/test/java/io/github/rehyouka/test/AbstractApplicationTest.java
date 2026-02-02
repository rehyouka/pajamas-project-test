package io.github.rehyouka.test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.ApplicationContext;
import org.springframework.core.env.Environment;

/**
 * @author william
 * @since 2025/3/16
 */
@SpringBootTest(classes = PajamasTestApplication.class)
public abstract class AbstractApplicationTest extends AbstractTest {
    @Autowired
    protected Environment environment;
    @Autowired
    protected ApplicationContext applicationContext;
}
