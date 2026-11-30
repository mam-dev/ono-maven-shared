package net.oneandone.maven.shared.versionpolicies;

import jakarta.inject.Inject;
import org.apache.maven.api.di.Provides;
import org.apache.maven.api.plugin.testing.InjectMojo;
import org.apache.maven.api.plugin.testing.MojoParameter;
import org.apache.maven.api.plugin.testing.MojoTest;
import org.apache.maven.plugin.Mojo;
import org.apache.maven.plugins.release.UpdateVersionsMojo;
import org.apache.maven.project.MavenProject;
import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.*;

@MojoTest
class DummyNumberVersionPolicyTestIT {

    @Inject
    MavenProject project;

    @Provides
    private MavenProject project() {
        // Return a MavenProject instance for testing
        return mock(MavenProject.class);
    }

    @Test
    @InjectMojo(goal = "update-versions", pom="target/test-classes/policytests/dummy_number_version.pom")
    //@MojoParameter(name = "projectVersionPolicyId", value = "ONODummyNumberVersionPolicy")
    void testMojoGoal(UpdateVersionsMojo mojo) throws Exception {

        // adjust mock behavior as needed
        when(project.getVersion()).thenReturn("1.0.0");

        // execute the Mojo
        mojo.execute();
        // Verify behavior or state as needed
        verify(project).getVersion();
        verifyNoMoreInteractions(project);
    }
}
