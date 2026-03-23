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
package dev.morling.links.core.internal;

import java.util.Locale;
import java.util.ResourceBundle.Control;

public class LinksMessagesControl extends Control {

    @Override
    public String toBundleName(String baseName, Locale locale) {
        baseName = baseName.replace(".LinksMessages", ".internal.LinksMessages");
        return super.toBundleName(baseName, locale);
    }
}
