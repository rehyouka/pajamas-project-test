/*
 * Copyright 2026 the original author or authors.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package io.github.rehyouka.test.controllers;

//import org.apache.commons.lang3.StringUtils;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
//import org.springframework.web.client.RestTemplate;

//import io.github.rehyouka.test.clients.EchoClient;

/**
 * @author william
 * @since 2026/5/9
 */
@RequestMapping("/kube/rpc")
@RestController
public class KubeRpcController {
/*    @Value("${server.servlet.context-path}")
    private String contextPath;

    @Autowired
    private RestTemplate restTemplate;

    @GetMapping("/rest-template")
    public String restTemplate() {
        String url = "http://pajamas-project-test-svc" + this.normalizePath(this.contextPath) + "/echo/hello";
        return this.restTemplate.getForObject(url, String.class);
    }

    private String normalizePath(String path) {
        return StringUtils.isNotBlank(path) ? "/" + StringUtils.strip(path, "/") : StringUtils.EMPTY;
    }

    @Autowired
    private EchoClient client;

    @GetMapping("/openfeign")
    public String openfeign() {
        return this.client.hello();
    }*/
}
