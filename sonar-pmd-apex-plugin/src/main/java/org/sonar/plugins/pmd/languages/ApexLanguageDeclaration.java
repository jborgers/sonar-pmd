/*
 * SonarQube PMD7 Plugin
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
package org.sonar.plugins.pmd.languages;

import org.sonar.api.SonarEdition;
import org.sonar.api.SonarRuntime;
import org.sonar.api.config.Configuration;

/**
 * Decides whether this plugin has to declare the Apex language. SonarSource declares it itself from Enterprise Edition up,
 * and only one component can declare a language.
 */
public final class ApexLanguageDeclaration {

    /**
     * Set to false when another installed plugin already declares the Apex language.
     */
    public static final String DECLARE_LANGUAGE_KEY = "sonar.pmd.apex.declareLanguage";

    private ApexLanguageDeclaration() {
        // static utility
    }

    public static boolean isRequired(SonarRuntime runtime, Configuration configuration) {
        final SonarEdition edition = runtime.getEdition();
        final boolean editionWithoutApex = edition == SonarEdition.COMMUNITY || edition == SonarEdition.DEVELOPER;
        return editionWithoutApex && configuration.getBoolean(DECLARE_LANGUAGE_KEY).orElse(true);
    }
}
