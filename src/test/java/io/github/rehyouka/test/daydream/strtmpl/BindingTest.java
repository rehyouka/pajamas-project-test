package io.github.rehyouka.test.daydream.strtmpl;

import org.apache.commons.lang3.StringUtils;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import io.github.rehyouka.pillow.utils.VmUtil;
import io.github.rehyouka.strtmpl.annotation.StringBinding;
import io.github.rehyouka.strtmpl.contexts.MapContext;
import io.github.rehyouka.test.AbstractApplicationTest;
import io.github.rehyouka.test.services.BindingService;

/**
 * @author william
 * @since 2025/3/26
 */
class BindingTest extends AbstractApplicationTest {
    @Autowired
    BindingService service;

    @Test
    void t0() throws Exception {
        String expectedFinalStringPrefix = "this application named pajamas-project-test, its base-package is " +
                "io.github.rehyouka.test, test json print out : {" + VmUtil.SEPARATOR_LINE +
                "  \"name\" : \"william\"," + VmUtil.SEPARATOR_LINE +
                "  \"age\" : 26" + VmUtil.SEPARATOR_LINE +
                "}..., this is a stupid pop song! Note: ";

        MapContext context1 = new MapContext();
        context1.put("0", "pajamas-project-test");

        MapContext context2 = new MapContext();
        context2.put("keyword", "smart");

        BindingService.TestJsonObj testJsonObj = new BindingService.TestJsonObj("william", 26);

        StringBinding binding = new StringBinding();
        binding.addContext(context1);
        binding.addContext(new MapContext("keyword", "stupid"));

        String actualFinalString = this.service.test(binding, testJsonObj, context2);
        Assertions.assertTrue(StringUtils.startsWith(actualFinalString, expectedFinalStringPrefix));
    }
}
