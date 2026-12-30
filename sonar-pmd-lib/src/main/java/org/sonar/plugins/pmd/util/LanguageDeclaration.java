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
package org.sonar.plugins.pmd.util;

import org.sonar.api.SonarEdition;
import org.sonar.api.SonarRuntime;
import org.sonar.api.config.Configuration;

import java.util.Set;

/**
 * Decides whether a plugin has to declare its language. Only one component can declare a language,
 * and SonarSource declares some languages itself from a certain edition up.
 */
public final class LanguageDeclaration {

    private LanguageDeclaration() {
        // static utility
    }

    public static boolean isRequired(SonarRuntime runtime, Configuration configuration, String optOutKey,
                                     Set<SonarEdition> editionsWithoutLanguage) {
        return editionsWithoutLanguage.contains(runtime.getEdition()) && configuration.getBoolean(optOutKey).orElse(true);
    }
}
