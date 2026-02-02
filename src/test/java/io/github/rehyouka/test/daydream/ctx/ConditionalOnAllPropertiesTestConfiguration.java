package io.github.rehyouka.test.daydream.ctx;

import org.springframework.context.annotation.Bean;

import io.github.rehyouka.ctx.property.ConditionalOnAllProperties;

/**
 * @author william
 * @since 2025/5/2
 */
public class ConditionalOnAllPropertiesTestConfiguration {
    @ConditionalOnAllProperties({
            @ConditionalOnAllProperties.Property(
                    name = "io.github.rehyouka.test.daydream.ctx.enableBeans",
                    havingValue = "true",
                    matchIfMissing = true
            ),
            @ConditionalOnAllProperties.Property(
                    name = "io.github.rehyouka.test.daydream.ctx.enableBean1",
                    havingValue = "true"
            ),
    })
    @Bean
    public ConditionalOnAllPropertiesTestBean conditionalOnAllPropertiesTestBean1() {
        return new ConditionalOnAllPropertiesTestBean();
    }

    @ConditionalOnAllProperties({
            @ConditionalOnAllProperties.Property(
                    name = "io.github.rehyouka.test.daydream.ctx.enableBeans",
                    havingValue = "true",
                    matchIfMissing = true
            ),
            @ConditionalOnAllProperties.Property(
                    name = "io.github.rehyouka.test.daydream.ctx.enableBean2",
                    havingValue = "true"
            ),
    })
    @Bean
    public ConditionalOnAllPropertiesTestBean conditionalOnAllPropertiesTestBean2() {
        return new ConditionalOnAllPropertiesTestBean();
    }
}
