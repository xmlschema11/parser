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

package org.apache.xerces.tests;

import java.io.StringReader;
import java.util.ArrayList;
import java.util.List;

import javax.xml.transform.stream.StreamSource;
import javax.xml.validation.SchemaFactory;

import junit.framework.TestCase;

import org.apache.xerces.dom.DOMInputImpl;
import org.apache.xerces.jaxp.validation.XMLSchema11Factory;
import org.apache.xerces.jaxp.validation.XMLSchemaFactory;
import org.w3c.dom.ls.LSInput;
import org.w3c.dom.ls.LSResourceResolver;
import org.xml.sax.ErrorHandler;
import org.xml.sax.SAXParseException;

/**
 * A schema document whose root element is excluded by conditional inclusion
 * gives an empty schema without errors: there must be a warning, unless the
 * document is referenced by another one.
 */
public class ConditionalInclusionRootTests extends TestCase {

    private static final String MAIN = "file:///main.xsd";

    private final List warnings = new ArrayList();

    public void testWarnsWhenTheVersionIsTooLow() throws Exception {
        load(new XMLSchemaFactory(), schema("vc:minVersion='1.1'", ""));
        assertWarning("1.0");
    }

    public void testWarnsWhenTheVersionIsTooHigh() throws Exception {
        load(new XMLSchema11Factory(), schema("vc:maxVersion='1.1'", ""));
        assertWarning("1.1");
    }

    public void testNoWarningWhenTheRootIsKept() throws Exception {
        load(new XMLSchema11Factory(), schema("vc:minVersion='1.1'", ""));
        load(new XMLSchemaFactory(), schema("vc:maxVersion='1.1'", ""));
        load(new XMLSchemaFactory(), schema("", "<xs:element name='b' vc:minVersion='1.1'/>"));
        assertEquals(warnings.toString(), 0, warnings.size());
    }

    public void testNoWarningForAnIncludedDocument() throws Exception {
        SchemaFactory factory = new XMLSchemaFactory();
        factory.setResourceResolver(new LSResourceResolver() {
            public LSInput resolveResource(String type, String namespaceURI, String publicId, String systemId, String baseURI) {
                return new DOMInputImpl(publicId, systemId, baseURI, new StringReader(schema("vc:minVersion='1.1'", "")), null);
            }
        });
        load(factory, schema("", "<xs:include schemaLocation='included.xsd'/>"));
        assertEquals(warnings.toString(), 0, warnings.size());
    }

    private void assertWarning(String version) {
        assertEquals(warnings.toString(), 1, warnings.size());
        String message = (String) warnings.get(0);
        assertTrue(message, message.startsWith("src-cip.2:"));
        assertTrue(message, message.indexOf(MAIN) != -1);
        assertTrue(message, message.endsWith("XML Schema " + version + "."));
    }

    private void load(SchemaFactory factory, String schema) throws Exception {
        factory.setErrorHandler(new ErrorHandler() {
            public void warning(SAXParseException exception) {
                warnings.add(exception.getMessage());
            }
            public void error(SAXParseException exception) throws SAXParseException {
                throw exception;
            }
            public void fatalError(SAXParseException exception) throws SAXParseException {
                throw exception;
            }
        });
        factory.newSchema(new StreamSource(new StringReader(schema), MAIN));
    }

    private static String schema(String rootAttributes, String content) {
        return "<xs:schema xmlns:xs='http://www.w3.org/2001/XMLSchema'"
                + " xmlns:vc='http://www.w3.org/2007/XMLSchema-versioning' " + rootAttributes + ">"
                + content + "<xs:element name='a'/></xs:schema>";
    }
}
