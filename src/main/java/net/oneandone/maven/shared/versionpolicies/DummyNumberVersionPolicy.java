package net.oneandone.maven.shared.versionpolicies;

import jakarta.inject.Named;
import jakarta.inject.Singleton;
import org.apache.maven.shared.release.policy.PolicyException;
import org.apache.maven.shared.release.policy.version.VersionPolicy;
import org.apache.maven.shared.release.policy.version.VersionPolicyRequest;
import org.apache.maven.shared.release.policy.version.VersionPolicyResult;
import org.apache.maven.shared.release.versions.VersionParseException;

@Named("ONODummyNumberVersionPolicy")
@Singleton
/** Dummy `VersionPolicy` for integrative tests */
public class DummyNumberVersionPolicy implements VersionPolicy, CurrentVersion {

    @Override
    public VersionPolicyResult getReleaseVersion(VersionPolicyRequest request) {
        System.err.println("%s:%s".formatted(getClass().toString(), request.getVersion()));
        final var versionPolicyResult = new VersionPolicyResult();
        versionPolicyResult.setVersion("9998");
        return versionPolicyResult;
    }

    @Override
    public VersionPolicyResult getDevelopmentVersion(VersionPolicyRequest request) {
        final var versionPolicyResult = new VersionPolicyResult();
        versionPolicyResult.setVersion("9999-SNAPSHOT");
        return versionPolicyResult;
    }

    @Override
    public String getCurrentVersion() {
        return "0";
    }
}
