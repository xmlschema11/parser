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

package org.apache.xerces.tests;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.xml.parsers.SAXParserFactory;
import javax.xml.transform.stream.StreamSource;
import javax.xml.validation.Schema;
import javax.xml.validation.Validator;

import org.apache.xerces.impl.Constants;
import org.apache.xerces.impl.XMLErrorReporter;
import org.apache.xerces.jaxp.SAXParserFactoryImpl;
import org.apache.xerces.parsers.XML11Configuration;
import org.apache.xerces.xni.QName;
import org.apache.xerces.xni.XMLLocator;
import org.apache.xerces.xni.XNIException;
import org.apache.xerces.xni.parser.XMLErrorHandler;
import org.apache.xerces.xni.parser.XMLInputSource;
import org.apache.xerces.xni.parser.XMLParseException;
import org.xml.sax.SAXException;
import org.xml.sax.XMLReader;

/**
 * @xerces.internal
 * 
 * @author: Mukul Gandhi IBM
 * @version $Id: SimpleTypeTests.java 1422538 2012-12-16 11:41:22Z mukulg $
 */
public class SimpleTypeTests extends XercesAbstractTestCase {

	public SimpleTypeTests(String name) {
		super(name);
	}
	
	public void testAnyAtomicType1() {
		String xmlfile = fDataDir+"/roger/anyAtomicType/Value/Example.xml";
		String schemapath = fDataDir+"/roger/anyAtomicType/Value/Example.xsd";	
		try {
		    Schema s = fSchemaFactory.newSchema(new StreamSource(schemapath));
            Validator v = s.newValidator();
		    v.setErrorHandler(this);
            v.validate(new StreamSource(xmlfile));
            assertNull(fErrSysId);
            assertNull(fFatErrSysId);
		} catch(Exception ex) {
		   ex.printStackTrace();
		   assertTrue(false);
		}
	}
	
	public void testSimpleType1() {
		String schemapath = fDataDir+"/simpletypes/test1.xsd";			
		try {
			fSchemaFactory.setErrorHandler(this);
		    Schema s = fSchemaFactory.newSchema(new StreamSource(schemapath));
            assertTrue(failureList.size() == 2);
            // test expected error messages
            List expectedMsgList = new ArrayList();
            FailureMesgFragments mesgFragments = new FailureMesgFragments();
            mesgFragments.setMessageFragment("st-props-correct.1: 'itemType' of xs:list and 'memberTypes' of xs:union cannot refer to special types, xs:anyAtomicType or xs:anySimpleType. The 'xs:list' component of simpleType '#AnonType_X' violates this constraint.");
            expectedMsgList.add(mesgFragments);
            mesgFragments = new FailureMesgFragments();
            mesgFragments.setMessageFragment("st-props-correct.1: 'itemType' of xs:list and 'memberTypes' of xs:union cannot refer to special types, xs:anyAtomicType or xs:anySimpleType. The 'xs:list' component of simpleType '#AnonType_Y' violates this constraint.");
            expectedMsgList.add(mesgFragments);
            assertTrue(areErrorMessagesConsistent(expectedMsgList));
		} catch(SAXException ex) {
		   ex.printStackTrace();
		}
	}
	
	public void testSimpleType2() {
		String schemapath = fDataDir+"/simpletypes/test2.xsd";			
		try {
			fSchemaFactory.setErrorHandler(this);
		    Schema s = fSchemaFactory.newSchema(new StreamSource(schemapath));
            assertTrue(failureList.size() == 2);
            // test expected error messages
            List expectedMsgList = new ArrayList();
            FailureMesgFragments mesgFragments = new FailureMesgFragments();
            mesgFragments.setMessageFragment("st-props-correct.1: 'itemType' of xs:list and 'memberTypes' of xs:union cannot refer to special types, xs:anyAtomicType or xs:anySimpleType. The 'xs:union' component of simpleType '#AnonType_X' violates this constraint.");
            expectedMsgList.add(mesgFragments);
            mesgFragments = new FailureMesgFragments();
            mesgFragments.setMessageFragment("st-props-correct.1: 'itemType' of xs:list and 'memberTypes' of xs:union cannot refer to special types, xs:anyAtomicType or xs:anySimpleType. The 'xs:union' component of simpleType '#AnonType_Y' violates this constraint.");
            expectedMsgList.add(mesgFragments);
            assertTrue(areErrorMessagesConsistent(expectedMsgList));
		} catch(SAXException ex) {
		   ex.printStackTrace();
		}
	}
	
	// the simple type errors tell whose value is invalid with two arguments that aren't in their message
	public void testSimpleType3() throws Exception {
		String xmlfile = fDataDir+"/simpletypes/test_value_owner.xml";
		String schemapath = fDataDir+"/simpletypes/test_value_owner.xsd";
		final Map owners = new HashMap();
		SAXParserFactory factory = new SAXParserFactoryImpl();
		factory.setNamespaceAware(true);
		factory.setSchema(fSchemaFactory.newSchema(new StreamSource(schemapath)));
		XMLReader reader = factory.newSAXParser().getXMLReader();
		reader.setProperty("http://apache.org/xml/properties/internal/error-reporter", new XMLErrorReporter() {
			public String reportError(XMLLocator location, String domain, String key, Object[] arguments, short severity, Exception exception) throws XNIException {
				if ("cvc-maxLength-valid".equals(key) || "cvc-pattern-valid".equals(key)) {
					QName element = (QName) arguments[arguments.length - 2];
					QName attribute = (QName) arguments[arguments.length - 1];
					owners.put(arguments[0], element.rawname + (attribute != null ? "/@" + attribute.rawname : ""));
				}
				return null;
			}
		});
		reader.parse(xmlfile);
		assertEquals(4, owners.size());
		assertEquals("simple", owners.get("simple text"));
		assertEquals("complex", owners.get("complex text"));
		assertEquals("complex/@a", owners.get("attribute a"));
		assertEquals("complex/@q:b", owners.get("attribute b"));
	}

	// the simple types follow the XML Schema version, even when it is set after the reset of the validator
	public void testSimpleType4() throws Exception {
		List keys = validateWithLateSchemaVersion(fDataDir+"/simpletypes/test_late_version.xml", null);
		// "+INF" is a valid xs:double, in the schema too, and xs:NOTATION needs an enumeration
		List expectedKeys = new ArrayList();
		expectedKeys.add("cvc-datatype-valid.1.2.4");
		expectedKeys.add("cvc-type.3.1.3");
		assertEquals(expectedKeys, keys);
	}

	// the same for the XML version of the datatypes, which is used with XML Schema 1.1 only
	public void testSimpleType5() throws Exception {
		String xmlfile = fDataDir+"/simpletypes/test_late_version_names.xml";
		assertTrue(validateWithLateSchemaVersion(xmlfile, "1.1").isEmpty());
		// one error for the default value in the schema, two for each of the two elements
		assertEquals(5, validateWithLateSchemaVersion(xmlfile, "1.0").size());
	}

	// returns the keys of the errors
	private List validateWithLateSchemaVersion(String xmlfile, final String datatypeXMLVersion) throws Exception {
		final List keys = new ArrayList();
		XML11Configuration config = new XML11Configuration() {
			protected void configurePipeline() {
				super.configurePipeline();
				fSchemaValidator.setProperty(Constants.XERCES_PROPERTY_PREFIX + Constants.XML_SCHEMA_VERSION_PROPERTY, Constants.W3C_XML_SCHEMA11_NS_URI);
			}
		};
		config.setFeature(Constants.SAX_FEATURE_PREFIX + Constants.VALIDATION_FEATURE, true);
		config.setFeature(Constants.XERCES_FEATURE_PREFIX + Constants.SCHEMA_VALIDATION_FEATURE, true);
		if (datatypeXMLVersion != null) {
			String property = Constants.XERCES_PROPERTY_PREFIX + Constants.DATATYPE_XML_VERSION_PROPERTY;
			config.addRecognizedProperties(new String[] { property });
			config.setProperty(property, datatypeXMLVersion);
		}
		config.setErrorHandler(new XMLErrorHandler() {
			public void warning(String domain, String key, XMLParseException exception) throws XNIException {
			}
			public void error(String domain, String key, XMLParseException exception) throws XNIException {
				keys.add(key);
			}
			public void fatalError(String domain, String key, XMLParseException exception) throws XNIException {
				throw exception;
			}
		});
		config.parse(new XMLInputSource(null, xmlfile, null));
		return keys;
	}

}
