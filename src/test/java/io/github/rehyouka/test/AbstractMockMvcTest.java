package io.github.rehyouka.test;

import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;

/**
 * @author william
 * @since 2025/5/3
 *
 * startup a complete contextual environment, including modules other than the web (e.g. AOP, etc.)
 */
@SpringBootTest(classes = PajamasTestApplication.class, webEnvironment = SpringBootTest.WebEnvironment.MOCK)
@AutoConfigureMockMvc
public abstract class AbstractMockMvcTest extends AbstractTest {
}
