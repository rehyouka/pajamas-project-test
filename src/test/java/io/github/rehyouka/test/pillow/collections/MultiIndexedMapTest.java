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

package io.github.rehyouka.test.pillow.collections;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import io.github.rehyouka.pillow.collections.MultiIndexedMap;

/**
 * @author william
 * @since 2025/4/30
 */
class MultiIndexedMapTest {
    Person p1 = new Person("Harden", "James");
    Person p2 = new Person("Will", "William");
    Person p3 = new Person("Jones", "Kerr");

    @Test
    public void t0() throws Exception {
        MultiIndexedMap<String, Integer, Person> map = new MultiIndexedMap<>(
                Person::getFirstName,
                per -> per.getFirstName().length());
        map.put(p1);
        map.put(p2);
        map.put(p3);

        Assertions.assertFalse(map.isEmpty());
        Assertions.assertEquals(3, map.size());
        Assertions.assertEquals(p2.getLastName(), map.getByFstIdx("Will").getLastName());
        Assertions.assertEquals(p2.getLastName(), map.getBySecIdx(4).getLastName());
        Assertions.assertTrue(map.containsFstIdx(p2.getFirstName()));
        Assertions.assertTrue(map.containsSecIdx(5));

        map.clear();
        Assertions.assertTrue(map.isEmpty());
        Assertions.assertEquals(0, map.size());
    }
}
