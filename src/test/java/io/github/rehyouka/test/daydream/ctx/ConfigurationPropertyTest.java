package io.github.rehyouka.test.daydream.ctx;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.boot.context.properties.source.ConfigurationProperty;
import org.springframework.boot.context.properties.source.ConfigurationPropertyName;
import org.springframework.boot.context.properties.source.ConfigurationPropertySource;
import org.springframework.boot.context.properties.source.ConfigurationPropertySources;
import org.springframework.boot.context.properties.source.IterableConfigurationPropertySource;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Objects;
import java.util.stream.Stream;

import io.github.rehyouka.autoconfigure.bootstrap.PajamasPropertyNames;
import io.github.rehyouka.jdbc.api.WithoutDataSource;
import io.github.rehyouka.test.AbstractApplicationTest;
import lombok.Data;

/**
 * @author william
 * @since 2026/12/31
 */
@EnableConfigurationProperties(ConfigurationPropertyTest.TestProperties.class)
@WithoutDataSource
class ConfigurationPropertyTest extends AbstractApplicationTest {
    @Value("${" + PajamasPropertyNames.BOOT_CLASS_NAME + "}")
    String bootClassName;
    @Autowired
    TestProperties properties;

    @DisplayName("output properties")
    @Test
    void t0() throws Exception {
        System.out.println(this.properties);
    }

    @DisplayName("output propertyName")
    @Test
    void t1() throws Exception {
        ConfigurationPropertyName propertyName1 = ConfigurationPropertyName.of("io.github.rehyouka.test");
        ConfigurationPropertyName propertyName2 = ConfigurationPropertyName.of("io.github.rehyouka.test.a-list");
        ConfigurationPropertyName propertyName3 = ConfigurationPropertyName.of("io.github.rehyouka.test.partner");
        ConfigurationPropertyName propertyName4 = ConfigurationPropertyName.of("io.github.rehyouka.boot-class-name");
        System.out.println("propertyName1: " + propertyName1);
        System.out.println("propertyName2: " + propertyName2);
        System.out.println("propertyName3: " + propertyName3);
        System.out.println("propertyName4: " + propertyName4);
        // propertyName1: io.github.rehyouka.test
        // propertyName2: io.github.rehyouka.test.a-list
        // propertyName3: io.github.rehyouka.test.partner

        for (ConfigurationPropertySource source : ConfigurationPropertySources.get(this.environment)) {
            this.printProperty(source, propertyName1);
            this.printProperty(source, propertyName2);
            this.printProperty(source, propertyName3);
            this.printProperty(source, propertyName4);
        }
    }

    void printProperty(ConfigurationPropertySource source, ConfigurationPropertyName name) {
        if (source instanceof IterableConfigurationPropertySource iterableSource) {
            try (Stream<ConfigurationPropertyName> names = iterableSource.stream()) {
                names
                        .filter(n -> name.equals(n) || name.isAncestorOf(n))
                        .map(source::getConfigurationProperty)
                        .filter(Objects::nonNull)
                        .forEach(p -> System.out.println(name + " --> " + p));
            }
        } else {
            ConfigurationProperty property = source.getConfigurationProperty(name);
            if (property != null) {
                System.out.println(name + " --> " + property);
            }
        }
    }

    @ConfigurationProperties(prefix = "io.github.rehyouka.test")
    @Data
    static class TestProperties {
        private String partner = "Deepseek";
        private Collection<ARecord> aList = new ArrayList<>();
        record ARecord (String cityName, Integer year, String remark) {}
    }
}
