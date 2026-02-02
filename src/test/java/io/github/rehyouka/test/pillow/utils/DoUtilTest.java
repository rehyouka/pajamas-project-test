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

package io.github.rehyouka.test.pillow.utils;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import io.github.rehyouka.pillow.utils.DoUtil;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author william
 * @since 2025/5/4
 */
class DoUtilTest {
    @Test
    void t0() throws Exception {
        Person person = Person.builder().name("william").age(26).build();
        Team team = Team.builder().name("dev").size(30).build();

        DoUtil.cover(person, team);
        Assertions.assertNotNull(person);
        Assertions.assertNotNull(team);
        Assertions.assertEquals("william", person.getName());
        Assertions.assertEquals(26, person.getAge());
        Assertions.assertEquals("william", team.getName());
        Assertions.assertEquals(30, team.getSize());
    }

    @Test
    void t1() throws Exception {
        Person person = Person.builder().name("william").age(26).build();
        Team team = DoUtil.reshape(person, Team.class);
        Assertions.assertNotNull(person);
        Assertions.assertNotNull(team);
        Assertions.assertEquals("william", person.getName());
        Assertions.assertEquals(26, person.getAge());
        Assertions.assertEquals("william", team.getName());
        Assertions.assertNull(team.getSize());
    }

    @Builder
    @AllArgsConstructor
    @NoArgsConstructor
    @Data
    static class Person {
        String name;
        Integer age;
    }

    @Builder
    @AllArgsConstructor
    @NoArgsConstructor
    @Data
    static class Team {
        String name;
        Integer size;
    }
}
