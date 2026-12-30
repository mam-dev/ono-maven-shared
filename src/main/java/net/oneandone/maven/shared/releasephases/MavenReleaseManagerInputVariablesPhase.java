/**
 * Copyright 1&1 Internet AG, https://github.com/1and1/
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
package net.oneandone.maven.shared.releasephases;

import org.apache.maven.shared.release.phase.InputVariablesPhase;
import org.apache.maven.shared.release.policy.naming.NamingPolicy;
import org.apache.maven.shared.release.scm.ScmRepositoryConfigurator;
import org.codehaus.plexus.components.interactivity.Prompter;

import javax.inject.Inject;
import javax.inject.Named;
import javax.inject.Singleton;
import java.util.Map;

/**
 * Re-registers the standard {@link InputVariablesPhase} of the maven-release-manager under the name
 * {@code maven-release-manager-input-variables} so that {@link InputVariablesAndAddPreviousVersionPhase}
 * can delegate to it while itself replacing the {@code input-variables} phase.
 */
@Named("maven-release-manager-input-variables")
@Singleton
public class MavenReleaseManagerInputVariablesPhase extends InputVariablesPhase {

    @Inject
    public MavenReleaseManagerInputVariablesPhase(
            Prompter prompter,
            ScmRepositoryConfigurator scmRepositoryConfigurator,
            Map<String, NamingPolicy> namingPolicies) {
        super(prompter, scmRepositoryConfigurator, namingPolicies);
    }
}
