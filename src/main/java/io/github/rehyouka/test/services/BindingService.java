package io.github.rehyouka.test.services;

import org.springframework.stereotype.Service;

import io.github.rehyouka.autoconfigure.bootstrap.PajamasPropertyNames;
import io.github.rehyouka.strtmpl.annotation.StringBinding;
import io.github.rehyouka.strtmpl.annotation.StringSlot;
import io.github.rehyouka.strtmpl.annotation.StringTemplate;
import io.github.rehyouka.strtmpl.api.StringContext;
import lombok.AllArgsConstructor;
import lombok.Data;

/**
 * @author william
 * @since 2025/3/26
 */
@Service
public class BindingService {
    @StringTemplate(raw =
            "this application named {}, its base-package is {" + PajamasPropertyNames.BASE_PACKAGE_APP + "}, test " +
                    "json print out : {obj,json,pretty}..., this is a {keyword} pop song! Note: {_current_ms}.")
    public String test(StringBinding binding, @StringSlot(key = "obj") TestJsonObj testJsonObj,
                       StringContext... contexts) {
        return binding.getFinalString();
    }

    @Data
    @AllArgsConstructor
    public static class TestJsonObj {
        private String name;
        private int age;
    }
}
