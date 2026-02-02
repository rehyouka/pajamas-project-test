package io.github.rehyouka.test.daydream.strtmpl;

import org.apache.commons.lang3.StringUtils;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import io.github.rehyouka.autoconfigure.bootstrap.PajamasPropertyNames;
import io.github.rehyouka.pillow.utils.VmUtil;
import io.github.rehyouka.strtmpl.api.StringTemplate;
import io.github.rehyouka.strtmpl.api.StringTemplateFactory;
import io.github.rehyouka.strtmpl.contexts.MapContext;
import io.github.rehyouka.test.AbstractApplicationTest;
import io.github.rehyouka.test.services.BindingService;

/**
 * @author william
 * @since 2025/3/30
 */
class StringTemplateFactoryTest extends AbstractApplicationTest {
    @Autowired
    StringTemplateFactory factory;

    @Test
    void t0() throws Exception {
        String raw = "this application named {}, its base-package is {" + PajamasPropertyNames.BASE_PACKAGE_APP +
                "}, test json print out : {obj,json,pretty}..., this is a {keyword} pop song! Note: {_current_ms}.";

        String expectedFinalStringPrefix = "this application named pajamas-project-test, its base-package is " +
                "io.github.rehyouka.test, test json print out : {" + VmUtil.SEPARATOR_LINE +
                "  \"name\" : \"william\"," + VmUtil.SEPARATOR_LINE +
                "  \"age\" : 26" + VmUtil.SEPARATOR_LINE +
                "}..., this is a stupid pop song! Note: ";

        MapContext context1 = new MapContext("keyword", "stupid");

        MapContext context2 = new MapContext();
        context2.put("0", "pajamas-project-test");
        context2.put("keyword", "smart");
        context2.put("obj", new BindingService.TestJsonObj("william", 26));

        StringTemplate stringTemplate = this.factory.create(raw);
        String actualFinalString = stringTemplate.interpret(context1, context2);

        Assertions.assertTrue(StringUtils.startsWith(actualFinalString, expectedFinalStringPrefix));
    }
}
