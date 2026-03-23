/*
 *  Copyright 2021 The original authors
 *
 *  Licensed under the Apache License, Version 2.0 (the "License");
 *  you may not use this file except in compliance with the License.
 *  You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 *  Unless required by applicable law or agreed to in writing, software
 *  distributed under the License is distributed on an "AS IS" BASIS,
 *  WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 *  See the License for the specific language governing permissions and
 *  limitations under the License.
 */
package dev.morling.links.core;

import java.util.MissingResourceException;
import java.util.ResourceBundle;
import java.util.ServiceLoader;

import dev.morling.links.core.spi.LinksMessagesProvider;

public class ErrorHandler {

    public String getErrorMessage(String component, String key, UserContext context) {
        String bundleName = "dev.morling.links." + component + ".LinksMessages";

        ResourceBundle bundle = null;
        if (getClass().getModule().isNamed()) {
            for (LinksMessagesProvider provider : ServiceLoader.load(LinksMessagesProvider.class)) {
                bundle = provider.getBundle(bundleName, context.getLocale());
                if (bundle != null) break;
            }
        }

        if (bundle == null) {
            bundle = ResourceBundle.getBundle(bundleName, context.getLocale());
        }

        if (bundle != null) {
            return "[User: " + context.getName() + "] " + bundle.getString(component + "." + key);
        }
        throw new MissingResourceException("Can't find bundle for base name " + bundleName,
                bundleName, key);
    }
}
