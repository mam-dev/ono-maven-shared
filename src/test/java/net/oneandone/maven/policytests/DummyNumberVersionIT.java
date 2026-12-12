package net.oneandone.maven.policytests;

import org.apache.maven.shared.invoker.*;
import org.junit.jupiter.api.Test;
import java.io.File;
import java.util.Collections;
import static org.junit.jupiter.api.Assertions.assertEquals;

class DummyNumberVersionIT {
    @Test
    void testReleaseUpdateVersions() throws Exception {
        InvocationRequest request = new DefaultInvocationRequest();
        request.setPomFile(new File("target/test-classes/policytests/dummy_number_version.pom"));
        request.setGoals(Collections.singletonList("release:update-versions"));

        Invoker invoker = new DefaultInvoker();
        invoker.setMavenHome(new File(System.getenv("M2_HOME")));

        InvocationResult result = invoker.execute(request);

        assertEquals(0, result.getExitCode());
    }
}
