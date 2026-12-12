package net.oneandone.maven.policytests;

import org.apache.maven.shared.invoker.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.EnabledIfEnvironmentVariable;

import java.io.File;
import java.nio.file.Files;
import java.util.Collections;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class DummyNumberVersionIT {
    
    @Test
    @EnabledIfEnvironmentVariable(named = "M2_HOME", matches = ".+")
    void testReleaseUpdateVersions() throws Exception {

        final var request = new DefaultInvocationRequest();
        final var pomFile = new File("target/test-classes/policytests/dummy_number_version/pom.xml");
        request.setPomFile(pomFile);
        request.setBaseDirectory(pomFile.getParentFile());
        request.setGoals(Collections.singletonList("release:update-versions"));

        final var invoker = new DefaultInvoker();
        invoker.setMavenHome(new File(System.getenv("M2_HOME")));

        final var result = invoker.execute(request);

        assertEquals(0, result.getExitCode());
        final var pomContent = Files.readString(pomFile.toPath());
        assertTrue(pomContent.contains("<version>9998"), pomContent);
    }
}
