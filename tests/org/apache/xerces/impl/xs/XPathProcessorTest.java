/*
 * Licensed to the Apache Software Foundation (ASF) under one or more
 * contributor license agreements.  See the NOTICE file distributed with
 * this work for additional information regarding copyright ownership.
 * The ASF licenses this file to You under the Apache License, Version 2.0
 * (the "License"); you may not use this file except in compliance with
 * the License.  You may obtain a copy of the License at
 * 
 *      http://www.apache.org/licenses/LICENSE-2.0
 * 
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package org.apache.xerces.impl.xs;

import java.io.File;
import java.io.FileWriter;
import java.io.StringReader;
import java.io.Writer;
import java.net.URL;
import java.net.URLClassLoader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.TreeMap;

import javax.xml.transform.stream.StreamSource;
import javax.xml.validation.Schema;
import javax.xml.validation.SchemaFactory;
import javax.xml.validation.Validator;

import org.apache.xerces.jaxp.validation.XMLSchema11Factory;
import org.apache.xerces.xs.ElementPSVI;
import org.apache.xerces.xs.xpath.XPathAtomicValue;
import org.apache.xerces.xs.xpath.XPathDynamicContext;
import org.apache.xerces.xs.xpath.XPathException;
import org.apache.xerces.xs.xpath.XPathExpression;
import org.apache.xerces.xs.xpath.XPathProcessor;
import org.apache.xerces.xs.xpath.XPathStaticContext;
import org.xml.sax.ErrorHandler;
import org.xml.sax.SAXParseException;

import junit.framework.TestCase;

/**
 * How the XPath processor of the schemas is chosen, and what it receives.
 */
public class XPathProcessorTest extends TestCase {

    private static final String CTA_FULL_XPATH = "http://apache.org/xml/features/validation/cta-full-xpath-checking";

    private static final String DOCUMENT = "<root xmlns='urn:test' xmlns:d='urn:doc' kind='k'><code>12</code><codes>d:a 7</codes></root>";

    private final List<String> fMessages = new ArrayList<String>();

    private final ErrorHandler fErrorHandler = new ErrorHandler() {
        public void warning(SAXParseException exception) {
            fMessages.add("warning " + exception.getMessage());
        }
        public void error(SAXParseException exception) {
            fMessages.add("error " + exception.getMessage());
        }
        public void fatalError(SAXParseException exception) {
            fMessages.add("fatal " + exception.getMessage());
        }
    };

    protected void setUp() {
        FakeProcessor.LOG.clear();
        System.clearProperty(XPathProcessorFinder.PROCESSOR_ID);
    }

    protected void tearDown() {
        System.clearProperty(XPathProcessorFinder.PROCESSOR_ID);
    }

    public void testSystemProperty() throws Exception {
        System.setProperty(XPathProcessorFinder.PROCESSOR_ID, FakeProcessor.class.getName());
        Schema schema = newSchema("root", "simple", false);
        assertEquals(Collections.emptyList(), fMessages);
        validate(schema);
        assertEquals(Collections.emptyList(), fMessages);
        assertEquals(Arrays.asList(new String[] {
            "compile simple {=urn:test, t=urn:test, xml=http://www.w3.org/XML/1998/namespace, xs=http://www.w3.org/2001/XMLSchema} default=null base=urn:test:schema.xsd value=true",
            "compile list {=urn:test, t=urn:test, xml=http://www.w3.org/XML/1998/namespace, xs=http://www.w3.org/2001/XMLSchema} default=null base=urn:test:schema.xsd value=true",
            "compile root {=urn:test, t=urn:test, xml=http://www.w3.org/XML/1998/namespace, xs=http://www.w3.org/2001/XMLSchema} default=urn:test base=urn:test:schema.xsd value=true",
            "evaluate simple node=null psvi=false schema=true [12 code]",
            // the items of a list of unions have the type of the member
            "evaluate list node=null psvi=false schema=true [d:a QName urn:doc, 7 integer]",
            "evaluate root node=root psvi=true schema=true []",
        }), FakeProcessor.LOG);
    }

    public void testTypeAlternative() throws Exception {
        System.setProperty(XPathProcessorFinder.PROCESSOR_ID, FakeProcessor.class.getName());
        Schema schema = newSchema("root", "simple", true);
        assertEquals(Collections.emptyList(), fMessages);
        validate(schema);
        assertEquals(Collections.emptyList(), fMessages);
        assertTrue(FakeProcessor.LOG.toString(), FakeProcessor.LOG.contains(
            "compile alternative {=urn:test, t=urn:test, xml=http://www.w3.org/XML/1998/namespace, xs=http://www.w3.org/2001/XMLSchema} default=urn:test base=urn:test:schema.xsd value=false"));
        assertTrue(FakeProcessor.LOG.toString(), FakeProcessor.LOG.contains("evaluate alternative node=root psvi=true schema=false []"));
    }

    public void testFalseAssertion() throws Exception {
        System.setProperty(XPathProcessorFinder.PROCESSOR_ID, FakeProcessor.class.getName());
        validate(newSchema("false", "simple", false));
        assertEquals(1, fMessages.size());
        assertTrue(fMessages.get(0), fMessages.get(0).startsWith("error cvc-assertion: Assertion evaluation ('false')"));
    }

    public void testDynamicError() throws Exception {
        System.setProperty(XPathProcessorFinder.PROCESSOR_ID, FakeProcessor.class.getName());
        validate(newSchema("dynamic:FOER0000", "simple", false));
        assertEquals(1, fMessages.size());
        assertTrue(fMessages.get(0), fMessages.get(0).startsWith("error cvc-assertion: "));
        assertTrue(fMessages.get(0), fMessages.get(0).endsWith("did not succeed. FOER0000 : dynamic."));
    }

    public void testStaticError() throws Exception {
        System.setProperty(XPathProcessorFinder.PROCESSOR_ID, FakeProcessor.class.getName());
        Schema schema = newSchema("static:XPST0003", "static:XPDY0050", false);
        assertEquals(2, fMessages.size());
        assertTrue(fMessages.get(0), fMessages.get(0).startsWith("warning cvc-xpath.3.13.4.2b: "));
        assertTrue(fMessages.get(1), fMessages.get(1).startsWith("error cvc-xpath.3.13.4.2a: "));
        // an assertion that couldn't compile is never true
        fMessages.clear();
        validate(schema);
        assertEquals(fMessages.toString(), 3, fMessages.size());
        assertTrue(fMessages.get(0), fMessages.get(0).startsWith("error cvc-assertions-valid: "));
        assertTrue(fMessages.get(1), fMessages.get(1).startsWith("error cvc-assertion: "));
        assertTrue(fMessages.get(2), fMessages.get(2).startsWith("error cvc-assertion: "));
    }

    public void testStaticErrorOfTypeAlternative() throws Exception {
        System.setProperty(XPathProcessorFinder.PROCESSOR_ID, FakeProcessor.class.getName());
        newSchema("root", "simple", "static:XPDY0050", true);
        newSchema("root", "simple", "static:XPST0003", true);
        newSchema("root", "simple", "static:XPST0017", true);
        assertEquals(3, fMessages.size());
        assertTrue(fMessages.get(0), fMessages.get(0).startsWith("warning c-cta-xpath-b: "));
        assertTrue(fMessages.get(1), fMessages.get(1).startsWith("error c-cta-xpath: "));
        assertTrue(fMessages.get(2), fMessages.get(2).startsWith("error c-cta-xpath-serr: "));
        assertTrue(fMessages.get(2), fMessages.get(2).endsWith("'XPST0017' occured in the XPath expression."));
    }

    public void testUnknownClass() throws Exception {
        System.setProperty(XPathProcessorFinder.PROCESSOR_ID, "org.example.Unknown");
        newSchema("root", "simple", false);
        // an error for every expression
        assertEquals(3, fMessages.size());
        assertEquals("error xpath-processor-failure: The XPath expression 'simple' can't be evaluated, because the XPath processor "
                     + "can't be loaded: Provider org.example.Unknown not found.", fMessages.get(0));
    }

    public void testNotAProcessor() throws Exception {
        System.setProperty(XPathProcessorFinder.PROCESSOR_ID, "java.lang.Object");
        newSchema("root", "simple", false);
        assertEquals(3, fMessages.size());
        assertTrue(fMessages.get(0), fMessages.get(0).endsWith("can't be loaded: java.lang.Object isn't an XPath processor."));
    }

    public void testService() throws Exception {
        withServices(new String[] {FakeProcessor.class.getName()}, new Runnable() {
            public void run() {
                newSchema("root", "simple", false);
            }
        });
        assertEquals(Collections.emptyList(), fMessages);
        assertEquals(3, FakeProcessor.LOG.size());
    }

    public void testAmbiguousServices() throws Exception {
        withServices(new String[] {FakeProcessor.class.getName(), OtherProcessor.class.getName()}, new Runnable() {
            public void run() {
                newSchema("root", "simple", false);
                // the system property chooses
                System.setProperty(XPathProcessorFinder.PROCESSOR_ID, OtherProcessor.class.getName());
                newSchema("root", "simple", false);
            }
        });
        assertEquals(fMessages.toString(), 3, fMessages.size());
        assertEquals("error xpath-processor-ambiguous: The XPath expression 'simple' can't be evaluated, because more than one XPath "
                     + "processor is available (" + FakeProcessor.class.getName() + ", " + OtherProcessor.class.getName() + "): set the "
                     + "system property 'org.apache.xerces.xs.xpath.XPathProcessor' to the name of the class to use.", fMessages.get(0));
        assertEquals(3, FakeProcessor.LOG.size());
    }

    public void testServiceThatCannotBeLoaded() throws Exception {
        withServices(new String[] {"org.example.Broken"}, new Runnable() {
            public void run() {
                newSchema("root", "simple", false);
            }
        });
        assertEquals(fMessages.toString(), 3, fMessages.size());
        assertTrue(fMessages.get(0), fMessages.get(0).startsWith("error xpath-processor-failure: "));
    }

    public void testNoOtherProcessor() throws Exception {
        newSchema("true()", "true()", false);
        if (isEngineAvailable()) {
            // the processor of this parser
            assertEquals(Collections.emptyList(), fMessages);
        }
        else {
            assertEquals(3, fMessages.size());
            assertEquals("error xpath-processor-missing: The XPath expression 'true()' can't be evaluated, because no XPath processor "
                         + "is available.", fMessages.get(0));
        }
    }

    public void testSchemaWithoutXPath() throws Exception {
        // no processor is needed, not even for the enumerations
        System.setProperty(XPathProcessorFinder.PROCESSOR_ID, "org.example.Unknown");
        Schema schema = newSchema("<xs:schema xmlns:xs='http://www.w3.org/2001/XMLSchema' xmlns:t='urn:test' "
                                  + "targetNamespace='urn:test' elementFormDefault='qualified'>"
                                  + "<xs:simpleType name='kind'><xs:restriction base='xs:string'><xs:enumeration value='k'/>"
                                  + "</xs:restriction></xs:simpleType>"
                                  + "<xs:element name='root'>"
                                  + "<xs:alternative test=\"@kind = 'k'\" type='t:root'/><xs:alternative type='xs:error'/>"
                                  + "</xs:element>"
                                  + "<xs:complexType name='root'><xs:sequence><xs:any maxOccurs='unbounded' processContents='skip'/>"
                                  + "</xs:sequence><xs:attribute name='kind' type='t:kind'/></xs:complexType>"
                                  + "</xs:schema>", false);
        assertEquals(Collections.emptyList(), fMessages);
        validate(schema);
        assertEquals(Collections.emptyList(), fMessages);
    }

    private static boolean isEngineAvailable() {
        try {
            Class.forName("org.eclipse.wst.xml.xpath2.processor.JFlexCupParser");
            return true;
        }
        catch (ClassNotFoundException ex) {
            return false;
        }
    }

    private Schema newSchema(String rootTest, String simpleTest, boolean fullXPathForAlternatives) {
        return newSchema(rootTest, simpleTest, "alternative", fullXPathForAlternatives);
    }

    private Schema newSchema(String rootTest, String simpleTest, String alternativeTest, boolean fullXPathForAlternatives) {
        String alternative = fullXPathForAlternatives ? "<xs:alternative test='" + alternativeTest + "' type='t:root' "
                                                        + "xpathDefaultNamespace='##targetNamespace'/>" : "";
        return newSchema("<xs:schema xmlns:xs='http://www.w3.org/2001/XMLSchema' xmlns:t='urn:test' xmlns='urn:test' "
                         + "targetNamespace='urn:test' elementFormDefault='qualified'>"
                         + "<xs:simpleType name='code'><xs:restriction base='xs:integer'>"
                         + "<xs:assertion test='" + simpleTest + "'/></xs:restriction></xs:simpleType>"
                         + "<xs:simpleType name='union'><xs:union memberTypes='xs:integer xs:QName'/></xs:simpleType>"
                         + "<xs:simpleType name='list'><xs:list itemType='t:union'/></xs:simpleType>"
                         + "<xs:simpleType name='codes'><xs:restriction base='t:list'>"
                         + "<xs:assertion test='list'/></xs:restriction></xs:simpleType>"
                         + "<xs:element name='root' type='t:root'>" + alternative + "</xs:element>"
                         + "<xs:complexType name='root'><xs:sequence><xs:element name='code' type='t:code'/>"
                         + "<xs:element name='codes' type='t:codes'/></xs:sequence>"
                         + "<xs:attribute name='kind'/>"
                         + "<xs:assert test='" + rootTest + "' xpathDefaultNamespace='##targetNamespace'/>"
                         + "</xs:complexType></xs:schema>", fullXPathForAlternatives);
    }

    private Schema newSchema(String schema, boolean fullXPathForAlternatives) {
        try {
            SchemaFactory factory = new XMLSchema11Factory();
            factory.setFeature(CTA_FULL_XPATH, fullXPathForAlternatives);
            factory.setErrorHandler(fErrorHandler);
            return factory.newSchema(new StreamSource(new StringReader(schema), "urn:test:schema.xsd"));
        }
        catch (Exception ex) {
            throw new RuntimeException(ex);
        }
    }

    private void validate(Schema schema) throws Exception {
        Validator validator = schema.newValidator();
        validator.setErrorHandler(fErrorHandler);
        validator.validate(new StreamSource(new StringReader(DOCUMENT)));
    }

    /*
     * Runs with a class loader that provides the given XPath processors as services.
     */
    private void withServices(String[] processors, Runnable runnable) throws Exception {
        File dir = File.createTempFile("xpath-processor", "");
        dir.delete();
        File file = new File(dir, "META-INF/services/" + XPathProcessorFinder.PROCESSOR_ID);
        assertTrue(file.getParentFile().mkdirs());
        Writer writer = new FileWriter(file);
        for (int idx = 0; idx < processors.length; idx++) {
            writer.write(processors[idx] + "\n");
        }
        writer.close();
        ClassLoader contextClassLoader = Thread.currentThread().getContextClassLoader();
        URLClassLoader classLoader = new URLClassLoader(new URL[] {dir.toURI().toURL()}, getClass().getClassLoader()) {
            protected Class<?> loadClass(String name, boolean resolve) throws ClassNotFoundException {
                if ("org.example.Broken".equals(name)) {
                    // what happens when the superclass of a provider is missing
                    throw new NoClassDefFoundError(name);
                }
                return super.loadClass(name, resolve);
            }
        };
        Thread.currentThread().setContextClassLoader(classLoader);
        try {
            runnable.run();
        }
        finally {
            Thread.currentThread().setContextClassLoader(contextClassLoader);
            classLoader.close();
            file.delete();
            file.getParentFile().delete();
            file.getParentFile().getParentFile().delete();
            dir.delete();
        }
    }

    /**
     * Says what it receives: its expressions are true, unless they start with "false", "static:" or "dynamic:".
     */
    public static class FakeProcessor implements XPathProcessor {

        static final List<String> LOG = new ArrayList<String>();

        public String getXPathVersion() {
            return "2.0";
        }

        public XPathExpression compile(final String expression, XPathStaticContext context) throws XPathException {
            if (expression.startsWith("static:")) {
                throw new XPathException(expression.substring(7), "static");
            }
            LOG.add("compile " + expression + " " + new TreeMap<String, String>(context.getNamespaces()) + " default="
                    + context.getDefaultElementNamespace() + " base=" + context.getBaseURI() + " value=" + context.isValueDeclared());
            return new XPathExpression() {
                public boolean evaluate(XPathDynamicContext context) throws XPathException {
                    List<String> values = new ArrayList<String>();
                    for (int idx = 0; idx < context.getValue().size(); idx++) {
                        XPathAtomicValue value = context.getValue().get(idx);
                        String name = value.getTypeDefinition().getName();
                        if ("QName".equals(name)) {
                            String prefix = value.getLexicalValue().substring(0, value.getLexicalValue().indexOf(':'));
                            name += " " + value.getNamespaceContext().getNamespaceURI(prefix);
                        }
                        values.add(value.getLexicalValue() + " " + name);
                    }
                    LOG.add("evaluate " + expression + " node="
                            + (context.getContextNode() != null ? context.getContextNode().getLocalName() : null)
                            + " psvi=" + (context.getContextNode() instanceof ElementPSVI)
                            + " schema=" + (context.getSchema() != null) + " " + values);
                    if (expression.startsWith("dynamic:")) {
                        throw new XPathException(expression.substring(8), "dynamic");
                    }
                    return !expression.startsWith("false");
                }
            };
        }

    }

    public static class OtherProcessor extends FakeProcessor {
    }

}
