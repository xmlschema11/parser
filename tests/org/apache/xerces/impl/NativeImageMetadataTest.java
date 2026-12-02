/*
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package org.apache.xerces.impl;

import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.util.ResourceBundle;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.apache.xerces.impl.xs.XMLSchemaLoader;

import junit.framework.TestCase;

/**
 * The classes and resources listed in the GraalVM native-image metadata must
 * exist, otherwise a renaming breaks the native images silently.
 */
public class NativeImageMetadataTest extends TestCase {

    private static final String DIR = "/META-INF/native-image/io.github.xmlschema11/xmlschema11-parser/";

    public void testReflection() throws Exception {
        String json = read("reflect-config.json");
        // all the entries are classes instantiated by name
        Matcher m = Pattern.compile("\\{ \"name\": \"([^\"]+)\", \"methods\": \\[\\{ \"name\": \"<init>\", \"parameterTypes\": \\[\\] \\}\\] \\}").matcher(json);
        int count = 0;
        while (m.find()) {
            Class.forName(m.group(1), false, XMLSchemaLoader.class.getClassLoader()).getConstructor();
            count++;
        }
        assertTrue(count > 0);
        assertEquals(count, occurrences(json, "\"methods\""));
    }

    public void testResources() throws Exception {
        String json = read("resource-config.json");
        Matcher m = Pattern.compile("\"pattern\": \"\\\\\\\\Q([^\\\\]+)\\\\\\\\E\"").matcher(json);
        int count = 0;
        while (m.find()) {
            assertNotNull(m.group(1), XMLSchemaLoader.class.getResource("/" + m.group(1)));
            count++;
        }
        assertTrue(count > 0);
        assertEquals(count, occurrences(json, "\"pattern\""));
        m = Pattern.compile("\"name\": \"([^\"]+)\"").matcher(json);
        count = 0;
        while (m.find()) {
            ResourceBundle.getBundle(m.group(1));
            count++;
        }
        assertTrue(count > 0);
    }

    private static String read(String name) throws Exception {
        // the class loader of the parser, which has the metadata
        InputStream in = XMLSchemaLoader.class.getResourceAsStream(DIR + name);
        assertNotNull(name, in);
        StringBuilder sb = new StringBuilder();
        Reader reader = new InputStreamReader(in, "UTF-8");
        try {
            char[] buffer = new char[4096];
            int n;
            while ((n = reader.read(buffer)) >= 0) {
                sb.append(buffer, 0, n);
            }
        } finally {
            reader.close();
        }
        return sb.toString();
    }

    private static int occurrences(String text, String what) {
        int count = 0;
        for (int i = text.indexOf(what); i >= 0; i = text.indexOf(what, i + 1)) {
            count++;
        }
        return count;
    }
}
