/*
 * Copyright 2023-2026 the original author or authors.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package rife.bld.extension.kotlin;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.assertj.core.api.Assertions.assertThat;

class CompilerPluginTest {

    private static Stream<Arguments> pluginJarNames() {
        return Stream.of(
                Arguments.of(CompilerPlugin.ALL_OPEN, "allopen-compiler-plugin.jar"),
                Arguments.of(CompilerPlugin.ASSIGNMENT, "assignment-compiler-plugin.jar"),
                Arguments.of(CompilerPlugin.COMPOSE, "compose-compiler-plugin.jar"),
                Arguments.of(CompilerPlugin.KOTLIN_IMPORTS_DUMPER, "kotlin-imports-dumper-compiler-plugin.jar"),
                Arguments.of(CompilerPlugin.KOTLINX_SERIALIZATION, "kotlinx-serialization-compiler-plugin.jar"),
                Arguments.of(CompilerPlugin.KOTLIN_SERIALIZATION, "kotlin-serialization-compiler-plugin.jar"),
                Arguments.of(CompilerPlugin.LOMBOK, "lombok-compiler-plugin.jar"),
                Arguments.of(CompilerPlugin.NOARG, "noarg-compiler-plugin.jar"),
                Arguments.of(CompilerPlugin.POWER_ASSERT, "power-assert-compiler-plugin.jar"),
                Arguments.of(CompilerPlugin.SAM_WITH_RECEIVER, "sam-with-receiver-compiler-plugin.jar")
        );
    }

    @Test
    @DisplayName("Ensure the number of compiler plugins is correct")
    void testEnumSize() {
        // This test provides a quick check that no enums were added or removed without updating the tests.
        assertThat(CompilerPlugin.values())
                .withFailMessage("There should be 10 compiler plugins.")
                .hasSize(10);
    }

    @Test
    @DisplayName("Test individual enum valueOf() and jar property")
    void testIndividualPlugin() {
        var allOpen = CompilerPlugin.valueOf("ALL_OPEN");
        assertThat(allOpen).isEqualTo(CompilerPlugin.ALL_OPEN);
        assertThat(allOpen.getJar()).isEqualTo("allopen-compiler-plugin.jar");
    }

    @ParameterizedTest
    @MethodSource("pluginJarNames")
    @DisplayName("Verify the JAR file name for each compiler plugin")
    void testPluginJarFileName(CompilerPlugin plugin, String expectedJar) {
        assertThat(plugin.getJar()).isEqualTo(expectedJar);
    }
}