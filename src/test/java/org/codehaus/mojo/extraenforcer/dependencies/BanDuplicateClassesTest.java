/*
 * Copyright 2014 Codehaus.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package org.codehaus.mojo.extraenforcer.dependencies;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.lang.reflect.Field;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.jar.JarEntry;
import java.util.jar.JarOutputStream;

import org.apache.maven.artifact.Artifact;
import org.apache.maven.enforcer.rule.api.EnforcerLogger;
import org.apache.maven.enforcer.rule.api.EnforcerRuleError;
import org.apache.maven.enforcer.rule.api.EnforcerRuleException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;

class BanDuplicateClassesTest {
    @TempDir
    private Path directory;

    @Test
    void doesNotReadClassesWhenOnlyNamesAreCompared() throws Exception {
        BanDuplicateClasses rule = rule(false);

        assertDoesNotThrow(() -> check(rule, corruptJar("a", "A.class"), jar("b", "B.class", "b")));
        assertThrows(
                EnforcerRuleException.class,
                () -> check(rule, corruptJar("c", "A.class"), jar("d", "A.class", "content of A")));
    }

    @Test
    void readsOnlyClassesFoundTwiceWhenIdenticalOnesAreIgnored() throws Exception {
        BanDuplicateClasses rule = rule(true);

        assertDoesNotThrow(() -> check(rule, corruptJar("a", "A.class"), jar("b", "B.class", "b")));
        EnforcerRuleError e = assertThrows(
                EnforcerRuleError.class,
                () -> check(rule, corruptJar("c", "A.class"), jar("d", "A.class", "content of A")));
        assertTrue(e.getMessage().startsWith("Unable to process dependency"), e.getMessage());
    }

    @Test
    void comparesBytecodeOfClassesFoundTwice() throws Exception {
        BanDuplicateClasses rule = rule(true);

        assertDoesNotThrow(() -> check(rule, jar("a", "A.class", "same"), jar("b", "A.class", "same")));
        assertThrows(
                EnforcerRuleException.class,
                () -> check(rule, jar("c", "A.class", "one"), jar("d", "A.class", "other")));
        assertThrows(
                EnforcerRuleException.class,
                () -> check(
                        rule, jar("e", "A.class", "same"), jar("f", "A.class", "same"), jar("g", "A.class", "other")));
    }

    private static void check(BanDuplicateClasses rule, Artifact... artifacts) throws EnforcerRuleException {
        rule.handleArtifacts(new LinkedHashSet<>(Arrays.asList(artifacts)));
    }

    private static BanDuplicateClasses rule(boolean ignoreWhenIdentical) throws Exception {
        BanDuplicateClasses rule = new BanDuplicateClasses(null, null);
        rule.setLog(mock(EnforcerLogger.class));
        Field field = BanDuplicateClasses.class.getDeclaredField("ignoreWhenIdentical");
        field.setAccessible(true);
        field.set(rule, ignoreWhenIdentical);
        return rule;
    }

    private Artifact jar(String name, String className, String content) throws IOException {
        return artifact(name, jarBytes(className, content));
    }

    /**
     * Creates a JAR that lists the class, but whose compressed data is damaged.
     */
    private Artifact corruptJar(String name, String className) throws IOException {
        byte[] bytes = jarBytes(className, "content of A");
        int data = 30 + bytes[26] + bytes[28];
        Arrays.fill(bytes, data, data + 8, (byte) 0xFF);
        return artifact(name, bytes);
    }

    private static byte[] jarBytes(String className, String content) throws IOException {
        ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        try (JarOutputStream jar = new JarOutputStream(bytes)) {
            jar.putNextEntry(new JarEntry(className));
            jar.write(content.getBytes(StandardCharsets.UTF_8));
            jar.closeEntry();
        }
        return bytes.toByteArray();
    }

    private Artifact artifact(String version, byte[] jar) throws IOException {
        Path file = Files.write(directory.resolve(version + ".jar"), jar);
        return ArtifactBuilder.newBuilder()
                .withVersion(version)
                .withType("jar")
                .withFileOrDirectory(file.toFile())
                .build();
    }
}
