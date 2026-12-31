/*
 * SonarQube PMD7 Plugin - Apex module
 * Copyright (C) 2012-2021 SonarSource SA and others
 * mailto:jborgers AT jpinpoint DOT com; peter.paul.bakker AT stokpop DOT nl
 *
 * This program is free software; you can redistribute it and/or
 * modify it under the terms of the GNU Lesser General Public
 * License as published by the Free Software Foundation; either
 * version 3 of the License, or (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the GNU
 * Lesser General Public License for more details.
 *
 * You should have received a copy of the GNU Lesser General Public License
 * along with this program; if not, write to the Free Software Foundation,
 * Inc., 51 Franklin Street, Fifth Floor, Boston, MA  02110-1301, USA.
 */
package org.sonar.plugins.pmd;

import org.sonar.api.Plugin;
import org.sonar.plugins.pmd.languages.ApexLanguage;
import org.sonar.plugins.pmd.languages.ApexLanguageDeclaration;
import org.sonar.plugins.pmd.languages.ApexLanguageProperties;
import org.sonar.plugins.pmd.profile.PmdApexSonarWayProfile;
import org.sonar.plugins.pmd.rule.PmdApexRulesDefinition;

/**
 * Entry point for the PMD Apex plugin.
 */
public class PmdApexPlugin implements Plugin {

    @Override
    public void define(Context context) {
        context.addExtensions(
                PmdApexSensor.class,
                PmdConfiguration.class,
                PmdApexExecutor.class,
                PmdApexRulesDefinition.class,
                PmdApexSonarWayProfile.class,
                PmdViolationRecorder.class,
                ApexRuleRepositories.class
        );

        if (ApexLanguageDeclaration.isRequired(context.getRuntime(), context.getBootConfiguration())) {
            context.addExtension(ApexLanguage.class);
            context.addExtensions(ApexLanguageProperties.getProperties());
        }
    }
}
