/*
 * SonarQube PMD7 Plugin - Apex module
 */
package org.sonar.plugins.pmd.profile;

import org.sonar.api.SonarRuntime;
import org.sonar.api.config.Configuration;
import org.sonar.api.server.profile.BuiltInQualityProfilesDefinition;
import org.sonar.plugins.pmd.PmdConstants;
import org.sonar.plugins.pmd.languages.ApexLanguageDeclaration;

public class PmdApexSonarWayProfile implements BuiltInQualityProfilesDefinition {

    private final SonarRuntime runtime;
    private final Configuration configuration;

    public PmdApexSonarWayProfile(SonarRuntime runtime, Configuration configuration) {
        this.runtime = runtime;
        this.configuration = configuration;
    }

    @Override
    public void define(Context context) {
        NewBuiltInQualityProfile profile = context.createBuiltInQualityProfile("PMD way", PmdConstants.LANGUAGE_APEX_KEY);
        profile.setDefault(ApexLanguageDeclaration.isRequired(runtime, configuration));

        profile.activateRule(PmdConstants.MAIN_APEX_REPOSITORY_KEY, "AvoidDebugStatements");
        profile.activateRule(PmdConstants.MAIN_APEX_REPOSITORY_KEY, "OperationWithLimitsInLoop");
        profile.activateRule(PmdConstants.MAIN_APEX_REPOSITORY_KEY, "AvoidGlobalModifier");
        profile.activateRule(PmdConstants.MAIN_APEX_REPOSITORY_KEY, "AvoidLogicInTrigger");
        profile.activateRule(PmdConstants.MAIN_APEX_REPOSITORY_KEY, "AvoidNonExistentAnnotations");
        profile.activateRule(PmdConstants.MAIN_APEX_REPOSITORY_KEY, "ClassNamingConventions");
        profile.activateRule(PmdConstants.MAIN_APEX_REPOSITORY_KEY, "MethodNamingConventions");
        profile.activateRule(PmdConstants.MAIN_APEX_REPOSITORY_KEY, "PropertyNamingConventions");
        profile.activateRule(PmdConstants.MAIN_APEX_REPOSITORY_KEY, "LocalVariableNamingConventions");

        profile.done();
    }
}
