package net.oneandone.maven.shared.versionpolicies;

import org.apache.maven.shared.release.policy.version.VersionPolicyRequest;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DummyNumberVersionPolicyTest {

    public static final VersionPolicyRequest DUMMY_VERSION_POLICY_REQUEST = new VersionPolicyRequest();
    private final DummyNumberVersionPolicy subjectUnderTest = new DummyNumberVersionPolicy();;

    @Test
    void getReleaseVersion() {
        final var actual = subjectUnderTest.getReleaseVersion(DUMMY_VERSION_POLICY_REQUEST).getVersion();
        assertEquals("9998", actual);
    }

    @Test
    void getDevelopmentVersion() {
        final var actual = subjectUnderTest.getDevelopmentVersion(DUMMY_VERSION_POLICY_REQUEST).getVersion();
        assertEquals("9999-SNAPSHOT", actual);
    }

    @Test
    void getCurrentVersion() {
        final var actual = subjectUnderTest.getCurrentVersion();
        assertEquals("0", actual);
    }
}