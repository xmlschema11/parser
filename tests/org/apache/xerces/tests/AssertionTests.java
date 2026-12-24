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
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.xml.parsers.SAXParserFactory;
import javax.xml.transform.stream.StreamSource;
import javax.xml.validation.Schema;
import javax.xml.validation.Validator;

import org.apache.xerces.impl.XMLErrorReporter;
import org.apache.xerces.jaxp.SAXParserFactoryImpl;
import org.apache.xerces.xni.QName;
import org.apache.xerces.xni.XMLLocator;
import org.apache.xerces.xni.XNIException;
import org.xml.sax.XMLReader;
import org.xml.sax.helpers.DefaultHandler;

/**
 * @xerces.internal
 * 
 * @author: Mukul Gandhi IBM
 * @version $Id: AssertionTests.java 1896245 2021-12-21 13:23:55Z mukulg $
 */
public class AssertionTests extends XercesAbstractTestCase {

	public AssertionTests(String name) {
		super(name);
	}
	
	public void testAssert1() {
		String xmlfile = fDataDir+"/assertions/test1.xml";
		String schemapath = fDataDir+"/assertions/test1.xsd";		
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
	
	public void testAssert2() {
		String xmlfile = fDataDir+"/assertions/test2.xml";
		String schemapath = fDataDir+"/assertions/test2.xsd";		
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
	
	public void testAssert3() {
		String xmlfile = fDataDir+"/assertions/test3.xml";
		String schemapath = fDataDir+"/assertions/test3.xsd";		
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
	
	public void testAssert4() {
		String xmlfile = fDataDir+"/assertions/test4.xml";
		String schemapath = fDataDir+"/assertions/test4.xsd";		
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
	
	public void testAssert5() {
		String xmlfile = fDataDir+"/assertions/test5.xml";
		String schemapath = fDataDir+"/assertions/test5.xsd";		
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
	
	public void testAssert6() {
		String xmlfile = fDataDir+"/assertions/test6.xml";
		String schemapath = fDataDir+"/assertions/test6.xsd";		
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
	
	public void testAssert7() {
		String xmlfile = fDataDir+"/assertions/test7.xml";
		String schemapath = fDataDir+"/assertions/test7.xsd";		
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
	
	public void testAssert8() {
		String xmlfile = fDataDir+"/assertions/test8.xml";
		String schemapath = fDataDir+"/assertions/test8.xsd";		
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
	
	public void testAssert9() {
		String xmlfile = fDataDir+"/assertions/test9.xml";
		String schemapath = fDataDir+"/assertions/test9.xsd";		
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
	
	public void testAssert10() {
		String xmlfile = fDataDir+"/assertions/test10.xml";
		String schemapath = fDataDir+"/assertions/test10.xsd";		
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
	
	public void testAssert11() {
		String xmlfile = fDataDir+"/assertions/test11.xml";
		String schemapath = fDataDir+"/assertions/test11.xsd";		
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
	
	public void testAssert12() {
		String xmlfile = fDataDir+"/assertions/test12.xml";
		String schemapath = fDataDir+"/assertions/test12.xsd";		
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
	
	public void testAssert13() {
		String xmlfile = fDataDir+"/assertions/test13.xml";
		String schemapath = fDataDir+"/assertions/test13.xsd";		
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
	
	public void testAssert14() {
		String xmlfile = fDataDir+"/assertions/test14.xml";
		String schemapath = fDataDir+"/assertions/test14.xsd";		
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
	
	public void testAssert15() {
		String xmlfile = fDataDir+"/assertions/test19.xml";
		String schemapath = fDataDir+"/assertions/test19.xsd";		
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
	
	public void testAssert16() {
		String xmlfile = fDataDir+"/roger/assertions/classification/classification.xml";
		String schemapath = fDataDir+"/roger/assertions/classification/classification.xsd";		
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
	
	public void testAssert18() {
		String xmlfile = fDataDir+"/roger/assertions/conditional-presence/conditional-mode-of-transportation.xml";
		String schemapath = fDataDir+"/roger/assertions/conditional-presence/conditional-mode-of-transportation.xsd";		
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
	
	public void testAssert19() {
		String xmlfile = fDataDir+"/roger/assertions/even-integers/even-integers.xml";
		String schemapath = fDataDir+"/roger/assertions/even-integers/even-integers_v1.xsd";		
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
	
	public void testAssert20() {
		String xmlfile = fDataDir+"/roger/assertions/even-integers/even-integers.xml";
		String schemapath = fDataDir+"/roger/assertions/even-integers/even-integers_v2.xsd";		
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
	
	public void testAssert21() {
		String xmlfile = fDataDir+"/roger/assertions/meeting-time/meeting-time_v1.xml";
		String schemapath = fDataDir+"/roger/assertions/meeting-time/meeting-time_v1.xsd";		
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
	
	public void testAssert22() {
		String xmlfile = fDataDir+"/roger/assertions/meeting-time/meeting-time_v2.xml";
		String schemapath = fDataDir+"/roger/assertions/meeting-time/meeting-time_v2.xsd";		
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
	
	public void testAssert23() {
		String xmlfile = fDataDir+"/roger/assertions/meeting-time/meeting-time_v3.xml";
		String schemapath = fDataDir+"/roger/assertions/meeting-time/meeting-time_v3.xsd";		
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
	
	public void testAssert24() {
		String xmlfile = fDataDir+"/roger/assertions/paragraph/paragraph.xml";
		String schemapath = fDataDir+"/roger/assertions/paragraph/paragraph.xsd";		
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
	
	public void testAssert25() {
		String xmlfile = fDataDir+"/roger/assertions/whats-the-value-space/BarnesAndNoble.xml";
		String schemapath = fDataDir+"/roger/assertions/whats-the-value-space/BookStore.xsd";		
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
	
	public void testAssert26() {
		String xmlfile = fDataDir+"/roger/assertions/whats-the-value-space/BarnesAndNoble_v2.xml";
		String schemapath = fDataDir+"/roger/assertions/whats-the-value-space/BookStore_v2.xsd";		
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
	
	public void testAssert27() {
		String xmlfile = fDataDir+"/roger/assertions/whats-the-value-space/Borders.xml";
		String schemapath = fDataDir+"/roger/assertions/whats-the-value-space/BookStore.xsd";		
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
	
	public void testAssert28() {
		String xmlfile = fDataDir+"/roger/assertions/auto-loan-application.xml";
		String schemapath = fDataDir+"/roger/assertions/auto-loan-application.xsd";		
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
	
	public void testAssert29() {
		String xmlfile = fDataDir+"/roger/assertions/auto-loan-application-ns.xml";
		String schemapath = fDataDir+"/roger/assertions/auto-loan-application-ns.xsd";		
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
	
	public void testAssert30() {
		String xmlfile = fDataDir+"/roger/assertions/election-results.xml";
		String schemapath = fDataDir+"/roger/assertions/election-results.xsd";		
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
	
	public void testAssert31() {
		String xmlfile = fDataDir+"/roger/assertions/todays-activity.xml";
		String schemapath = fDataDir+"/roger/assertions/todays-activity.xsd";		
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
	
	public void testAssert32() {
		String xmlfile = fDataDir+"/roger/assertions/classification.xml";
		String schemapath = fDataDir+"/roger/assertions/classification.xsd";		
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
	
	public void testAssert33() {
		String xmlfile = fDataDir+"/assertions/derivation1.xml";
		String schemapath = fDataDir+"/assertions/derivation1.xsd";		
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
	
	public void testAssert34() {
		String xmlfile = fDataDir+"/assertions/derivation2.xml";
		String schemapath = fDataDir+"/assertions/derivation2.xsd";		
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
	
	public void testAssert35() {
		String xmlfile = fDataDir+"/assertions/test23.xml";
		String schemapath = fDataDir+"/assertions/test23.xsd";		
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
	
	public void testAssert36() {
		String xmlfile = fDataDir+"/assertions/test25.xml";
		String schemapath = fDataDir+"/assertions/test25.xsd";		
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
	
	public void testAssert37() {
		String xmlfile = fDataDir+"/assertions/test26.xml";
		String schemapath = fDataDir+"/assertions/test26.xsd";		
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
	
	public void testAssert38() {
		String xmlfile = fDataDir+"/assertions/test27.xml";
		String schemapath = fDataDir+"/assertions/test27.xsd";		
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
	
	public void testAssert39() {
		String xmlfile = fDataDir+"/assertions/test28.xml";
		String schemapath = fDataDir+"/assertions/test28.xsd";		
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
	
	public void testAssert40() {
		String xmlfile = fDataDir+"/assertions/test29.xml";
		String schemapath = fDataDir+"/assertions/test29.xsd";		
		try {
		    Schema s = fSchemaFactory.newSchema(new StreamSource(schemapath));
            Validator v = s.newValidator();
		    v.setErrorHandler(this);
            v.validate(new StreamSource(xmlfile));
            // assertion must fail for test case to succeed
            String errStr = null;
            if (fErrSysId != null) {
              errStr = fErrSysId; 	
            }
            else if (fFatErrSysId != null) {
              errStr = fFatErrSysId; 	
            }
            assertNotNull(errStr);
		} catch(Exception ex) {
		   ex.printStackTrace();
		   assertTrue(false);
		}
	}
	
	public void testAssert41() {
		String xmlfile = fDataDir+"/assertions/test30.xml";
		String schemapath = fDataDir+"/assertions/test30.xsd";		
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
	
	public void testAssert42() {
		String xmlfile = fDataDir+"/assertions/test31.xml";
		String schemapath = fDataDir+"/assertions/test31.xsd";		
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
	
	public void testAssert43() {
		String xmlfile = fDataDir+"/assertions/test32.xml";
		String schemapath = fDataDir+"/assertions/test32.xsd";		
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
	
	public void testAssert44() {
		String xmlfile = fDataDir+"/assertions/test33.xml";
		String schemapath = fDataDir+"/assertions/test33.xsd";		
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
	
	public void testAssert45() {
		String xmlfile = fDataDir+"/assertions/test34.xml";
		String schemapath = fDataDir+"/assertions/test34.xsd";		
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
	
	public void testAssert46() {
		String xmlfile = fDataDir+"/assertions/test35.xml";
		String schemapath = fDataDir+"/assertions/test35.xsd";		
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
	
	public void testAssert47() {
		String xmlfile = fDataDir+"/assertions/test40.xml";
		String schemapath = fDataDir+"/assertions/test40.xsd";		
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
	
	public void testAssert48() {
		String xmlfile = fDataDir+"/assertions/test41.xml";
		String schemapath = fDataDir+"/assertions/test41.xsd";		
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
	
	public void testAssert49() {
		String xmlfile = fDataDir+"/assertions/list_union/listunion1.xml";
		String schemapath = fDataDir+"/assertions/list_union/listunion1.xsd";		
		try {
		    Schema s = fSchemaFactory.newSchema(new StreamSource(schemapath));
            Validator v = s.newValidator();
		    v.setErrorHandler(this);
            v.validate(new StreamSource(xmlfile));
            // assertion must fail for test case to succeed
            String errStr = null;
            if (fErrSysId != null) {
               errStr = fErrSysId; 	
            }
            else if (fFatErrSysId != null) {
               errStr = fFatErrSysId; 	
            }
            assertNotNull(errStr);
		} catch(Exception ex) {
		   ex.printStackTrace();
		   assertTrue(false);
		}
	}

	public void testAssert50() {
		String xmlfile = fDataDir+"/assertions/list_union/listunion2.xml";
		String schemapath = fDataDir+"/assertions/list_union/listunion2.xsd";		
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
	
	public void testAssert51() {
		String xmlfile = fDataDir+"/assertions/list_union/listunion3.xml";
		String schemapath = fDataDir+"/assertions/list_union/listunion3.xsd";		
		try {
		    Schema s = fSchemaFactory.newSchema(new StreamSource(schemapath));
            Validator v = s.newValidator();
		    v.setErrorHandler(this);
            v.validate(new StreamSource(xmlfile));
            // assertion must fail for test case to succeed
            String errStr = null;
            if (fErrSysId != null) {
               errStr = fErrSysId; 	
            }
            else if (fFatErrSysId != null) {
               errStr = fFatErrSysId; 	
            }
            assertNotNull(errStr);
		} catch(Exception ex) {
		   ex.printStackTrace();
		   assertTrue(false);
		}
	}
	
	public void testAssert52() {
		String xmlfile = fDataDir+"/assertions/list_union/listunion3.xml";
		String schemapath = fDataDir+"/assertions/list_union/listunion4.xsd";		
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
	
	public void testAssert53() {
		String xmlfile = fDataDir+"/assertions/list_union/listunion4.xml";
		String schemapath = fDataDir+"/assertions/list_union/listunion5.xsd";		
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
	
	public void testAssert54() {
		String xmlfile = fDataDir+"/assertions/list_union/listunion5.xml";
		String schemapath = fDataDir+"/assertions/list_union/listunion5.xsd";		
		try {
		    Schema s = fSchemaFactory.newSchema(new StreamSource(schemapath));
            Validator v = s.newValidator();
		    v.setErrorHandler(this);
            v.validate(new StreamSource(xmlfile));
            // assertion must fail for test case to succeed
            String errStr = null;
            if (fErrSysId != null) {
               errStr = fErrSysId; 	
            }
            else if (fFatErrSysId != null) {
               errStr = fFatErrSysId; 	
            }
            assertNotNull(errStr);
		} catch(Exception ex) {
		   ex.printStackTrace();
		   assertTrue(false);
		}
	}
	
	public void testAssert55() {
		String xmlfile = fDataDir+"/assertions/list_union/listunion6.xml";
		String schemapath = fDataDir+"/assertions/list_union/listunion6.xsd";		
		try {
		    Schema s = fSchemaFactory.newSchema(new StreamSource(schemapath));
            Validator v = s.newValidator();
		    v.setErrorHandler(this);
            v.validate(new StreamSource(xmlfile));
            // assertion must fail for test case to succeed
            String errStr = null;
            if (fErrSysId != null) {
               errStr = fErrSysId; 	
            }
            else if (fFatErrSysId != null) {
               errStr = fFatErrSysId; 	
            }
            assertNotNull(errStr);
		} catch(Exception ex) {
		   ex.printStackTrace();
		   assertTrue(false);
		}
	}
	
	public void testAssert56() {
		String xmlfile = fDataDir+"/assertions/list_union/listunion7.xml";
		String schemapath = fDataDir+"/assertions/list_union/listunion6.xsd";		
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
	
	public void testAssert57() {
		String xmlfile = fDataDir+"/assertions/list_union/listunion8.xml";
		String schemapath = fDataDir+"/assertions/list_union/listunion7.xsd";		
		try {
			Schema s = fSchemaFactory.newSchema(new StreamSource(schemapath));
            Validator v = s.newValidator();
		    v.setErrorHandler(this);
            v.validate(new StreamSource(xmlfile));
            // assertion must fail for test case to succeed
            String errStr = null;
            if (fErrSysId != null) {
               errStr = fErrSysId; 	
            }
            else if (fFatErrSysId != null) {
               errStr = fFatErrSysId; 	
            }
            assertNotNull(errStr);
		} catch(Exception ex) {
		   ex.printStackTrace();
		   assertTrue(false);
		}
	}
	
	public void testAssert58() {
		String xmlfile = fDataDir+"/assertions/list_union/listunion8.xml";
		String schemapath = fDataDir+"/assertions/list_union/listunion8.xsd";		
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
	
	public void testAssert59() {
		String xmlfile = fDataDir+"/assertions/list_union/listunion9.xml";
		String schemapath = fDataDir+"/assertions/list_union/listunion9.xsd";		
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
	
	public void testAssert60() {
		String xmlfile = fDataDir+"/assertions/list_union/listunion10.xml";
		String schemapath = fDataDir+"/assertions/list_union/listunion10.xsd";		
		try {
			Schema s = fSchemaFactory.newSchema(new StreamSource(schemapath));
            Validator v = s.newValidator();
		    v.setErrorHandler(this);
            v.validate(new StreamSource(xmlfile));
            // assertion must fail for test case to succeed
            String errStr = null;
            if (fErrSysId != null) {
               errStr = fErrSysId; 	
            }
            else if (fFatErrSysId != null) {
               errStr = fFatErrSysId; 	
            }
            assertNotNull(errStr);
		} catch(Exception ex) {
		   ex.printStackTrace();
		   assertTrue(false);
		}
	}
	
	public void testAssert61() {
		String xmlfile = fDataDir+"/assertions/test42.xml";
		String schemapath = fDataDir+"/assertions/test42.xsd";		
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
	
	public void testAssert62() {
		String xmlfile = fDataDir+"/assertions/test43.xml";
		String schemapath = fDataDir+"/assertions/test43.xsd";		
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
	
	public void testAssert63() {
		String xmlfile = fDataDir+"/assertions/test44.xml";
		String schemapath = fDataDir+"/assertions/test44.xsd";		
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
	
	public void testAssert64() {
		String xmlfile = fDataDir+"/assertions/list_union/listunion11.xml";
		String schemapath = fDataDir+"/assertions/list_union/listunion11.xsd";		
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
	
	public void testAssert65() {
		String xmlfile = fDataDir+"/assertions/whitespace/test1.xml";
		String schemapath = fDataDir+"/assertions/whitespace/test1.xsd";		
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
	
	public void testAssert66() {
		String xmlfile = fDataDir+"/assertions/whitespace/test1.xml";
		String schemapath = fDataDir+"/assertions/whitespace/test2.xsd";			
		try {
			Schema s = fSchemaFactory.newSchema(new StreamSource(schemapath));
            Validator v = s.newValidator();
		    v.setErrorHandler(this);
            v.validate(new StreamSource(xmlfile));
            // assertion must fail for test case to succeed
            String errStr = null;
            if (fErrSysId != null) {
               errStr = fErrSysId; 	
            }
            else if (fFatErrSysId != null) {
               errStr = fFatErrSysId; 	
            }
            assertNotNull(errStr);
		} catch(Exception ex) {
		   ex.printStackTrace();
		   assertTrue(false);
		}
	}
	
	public void testAssert67() {
		String xmlfile = fDataDir+"/assertions/whitespace/test3.xml";
		String schemapath = fDataDir+"/assertions/whitespace/test3.xsd";		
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
	
	public void testAssert68() {
		String xmlfile = fDataDir+"/assertions/whitespace/test3.xml";
		String schemapath = fDataDir+"/assertions/whitespace/test4.xsd";		
		try {
			Schema s = fSchemaFactory.newSchema(new StreamSource(schemapath));
            Validator v = s.newValidator();
		    v.setErrorHandler(this);
            v.validate(new StreamSource(xmlfile));
            // assertion must fail for test case to succeed
            String errStr = null;
            if (fErrSysId != null) {
               errStr = fErrSysId; 	
            }
            else if (fFatErrSysId != null) {
               errStr = fFatErrSysId; 	
            }
            assertNotNull(errStr);
		} catch(Exception ex) {
		   ex.printStackTrace();
		   assertTrue(false);
		}
	}
	
	public void testAssert69() {
		String xmlfile = fDataDir+"/assertions/whitespace/test3.xml";
		String schemapath = fDataDir+"/assertions/whitespace/test5.xsd";		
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
	
	public void testAssert70() {
		String xmlfile = fDataDir+"/assertions/po_sample/po.xml";
		String schemapath = fDataDir+"/assertions/po_sample/po.xsd";		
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
	
	public void testAssert71() {
		String xmlfile = fDataDir+"/assertions/namespace/ns1.xml";
		String schemapath = fDataDir+"/assertions/namespace/ns1.xsd";		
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
	
	public void testAssert72() {
		String xmlfile = fDataDir+"/assertions/namespace/ns2.xml";
		String schemapath = fDataDir+"/assertions/namespace/ns2.xsd";		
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
	
	public void testAssert73() {
		String xmlfile = fDataDir+"/assertions/namespace/ns3.xml";
		String schemapath = fDataDir+"/assertions/namespace/ns3.xsd";		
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
	
	public void testAssert74() {
		String xmlfile = fDataDir+"/assertions/namespace/ns4.xml";
		String schemapath = fDataDir+"/assertions/namespace/ns4.xsd";		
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
	
	public void testAssert75() {
		String xmlfile = fDataDir+"/assertions/namespace/ns5.xml";
		String schemapath = fDataDir+"/assertions/namespace/ns5.xsd";		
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
	
	public void testAssert76() {
		String xmlfile = fDataDir+"/assertions/list_union/listunion12.xml";
		String schemapath = fDataDir+"/assertions/list_union/listunion12.xsd";		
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
	
	public void testAssert77() {
		String xmlfile = fDataDir+"/assertions/list_union/listunion13.xml";
		String schemapath = fDataDir+"/assertions/list_union/listunion13.xsd";		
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
	
	public void testAssert78() {
		String xmlfile = fDataDir+"/assertions/modelgroup/test1.xml";
		String schemapath = fDataDir+"/assertions/modelgroup/test1.xsd";		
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
	
	public void testAssert79() {
		String xmlfile = fDataDir+"/assertions/modelgroup/test2.xml";
		String schemapath = fDataDir+"/assertions/modelgroup/test1.xsd";		
		try {
			Schema s = fSchemaFactory.newSchema(new StreamSource(schemapath));
            Validator v = s.newValidator();
		    v.setErrorHandler(this);
            v.validate(new StreamSource(xmlfile));
            // assertion must fail for test case to succeed
            String errStr = null;
            if (fErrSysId != null) {
               errStr = fErrSysId; 	
            }
            else if (fFatErrSysId != null) {
               errStr = fFatErrSysId; 	
            }
            assertNotNull(errStr);
		} catch(Exception ex) {
		   ex.printStackTrace();
		   assertTrue(false);
		}
	}
	
	public void testAssert80() {
		String xmlfile = fDataDir+"/assertions/wildcard/assert_wc1.xml";
		String schemapath = fDataDir+"/assertions/wildcard/assert_wc1.xsd";		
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
	
	public void testAssert81() {
		String xmlfile = fDataDir+"/assertions/modelgroup/test3.xml";
		String schemapath = fDataDir+"/assertions/modelgroup/test3.xsd";		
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
	
	public void testAssert82() {
		String xmlfile = fDataDir+"/assertions/wildcard/assert_wc2.xml";
		String schemapath = fDataDir+"/assertions/wildcard/assert_wc2_1.xsd";		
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
	
	public void testAssert83() {
		String xmlfile = fDataDir+"/assertions/wildcard/assert_wc2.xml";
		String schemapath = fDataDir+"/assertions/wildcard/assert_wc2_2.xsd";		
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
	
	public void testAssert84() {
		String xmlfile = fDataDir+"/assertions/attributes/test_attr_atomic1.xml";
		String schemapath = fDataDir+"/assertions/attributes/test_attr_atomic1.xsd";		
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
	
	public void testAssert85() {
		String xmlfile = fDataDir+"/assertions/attributes/test_attr_atomic2.xml";
		String schemapath = fDataDir+"/assertions/attributes/test_attr_atomic1.xsd";		
		try {
			Schema s = fSchemaFactory.newSchema(new StreamSource(schemapath));
            Validator v = s.newValidator();
		    v.setErrorHandler(this);
            v.validate(new StreamSource(xmlfile));
            // assertion must fail for test case to succeed
            String errStr = null;
            if (fErrSysId != null) {
               errStr = fErrSysId; 	
            }
            else if (fFatErrSysId != null) {
               errStr = fFatErrSysId; 	
            }
            assertNotNull(errStr);
		} catch(Exception ex) {
		   ex.printStackTrace();
		   assertTrue(false);
		}
	}
	
	public void testAssert86() {
		String xmlfile = fDataDir+"/assertions/attributes/test_attr_list1.xml";
		String schemapath = fDataDir+"/assertions/attributes/test_attr_list1.xsd";		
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
	
	public void testAssert87() {
		String xmlfile = fDataDir+"/assertions/attributes/test_attr_list2.xml";
		String schemapath = fDataDir+"/assertions/attributes/test_attr_list1.xsd";		
		try {
			Schema s = fSchemaFactory.newSchema(new StreamSource(schemapath));
            Validator v = s.newValidator();
		    v.setErrorHandler(this);
            v.validate(new StreamSource(xmlfile));
            // assertion must fail for test case to succeed
            String errStr = null;
            if (fErrSysId != null) {
               errStr = fErrSysId; 	
            }
            else if (fFatErrSysId != null) {
               errStr = fFatErrSysId; 	
            }
            assertNotNull(errStr);
		} catch(Exception ex) {
		   ex.printStackTrace();
		   assertTrue(false);
		}
	}
	
	public void testAssert88() {
		String xmlfile = fDataDir+"/assertions/attributes/test_attr_union1.xml";
		String schemapath = fDataDir+"/assertions/attributes/test_attr_union1.xsd";		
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
	
	public void testAssert89() {
		String xmlfile = fDataDir+"/assertions/attributes/test_attr_union2.xml";
		String schemapath = fDataDir+"/assertions/attributes/test_attr_union1.xsd";		
		try {
			Schema s = fSchemaFactory.newSchema(new StreamSource(schemapath));
            Validator v = s.newValidator();
		    v.setErrorHandler(this);
            v.validate(new StreamSource(xmlfile));
            // assertion must fail for test case to succeed
            String errStr = null;
            if (fErrSysId != null) {
               errStr = fErrSysId; 	
            }
            else if (fFatErrSysId != null) {
               errStr = fFatErrSysId; 	
            }
            assertNotNull(errStr);
		} catch(Exception ex) {
		   ex.printStackTrace();
		   assertTrue(false);
		}
	}
	
	public void testAssert90() {
		String xmlfile = fDataDir+"/assertions/attributes/test_attr_union3.xml";
		String schemapath = fDataDir+"/assertions/attributes/test_attr_union1.xsd";		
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
	
	public void testAssert91() {
		String xmlfile = fDataDir+"/assertions/list_union/list1.xml";
		String schemapath = fDataDir+"/assertions/list_union/list1.xsd";		
		try {
			Schema s = fSchemaFactory.newSchema(new StreamSource(schemapath));
            Validator v = s.newValidator();
		    v.setErrorHandler(this);
            v.validate(new StreamSource(xmlfile));
            // assertion must fail for test case to succeed
            String errStr = null;
            if (fErrSysId != null) {
               errStr = fErrSysId; 	
            }
            else if (fFatErrSysId != null) {
               errStr = fFatErrSysId; 	
            }
            assertNotNull(errStr);
		} catch(Exception ex) {
		   ex.printStackTrace();
		   assertTrue(false);
		}
	}
	
	public void testAssert92() {
		String xmlfile = fDataDir+"/assertions/list_union/list1.xml";
		String schemapath = fDataDir+"/assertions/list_union/list2.xsd";		
		try {
			Schema s = fSchemaFactory.newSchema(new StreamSource(schemapath));
            Validator v = s.newValidator();
		    v.setErrorHandler(this);
            v.validate(new StreamSource(xmlfile));
            // assertion must fail for test case to succeed
            String errStr = null;
            if (fErrSysId != null) {
               errStr = fErrSysId; 	
            }
            else if (fFatErrSysId != null) {
               errStr = fFatErrSysId; 	
            }
            assertNotNull(errStr);
		} catch(Exception ex) {
		   ex.printStackTrace();
		   assertTrue(false);
		}
	}
	
	public void testAssert93() {
		String xmlfile = fDataDir+"/assertions/defaultValues/test1.xml";
		String schemapath = fDataDir+"/assertions/defaultValues/test1.xsd";		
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
	
	public void testAssert94() {
		String xmlfile = fDataDir+"/assertions/defaultValues/test2.xml";
		String schemapath = fDataDir+"/assertions/defaultValues/test2.xsd";		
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
	
	public void testAssert95() {
		String xmlfile = fDataDir+"/assertions/defaultValues/test1.xml";
		String schemapath = fDataDir+"/assertions/defaultValues/test3.xsd";		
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
	
	public void testAssert96() {
		String xmlfile = fDataDir+"/assertions/defaultValues/test1.xml";
		String schemapath = fDataDir+"/assertions/defaultValues/test4.xsd";		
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
	
	public void testAssert97() {
		String xmlfile = fDataDir+"/assertions/defaultValues/test3.xml";
		String schemapath = fDataDir+"/assertions/defaultValues/test5.xsd";		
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
	
	public void testAssert98() {
		String xmlfile = fDataDir+"/assertions/list_union/list3.xml";
		String schemapath = fDataDir+"/assertions/list_union/list3.xsd";		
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
	
	public void testAssert99() {
		String xmlfile = fDataDir+"/assertions/list_union/list2.xml";
		String schemapath = fDataDir+"/assertions/list_union/list3.xsd";		
		try {
			Schema s = fSchemaFactory.newSchema(new StreamSource(schemapath));
            Validator v = s.newValidator();
		    v.setErrorHandler(this);
            v.validate(new StreamSource(xmlfile));
            // assertion must fail for test case to succeed
            String errStr = null;
            if (fErrSysId != null) {
               errStr = fErrSysId; 	
            }
            else if (fFatErrSysId != null) {
               errStr = fFatErrSysId; 	
            }
            assertNotNull(errStr);
		} catch(Exception ex) {
		   ex.printStackTrace();
		   assertTrue(false);
		}
	}
	
	public void testAssert100() {
		String xmlfile = fDataDir+"/assertions/ST/list/test1.xml";
		String schemapath = fDataDir+"/assertions/ST/list/test1.xsd";		
		try {
		    Schema s = fSchemaFactory.newSchema(new StreamSource(schemapath));
            Validator v = s.newValidator();
		    v.setErrorHandler(this);
            v.validate(new StreamSource(xmlfile));
            // test a
            assertTrue(failureList.size() == 6);
            
            // test b
            // test expected error messages
            List expectedMsgList = new ArrayList();
            FailureMesgFragments mesgFragments = new FailureMesgFragments();
            mesgFragments.setMessageFragment("for element 'list' on schema type 'MY_INT'");
            mesgFragments.setMessageFragment("Assertion failed for an xs:list member value '1'");
            expectedMsgList.add(mesgFragments);
            mesgFragments = new FailureMesgFragments();
            mesgFragments.setMessageFragment("for element 'list' on schema type 'MY_INT'");
            mesgFragments.setMessageFragment("Assertion failed for an xs:list member value '3'");
            expectedMsgList.add(mesgFragments);
            mesgFragments = new FailureMesgFragments();
            mesgFragments.setMessageFragment("for element 'a' on schema type 'MY_INT'");
            expectedMsgList.add(mesgFragments);            
            assertTrue(areErrorMessagesConsistent(expectedMsgList));
		} catch(Exception ex) {
		   ex.printStackTrace();
		   assertTrue(false);
		}
	}
	
	public void testAssert101() {
		String xmlfile = fDataDir+"/assertions/ST/list/test2.xml";
		String schemapath = fDataDir+"/assertions/ST/list/test2.xsd";		
		try {
		    Schema s = fSchemaFactory.newSchema(new StreamSource(schemapath));
            Validator v = s.newValidator();
		    v.setErrorHandler(this);
            v.validate(new StreamSource(xmlfile));
            assertTrue(failureList.size() == 6);
		} catch(Exception ex) {
		   ex.printStackTrace();
		   assertTrue(false);
		}
	}
	
	public void testAssert102() {
		String xmlfile = fDataDir+"/assertions/ST/list/test3.xml";
		String schemapath = fDataDir+"/assertions/ST/list/test3.xsd";		
		try {
		    Schema s = fSchemaFactory.newSchema(new StreamSource(schemapath));
            Validator v = s.newValidator();
		    v.setErrorHandler(this);
            v.validate(new StreamSource(xmlfile));
            assertTrue(failureList.size() == 6);
		} catch(Exception ex) {
		   ex.printStackTrace();
		   assertTrue(false);
		}
	}
	
	public void testAssert103() {
		String xmlfile = fDataDir+"/assertions/ST/list/test4.xml";
		String schemapath = fDataDir+"/assertions/ST/list/test4.xsd";		
		try {
		    Schema s = fSchemaFactory.newSchema(new StreamSource(schemapath));
            Validator v = s.newValidator();
		    v.setErrorHandler(this);
            v.validate(new StreamSource(xmlfile));
            assertTrue(failureList.size() == 4);
		} catch(Exception ex) {
		   ex.printStackTrace();
		   assertTrue(false);
		}
	}
	
	public void testAssert104() {
		String xmlfile = fDataDir+"/assertions/ST/list/test5.xml";
		String schemapath = fDataDir+"/assertions/ST/list/test5.xsd";		
		try {
		    Schema s = fSchemaFactory.newSchema(new StreamSource(schemapath));
            Validator v = s.newValidator();
		    v.setErrorHandler(this);
            v.validate(new StreamSource(xmlfile));
            assertTrue(failureList.size() == 8);
		} catch(Exception ex) {
		   ex.printStackTrace();
		   assertTrue(false);
		}
	}
	
	public void testAssert105() {
		String xmlfile = fDataDir+"/assertions/ST/list/test6.xml";
		String schemapath = fDataDir+"/assertions/ST/list/test6.xsd";		
		try {
		    Schema s = fSchemaFactory.newSchema(new StreamSource(schemapath));
            Validator v = s.newValidator();
		    v.setErrorHandler(this);
            v.validate(new StreamSource(xmlfile));
            assertTrue(failureList.size() == 6);
		} catch(Exception ex) {
		   ex.printStackTrace();
		   assertTrue(false);
		}
	}
	
	public void testAssert106() {
		String xmlfile = fDataDir+"/assertions/ST/list/test7.xml";
		String schemapath = fDataDir+"/assertions/ST/list/test7.xsd";		
		try {
		    Schema s = fSchemaFactory.newSchema(new StreamSource(schemapath));
            Validator v = s.newValidator();
		    v.setErrorHandler(this);
            v.validate(new StreamSource(xmlfile));
            assertTrue(failureList.size() == 20);
		} catch(Exception ex) {
		   ex.printStackTrace();
		   assertTrue(false);
		}
	}
	
	public void testAssert107() {
		String xmlfile = fDataDir+"/assertions/test46_1.xml";
		String schemapath = fDataDir+"/assertions/test46.xsd";		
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
	
	public void testAssert108() {
		String xmlfile = fDataDir+"/assertions/test46_2.xml";
		String schemapath = fDataDir+"/assertions/test46.xsd";		
		try {
		    Schema s = fSchemaFactory.newSchema(new StreamSource(schemapath));
            Validator v = s.newValidator();
		    v.setErrorHandler(this);
            v.validate(new StreamSource(xmlfile));
            // test expected error messages
            List expectedMsgList = new ArrayList();
            FailureMesgFragments mesgFragments = new FailureMesgFragments();
            mesgFragments.setMessageFragment("evaluation ('z') for element 'X' on schema type 'X_TYPE' did not succeed");
            expectedMsgList.add(mesgFragments);            
            assertTrue(areErrorMessagesConsistent(expectedMsgList));
		} catch(Exception ex) {
		   ex.printStackTrace();
		   assertTrue(false);
		}
	}
	
	public void testAssert109() {
		String xmlfile = fDataDir+"/assertions/test46_3.xml";
		String schemapath = fDataDir+"/assertions/test46.xsd";		
		try {
		    Schema s = fSchemaFactory.newSchema(new StreamSource(schemapath));
            Validator v = s.newValidator();
		    v.setErrorHandler(this);
            v.validate(new StreamSource(xmlfile));
            // test expected error messages
            List expectedMsgList = new ArrayList();
            FailureMesgFragments mesgFragments = new FailureMesgFragments();
            mesgFragments.setMessageFragment("evaluation ('y') for element 'X' on schema type 'X_TYPE' did not succeed");
            expectedMsgList.add(mesgFragments);
            mesgFragments = new FailureMesgFragments();
            mesgFragments.setMessageFragment("evaluation ('z') for element 'X' on schema type 'X_TYPE' did not succeed");
            expectedMsgList.add(mesgFragments);
            assertTrue(areErrorMessagesConsistent(expectedMsgList));
		} catch(Exception ex) {
		   ex.printStackTrace();
		   assertTrue(false);
		}
	}
	
	public void testAssert110() {
		String xmlfile = fDataDir+"/assertions/test46_2.xml";
		String schemapath = fDataDir+"/assertions/test47.xsd";		
		try {
		    Schema s = fSchemaFactory.newSchema(new StreamSource(schemapath));
            Validator v = s.newValidator();
		    v.setErrorHandler(this);
            v.validate(new StreamSource(xmlfile));
            // test expected error messages
            List expectedMsgList = new ArrayList();
            FailureMesgFragments mesgFragments = new FailureMesgFragments();
            mesgFragments.setMessageFragment("evaluation ('z') for element 'X' on schema type '#AnonType_X' did not succeed");
            expectedMsgList.add(mesgFragments);            
            assertTrue(areErrorMessagesConsistent(expectedMsgList));
		} catch(Exception ex) {
		   ex.printStackTrace();
		   assertTrue(false);
		}
	}
	
	public void testAssert111() {
		String xmlfile = fDataDir+"/assertions/test46_3.xml";
		String schemapath = fDataDir+"/assertions/test47.xsd";		
		try {
		    Schema s = fSchemaFactory.newSchema(new StreamSource(schemapath));
            Validator v = s.newValidator();
		    v.setErrorHandler(this);
            v.validate(new StreamSource(xmlfile));
            assertTrue(failureList.size() == 2);
            // test expected error messages
            List expectedMsgList = new ArrayList();
            FailureMesgFragments mesgFragments = new FailureMesgFragments();
            mesgFragments.setMessageFragment("evaluation ('y') for element 'X' on schema type '#AnonType_X' did not succeed");
            expectedMsgList.add(mesgFragments);
            mesgFragments = new FailureMesgFragments();
            mesgFragments.setMessageFragment("evaluation ('z') for element 'X' on schema type '#AnonType_X' did not succeed");
            expectedMsgList.add(mesgFragments);
            assertTrue(areErrorMessagesConsistent(expectedMsgList));
		} catch(Exception ex) {
		   ex.printStackTrace();
		   assertTrue(false);
		}
	}
	
	public void testAssert112() {
		String xmlfile = fDataDir+"/assertions/test48_1.xml";
		String schemapath = fDataDir+"/assertions/test48.xsd";		
		try {
		    Schema s = fSchemaFactory.newSchema(new StreamSource(schemapath));
            Validator v = s.newValidator();
		    v.setErrorHandler(this);
            v.validate(new StreamSource(xmlfile));
            assertTrue(failureList.size() == 5);
            // test expected error messages
            List expectedMsgList = new ArrayList();
            FailureMesgFragments mesgFragments = new FailureMesgFragments();
            mesgFragments.setMessageFragment("evaluation ('@a') for element 'X' on schema type 'X_TYPE' did not succeed");
            expectedMsgList.add(mesgFragments);
            mesgFragments = new FailureMesgFragments();
            mesgFragments.setMessageFragment("evaluation ('$value mod 2 = 0') for element 'X' on schema type '#AnonType_INTLIST' did not succeed");
            mesgFragments.setMessageFragment("failed for an xs:list member value '1'");
            expectedMsgList.add(mesgFragments);            
            mesgFragments = new FailureMesgFragments();
            mesgFragments.setMessageFragment("evaluation ('$value mod 2 = 0') for element 'X' on schema type '#AnonType_INTLIST' did not succeed");
            mesgFragments.setMessageFragment("failed for an xs:list member value '3'");
            expectedMsgList.add(mesgFragments);
            assertTrue(areErrorMessagesConsistent(expectedMsgList));
		} catch(Exception ex) {
		   ex.printStackTrace();
		   assertTrue(false);
		}
	}
	
	public void testAssert113() {
		String xmlfile = fDataDir+"/assertions/test48_2.xml";
		String schemapath = fDataDir+"/assertions/test48.xsd";		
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
	
	public void testAssert114() {
		String xmlfile = fDataDir+"/assertions/wildcard/test1_1.xml";
		String schemapath = fDataDir+"/assertions/wildcard/test1.xsd";	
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
	
	public void testAssert115() {
		String xmlfile = fDataDir+"/assertions/wildcard/test1_2.xml";
		String schemapath = fDataDir+"/assertions/wildcard/test1.xsd";			
		try {
		    Schema s = fSchemaFactory.newSchema(new StreamSource(schemapath));
            Validator v = s.newValidator();
		    v.setErrorHandler(this);
            v.validate(new StreamSource(xmlfile));
            assertTrue(failureList.size() == 1);
            // test expected error messages
            List expectedMsgList = new ArrayList();
            FailureMesgFragments mesgFragments = new FailureMesgFragments();
            mesgFragments.setMessageFragment("evaluation ('a or b') for element 'X' on schema type '#AnonType_X' did not succeed");
            expectedMsgList.add(mesgFragments);
            assertTrue(areErrorMessagesConsistent(expectedMsgList));
		} catch(Exception ex) {
		   ex.printStackTrace();
		   assertTrue(false);
		}
	}
	
	public void testAssert116() {
		String xmlfile = fDataDir+"/assertions/wildcard/test2_1.xml";
		String schemapath = fDataDir+"/assertions/wildcard/test2.xsd";	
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
	
	public void testAssert117() {
		String xmlfile = fDataDir+"/assertions/wildcard/test2_2.xml";
		String schemapath = fDataDir+"/assertions/wildcard/test2.xsd";			
		try {
		    Schema s = fSchemaFactory.newSchema(new StreamSource(schemapath));
            Validator v = s.newValidator();
		    v.setErrorHandler(this);
            v.validate(new StreamSource(xmlfile));
            assertTrue(failureList.size() == 1);
            // test expected error messages
            List expectedMsgList = new ArrayList();
            FailureMesgFragments mesgFragments = new FailureMesgFragments();
            mesgFragments.setMessageFragment("evaluation ('not(notallowed)') for element 'X' on schema type '#AnonType_X' did not succeed");
            expectedMsgList.add(mesgFragments);
            assertTrue(areErrorMessagesConsistent(expectedMsgList));
		} catch(Exception ex) {
		   ex.printStackTrace();
		   assertTrue(false);
		}
	}
	
	public void testAssert118() {
		String xmlfile = fDataDir+"/assertions/errors/test1.xml";
		String schemapath = fDataDir+"/assertions/errors/test1.xsd";			
		try {
		    Schema s = fSchemaFactory.newSchema(new StreamSource(schemapath));
            Validator v = s.newValidator();
		    v.setErrorHandler(this);
            v.validate(new StreamSource(xmlfile));
            assertTrue(failureList.size() == 1);
            // test expected error messages
            List expectedMsgList = new ArrayList();
            FailureMesgFragments mesgFragments = new FailureMesgFragments();
            mesgFragments.setMessageFragment("cvc-assertion: Assertion evaluation ('countxx(a) gt 1') for element 'X' on schema type '#AnonType_X' did not succeed");
            mesgFragments.setMessageFragment("XPST0017 : Function does not exist: countxx arity: 1");
            expectedMsgList.add(mesgFragments);
            assertTrue(areErrorMessagesConsistent(expectedMsgList));
		} catch(Exception ex) {
		   ex.printStackTrace();
		   assertTrue(false);
		}
	}
	
	public void testAssert119() {
		String xmlfile = fDataDir+"/assertions/errors/test2.xml";
		String schemapath = fDataDir+"/assertions/errors/test2.xsd";			
		try {
		    Schema s = fSchemaFactory.newSchema(new StreamSource(schemapath));
            Validator v = s.newValidator();
		    v.setErrorHandler(this);
            v.validate(new StreamSource(xmlfile));
            assertTrue(failureList.size() == 2);
            // test expected error messages
            List expectedMsgList = new ArrayList();
            FailureMesgFragments mesgFragments = new FailureMesgFragments();
            mesgFragments.setMessageFragment("cvc-assertions-valid: Value '100' is not facet-valid with respect to assertion '. = 100'");
            mesgFragments.setMessageFragment("XPDY0002 : Context is undefined");
            expectedMsgList.add(mesgFragments);
            mesgFragments = new FailureMesgFragments();
            mesgFragments.setMessageFragment("cvc-assertion: Assertion evaluation ('. = 100') for element 'X' on schema type '#AnonType_X' did not succeed");
            mesgFragments.setMessageFragment("XPDY0002 : Context is undefined");
            expectedMsgList.add(mesgFragments);
            assertTrue(areErrorMessagesConsistent(expectedMsgList));
		} catch(Exception ex) {
		   ex.printStackTrace();
		   assertTrue(false);
		}
	}
	
	public void testAssert120() {
		String xmlfile = fDataDir+"/assertions/errors/test1.xml";
		String schemapath = fDataDir+"/assertions/errors/test3.xsd";			
		try {
		    Schema s = fSchemaFactory.newSchema(new StreamSource(schemapath));
            Validator v = s.newValidator();
		    v.setErrorHandler(this);
            v.validate(new StreamSource(xmlfile));
            assertTrue(failureList.size() == 1);
            // test expected error messages
            List expectedMsgList = new ArrayList();
            FailureMesgFragments mesgFragments = new FailureMesgFragments();
            mesgFragments.setMessageFragment("cvc-assertion: Assertion evaluation ('xx:my = 'http://xx'') for element 'X' on schema type '#AnonType_X' did not succeed");
            mesgFragments.setMessageFragment("XPST0081 : Unknown prefix: xx");
            expectedMsgList.add(mesgFragments);
            assertTrue(areErrorMessagesConsistent(expectedMsgList));
		} catch(Exception ex) {
		   ex.printStackTrace();
		   assertTrue(false);
		}
	}
	
	public void testAssert121() {
		String xmlfile = fDataDir+"/assertions/errors/test1.xml";
		String schemapath = fDataDir+"/assertions/errors/test4.xsd";			
		try {
		    Schema s = fSchemaFactory.newSchema(new StreamSource(schemapath));
            Validator v = s.newValidator();
		    v.setErrorHandler(this);
            v.validate(new StreamSource(xmlfile));
            assertTrue(failureList.size() == 1);
            // test expected error messages
            List expectedMsgList = new ArrayList();
            FailureMesgFragments mesgFragments = new FailureMesgFragments();
            mesgFragments.setMessageFragment("cvc-assertion: Assertion evaluation ('xx:my = 'hello'') for element 'X' on schema type '#AnonType_X' did not succeed");
            expectedMsgList.add(mesgFragments);
            assertTrue(areErrorMessagesConsistent(expectedMsgList));
		} catch(Exception ex) {
		   ex.printStackTrace();
		   assertTrue(false);
		}
	}
	
	public void testAssert122() {
		String xmlfile = fDataDir+"/assertions/test49.xml";
		String schemapath = fDataDir+"/assertions/test49.xsd";		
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
	
	public void testAssert123() {
		String xmlfile = fDataDir+"/assertions/test49.xml";
		String schemapath = fDataDir+"/assertions/test50.xsd";		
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
	
	public void testAssert124() {
		String xmlfile = fDataDir+"/assertions/namespace/ns6.xml";
		String schemapath = fDataDir+"/assertions/namespace/ns6_1.xsd";		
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
	
	public void testAssert125() {
		String xmlfile = fDataDir+"/assertions/namespace/ns6.xml";
		String schemapath = fDataDir+"/assertions/namespace/ns6_2.xsd";			
		try {
		    Schema s = fSchemaFactory.newSchema(new StreamSource(schemapath));
            Validator v = s.newValidator();
		    v.setErrorHandler(this);
            v.validate(new StreamSource(xmlfile));
            assertTrue(failureList.size() == 2);
            // test expected error messages
            List expectedMsgList = new ArrayList();
            FailureMesgFragments mesgFragments = new FailureMesgFragments();
            mesgFragments.setMessageFragment("cvc-assertion: Assertion evaluation ('namespace-uri-from-QName(node-name(ns0:Y)) = 'http://x.y1'') for element 'X' on schema type '#AnonType_X' did not succeed.");
            expectedMsgList.add(mesgFragments);
            mesgFragments = new FailureMesgFragments();
            mesgFragments.setMessageFragment("cvc-assertion: Assertion evaluation ('namespace-uri-from-QName(node-name(Y)) = 'http://x.y1'') for element 'X' on schema type '#AnonType_X' did not succeed.");
            expectedMsgList.add(mesgFragments);
            assertTrue(areErrorMessagesConsistent(expectedMsgList));
		} catch(Exception ex) {
		   ex.printStackTrace();
		   assertTrue(false);
		}
	}
	
	public void testAssert126() {
		String xmlfile = fDataDir+"/assertions/misc_xpath/instOf1.xml";
		String schemapath = fDataDir+"/assertions/misc_xpath/instOf_1.xsd";		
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
	
	public void testAssert127() {
		String xmlfile = fDataDir+"/assertions/misc_xpath/instOf1.xml";
		String schemapath = fDataDir+"/assertions/misc_xpath/instOf_2.xsd";			
		try {
		    Schema s = fSchemaFactory.newSchema(new StreamSource(schemapath));
            Validator v = s.newValidator();
		    v.setErrorHandler(this);
            v.validate(new StreamSource(xmlfile));
            assertTrue(failureList.size() == 2);
            // test expected error messages
            List expectedMsgList = new ArrayList();
            FailureMesgFragments mesgFragments = new FailureMesgFragments();
            mesgFragments.setMessageFragment("cvc-assertion: Assertion evaluation ('Y instance of xs:integer') for element 'X' on schema type '#AnonType_X' did not succeed.");
            expectedMsgList.add(mesgFragments);
            mesgFragments = new FailureMesgFragments();
            mesgFragments.setMessageFragment("cvc-assertion: Assertion evaluation ('@att1 instance of xs:string') for element 'X' on schema type '#AnonType_X' did not succeed.");
            expectedMsgList.add(mesgFragments);
            assertTrue(areErrorMessagesConsistent(expectedMsgList));
		} catch(Exception ex) {
		   ex.printStackTrace();
		   assertTrue(false);
		}
	}
	
	public void testAssert128() {
		String xmlfile = fDataDir+"/assertions/namespace/ns7.xml";
		String schemapath = fDataDir+"/assertions/namespace/ns7_1.xsd";		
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
	
	public void testAssert129() {
		String xmlfile = fDataDir+"/assertions/namespace/ns7.xml";
		String schemapath = fDataDir+"/assertions/namespace/ns7_2.xsd";			
		try {
		    Schema s = fSchemaFactory.newSchema(new StreamSource(schemapath));
            Validator v = s.newValidator();
		    v.setErrorHandler(this);
            v.validate(new StreamSource(xmlfile));
            assertTrue(failureList.size() == 2);
            // test expected error messages
            List expectedMsgList = new ArrayList();
            FailureMesgFragments mesgFragments = new FailureMesgFragments();
            mesgFragments.setMessageFragment("cvc-assertion: Assertion evaluation ('namespace-uri-from-QName(node-name(*[1])) = 'http://x.y1'') for element 'X' on schema type '#AnonType_X' did not succeed.");
            expectedMsgList.add(mesgFragments);
            mesgFragments = new FailureMesgFragments();
            mesgFragments.setMessageFragment("cvc-assertion: Assertion evaluation ('namespace-uri-from-QName(node-name(*[2])) = 'http://x.y2'') for element 'X' on schema type '#AnonType_X' did not succeed.");
            expectedMsgList.add(mesgFragments);
            assertTrue(areErrorMessagesConsistent(expectedMsgList));
		} catch(Exception ex) {
		   ex.printStackTrace();
		   assertTrue(false);
		}
	}
	
	public void testAssert130() {
		String xmlfile = fDataDir+"/assertions/x_1.xml";
		String schemapath = fDataDir+"/assertions/x_1.xsd";		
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
	
	public void testAssert131() {
		String xmlfile = fDataDir+"/assertions/x_1.xml";
		String schemapath = fDataDir+"/assertions/x_2.xsd";			
		try {
		    Schema s = fSchemaFactory.newSchema(new StreamSource(schemapath));
            Validator v = s.newValidator();
		    v.setErrorHandler(this);
            v.validate(new StreamSource(xmlfile));
            assertTrue(failureList.size() == 1);
            // test expected error messages
            List expectedMsgList = new ArrayList();
            FailureMesgFragments mesgFragments = new FailureMesgFragments();
            mesgFragments.setMessageFragment("cvc-assertion: Assertion evaluation ('. instance of element(X11, xs:anyType)') for element 'X' on schema type '#AnonType_X' did not succeed.");
            expectedMsgList.add(mesgFragments);
            assertTrue(areErrorMessagesConsistent(expectedMsgList));
		} catch(Exception ex) {
		   ex.printStackTrace();
		   assertTrue(false);
		}
	}
	
	public void testAssert132() {
		String xmlfile = fDataDir+"/assertions/x_1.xml";
		String schemapath = fDataDir+"/assertions/x_3.xsd";			
		try {
		    Schema s = fSchemaFactory.newSchema(new StreamSource(schemapath));
            Validator v = s.newValidator();
		    v.setErrorHandler(this);
            v.validate(new StreamSource(xmlfile));
            // data(.) is xs:untypedAtomic, so only the first of the two assertions fails
            assertTrue(failureList.size() == 1);
            // test expected error messages
            List expectedMsgList = new ArrayList();
            FailureMesgFragments mesgFragments = new FailureMesgFragments();
            mesgFragments.setMessageFragment("cvc-assertion: Assertion evaluation ('data(.) instance of xs:string') for element 'X' on schema type '#AnonType_X' did not succeed.");
            expectedMsgList.add(mesgFragments);
            assertTrue(areErrorMessagesConsistent(expectedMsgList));
		} catch(Exception ex) {
		   ex.printStackTrace();
		   assertTrue(false);
		}
	}
	
	public void testAssert133() {
		// the test only tries to compile the schema
		String schemapath = fDataDir+"/xpath/xp1.xsd";			
		try {
			checkOnlyWarnings = true;
			fSchemaFactory.setErrorHandler(this);
		    Schema s = fSchemaFactory.newSchema(new StreamSource(schemapath));
		    fSchemaFactory.setErrorHandler(null);
            assertTrue(warningList.size() == 2);
            // test expected warning messages
            List expectedMsgList = new ArrayList();
            FailureMesgFragments mesgFragments = new FailureMesgFragments();
            mesgFragments.setMessageFragment("cvc-xpath.3.13.4.2b: An assert XPath expression such as ('/X') starting with / or // is not acceptable, on the schema type 'TYP1' (since an assert XPath tree is rooted at a parentless element).");
            expectedMsgList.add(mesgFragments);
            mesgFragments = new FailureMesgFragments();
            mesgFragments.setMessageFragment("cvc-xpath.3.13.4.2b: An assert XPath expression such as ('X[//Y]') starting with / or // is not acceptable, on the schema type 'TYP1' (since an assert XPath tree is rooted at a parentless element).");
            expectedMsgList.add(mesgFragments);
            assertTrue(areErrorMessagesConsistent(expectedMsgList));            
		} catch(Exception ex) {
		   ex.printStackTrace();
		   assertTrue(false);
		}
	}
	
	public void testAssert134() {
		String xmlfile = fDataDir+"/assertions/misc_xpath/x1_1.xml";
		String schemapath = fDataDir+"/assertions/misc_xpath/x1.xsd";		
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
	
	public void testAssert135() {
		String xmlfile = fDataDir+"/assertions/misc_xpath/x1_2.xml";
		String schemapath = fDataDir+"/assertions/misc_xpath/x1.xsd";		
		try {
		    Schema s = fSchemaFactory.newSchema(new StreamSource(schemapath));
            Validator v = s.newValidator();
		    v.setErrorHandler(this);
            v.validate(new StreamSource(xmlfile));
            assertTrue(failureList.size() == 1);
            // test expected error messages
            List expectedMsgList = new ArrayList();
            FailureMesgFragments mesgFragments = new FailureMesgFragments();
            mesgFragments.setMessageFragment("cvc-assertion: Assertion evaluation ('(@end - @start) = xs:dayTimeDuration('P1D')') for element 'temp' on schema type '#AnonType_temp' did not succeed");
            expectedMsgList.add(mesgFragments);
            assertTrue(areErrorMessagesConsistent(expectedMsgList));
		} catch(Exception ex) {
		   ex.printStackTrace();
		   assertTrue(false);
		}
	}
	
	public void testAssert136() {
		String xmlfile = fDataDir+"/assertions/misc_xpath/x1_3.xml";
		String schemapath = fDataDir+"/assertions/misc_xpath/x1.xsd";		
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
	
	public void testAssert137() {
		String xmlfile = fDataDir+"/assertions/valuecomparison/x1.xml";
		String schemapath = fDataDir+"/assertions/valuecomparison/x1.xsd";		
		try {
		    Schema s = fSchemaFactory.newSchema(new StreamSource(schemapath));
            Validator v = s.newValidator();
		    v.setErrorHandler(this);
            v.validate(new StreamSource(xmlfile));
            assertTrue(failureList.size() == 1);
            // test expected error messages
            List expectedMsgList = new ArrayList();
            FailureMesgFragments mesgFragments = new FailureMesgFragments();
            mesgFragments.setMessageFragment("Assertion evaluation ('deep-equal(item/substring-after(., 'a'), data(@attr))') for element 'list' on schema type '#AnonType_list' did not succeed");
            expectedMsgList.add(mesgFragments);
            assertTrue(areErrorMessagesConsistent(expectedMsgList));
		} catch(Exception ex) {
		   ex.printStackTrace();
		   assertTrue(false);
		}
	}
	
	public void testAssert138() {
		String xmlfile = fDataDir+"/assertions/valuecomparison/x2.xml";
		String schemapath = fDataDir+"/assertions/valuecomparison/x2.xsd";		
		try {
		    Schema s = fSchemaFactory.newSchema(new StreamSource(schemapath));
            Validator v = s.newValidator();
		    v.setErrorHandler(this);
            v.validate(new StreamSource(xmlfile));
            assertTrue(failureList.size() == 4);
            // test expected error messages
            List expectedMsgList = new ArrayList();
            FailureMesgFragments mesgFragments = new FailureMesgFragments();
            mesgFragments.setMessageFragment("Value '' is not facet-valid with respect to assertion '1 eq '1''. XPTY0004 : Value does not match a required type");
            expectedMsgList.add(mesgFragments);
            mesgFragments = new FailureMesgFragments();
            mesgFragments.setMessageFragment("Assertion evaluation ('1 eq '1'') for element 'emptydoc' on schema type '#AnonType_emptydoc' did not succeed. XPTY0004 : Value does not match a required type");
            expectedMsgList.add(mesgFragments);
            mesgFragments = new FailureMesgFragments();
            mesgFragments.setMessageFragment("Value '' is not facet-valid with respect to assertion ''1' eq 1'. XPTY0004 : Value does not match a required type");
            expectedMsgList.add(mesgFragments);
            mesgFragments = new FailureMesgFragments();
            mesgFragments.setMessageFragment("Assertion evaluation (''1' eq 1') for element 'emptydoc' on schema type '#AnonType_emptydoc' did not succeed. XPTY0004 : Value does not match a required type");
            expectedMsgList.add(mesgFragments);
            assertTrue(areErrorMessagesConsistent(expectedMsgList));
		} catch(Exception ex) {
		   ex.printStackTrace();
		   assertTrue(false);
		}
	}
	
	public void testAssert139() {
		String xmlfile = fDataDir+"/assertions/valuecomparison/x2.xml";
		String schemapath = fDataDir+"/assertions/valuecomparison/x3.xsd";		
		try {
		    Schema s = fSchemaFactory.newSchema(new StreamSource(schemapath));
            Validator v = s.newValidator();
		    v.setErrorHandler(this);
            v.validate(new StreamSource(xmlfile));
            assertTrue(failureList.size() == 2);
            // test expected error messages
            List expectedMsgList = new ArrayList();
            FailureMesgFragments mesgFragments = new FailureMesgFragments();
            mesgFragments.setMessageFragment("Value '' is not facet-valid with respect to assertion 'deep-equal((1, 2), ('1', '2'))'");
            expectedMsgList.add(mesgFragments);
            mesgFragments = new FailureMesgFragments();
            mesgFragments.setMessageFragment("Assertion evaluation ('deep-equal((1, 2), ('1', '2'))') for element 'emptydoc' on schema type '#AnonType_emptydoc' did not succeed");
            expectedMsgList.add(mesgFragments);
            assertTrue(areErrorMessagesConsistent(expectedMsgList));
		} catch(Exception ex) {
		   ex.printStackTrace();
		   assertTrue(false);
		}
	}
	
	public void testAssert140() {
		String xmlfile = fDataDir+"/xpath/fnindexof.xml";
		String schemapath = fDataDir+"/xpath/fnindexof.xsd";		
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
	
	public void testAssert141() {
		String xmlfile = fDataDir+"/xpath/fnindexof.xml";
		String schemapath = fDataDir+"/xpath/fnindexof.xsd";		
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
	
	public void testAssert142() {
		String xmlfile = fDataDir+"/xpath/typedvalue_1.xml";
		String schemapath = fDataDir+"/xpath/typedvalue_1.xsd";		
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
	
	public void testAssert143() {
		String xmlfile = fDataDir+"/assertions/castableas.xml";
		String schemapath = fDataDir+"/assertions/castableas.xsd";		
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
	
	public void testAssert144() {
		String xmlfile = fDataDir+"/xpath/fnindexof_1.xml";
		String schemapath = fDataDir+"/xpath/fnindexof_1.xsd";		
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
	
	public void testAssert145() {
		String xmlfile = fDataDir+"/xpath/fndistinctvalues.xml";
		String schemapath = fDataDir+"/xpath/fndistinctvalues.xsd";		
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
	
	public void testAssert146() {
		String xmlfile = fDataDir+"/xpath/floating_point.xml";
		String schemapath = fDataDir+"/xpath/floating_point.xsd";		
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
	
	public void testAssert147() {
		String xmlfile = fDataDir+"/assertions/list_union/listunion14_1.xml";
		String schemapath = fDataDir+"/assertions/list_union/listunion14_1.xsd";		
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
	
	public void testAssert148() {
		String xmlfile = fDataDir+"/assertions/list_union/listunion14_1.xml";
		String schemapath = fDataDir+"/assertions/list_union/listunion14_3.xsd";		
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
	
	public void testAssert149() {
		String xmlfile = fDataDir+"/assertions/list_union/listunion14_2.xml";
		String schemapath = fDataDir+"/assertions/list_union/listunion14_2.xsd";		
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
	
	public void testAssert150() {
		String xmlfile = fDataDir+"/assertions/list_union/listunion14_2.xml";
		String schemapath = fDataDir+"/assertions/list_union/listunion14_4.xsd";		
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
	
	public void testAssert151() {
		String xmlfile = fDataDir+"/assertions/list_union/listunion15_1.xml";
		String schemapath = fDataDir+"/assertions/list_union/listunion15_1.xsd";		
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

	public void testAssert152() {
		String xmlfile = fDataDir+"/assertions/list_union/listunion15_2.xml";
		String schemapath = fDataDir+"/assertions/list_union/listunion15_1.xsd";		
		try {
		    Schema s = fSchemaFactory.newSchema(new StreamSource(schemapath));
            Validator v = s.newValidator();
		    v.setErrorHandler(this);
            v.validate(new StreamSource(xmlfile));
            assertTrue(failureList.size() == 2);
            // test expected error messages
            List expectedMsgList = new ArrayList();
            FailureMesgFragments mesgFragments = new FailureMesgFragments();
            mesgFragments.setMessageFragment("Assertion evaluation ('data(X[1]/@val) instance of xs:date+') for element 'Z' on schema type '#AnonType_Z' did not succeed");
            expectedMsgList.add(mesgFragments);
            mesgFragments = new FailureMesgFragments();
            mesgFragments.setMessageFragment("Assertion evaluation ('count(data(X[1]/@val)) eq 3') for element 'Z' on schema type '#AnonType_Z' did not succeed");
            expectedMsgList.add(mesgFragments);
            assertTrue(areErrorMessagesConsistent(expectedMsgList));
		} catch(Exception ex) {
		   ex.printStackTrace();
		   assertTrue(false);
		}
	}
	
	public void testAssert153() {
		String xmlfile = fDataDir+"/assertions/list_union/listunion16.xml";
		String schemapath = fDataDir+"/assertions/list_union/listunion16.xsd";		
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
	
	public void testAssert154() {
		String xmlfile = fDataDir+"/assertions/list_union/listunion17.xml";
		String schemapath = fDataDir+"/assertions/list_union/listunion17.xsd";		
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
	
	public void testAssert155() {
		String xmlfile = fDataDir+"/assertions/list_union/listunion18_1.xml";
		String schemapath = fDataDir+"/assertions/list_union/listunion18.xsd";		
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
	
	public void testAssert156() {
		String xmlfile = fDataDir+"/assertions/list_union/listunion18_2.xml";
		String schemapath = fDataDir+"/assertions/list_union/listunion18.xsd";		
		try {
			Schema s = fSchemaFactory.newSchema(new StreamSource(schemapath));
            Validator v = s.newValidator();
		    v.setErrorHandler(this);
            v.validate(new StreamSource(xmlfile));
            assertTrue(failureList.size() == 3);
		} catch(Exception ex) {
		   ex.printStackTrace();
		   assertTrue(false);
		}
	}
	
	public void testAssert157() {
		String xmlfile = fDataDir+"/assertions/list_union/listunion19_1.xml";
		String schemapath = fDataDir+"/assertions/list_union/listunion19.xsd";		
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
	
	public void testAssert158() {
		String xmlfile = fDataDir+"/assertions/list_union/listunion19_2.xml";
		String schemapath = fDataDir+"/assertions/list_union/listunion19.xsd";		
		try {
			Schema s = fSchemaFactory.newSchema(new StreamSource(schemapath));
            Validator v = s.newValidator();
		    v.setErrorHandler(this);
            v.validate(new StreamSource(xmlfile));
            assertTrue(failureList.size() == 4);
		} catch(Exception ex) {
		   ex.printStackTrace();
		   assertTrue(false);
		}
	}
	
	public void testAssert159() {
		String xmlfile = fDataDir+"/assertions/regex_valid_1.xml";
		String schemapath = fDataDir+"/assertions/regex_1.xsd";		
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
	
	public void testAssert160() {
		String xmlfile = fDataDir+"/assertions/regex_invalid_1.xml";
		String schemapath = fDataDir+"/assertions/regex_1.xsd";		
		try {
			Schema s = fSchemaFactory.newSchema(new StreamSource(schemapath));
            Validator v = s.newValidator();
		    v.setErrorHandler(this);
            v.validate(new StreamSource(xmlfile));
            assertTrue(failureList.size() == 2);
		} catch(Exception ex) {
		   ex.printStackTrace();
		   assertTrue(false);
		}
	}
	
	public void testAssert161() {
		String xmlfile = fDataDir+"/assertions/regex_valid_1.xml";
		String schemapath = fDataDir+"/assertions/regex_2.xsd";		
		try {
			Schema s = fSchemaFactory.newSchema(new StreamSource(schemapath));
            Validator v = s.newValidator();
		    v.setErrorHandler(this);
            v.validate(new StreamSource(xmlfile));
            assertTrue(failureList.size() == 2);
		} catch(Exception ex) {
		   ex.printStackTrace();
		   assertTrue(false);
		}
	}
	
	public void testAssert162() {
		String xmlfile = fDataDir+"/assertions/regex_invalid_2.xml";
		String schemapath = fDataDir+"/assertions/regex_3.xsd";		
		try {
			Schema s = fSchemaFactory.newSchema(new StreamSource(schemapath));
            Validator v = s.newValidator();
		    v.setErrorHandler(this);
            v.validate(new StreamSource(xmlfile));
            assertTrue(failureList.size() == 5);
		} catch(Exception ex) {
		   ex.printStackTrace();
		   assertTrue(false);
		}
	}
	
	public void testAssert163() {
		String xmlfile = fDataDir+"/assertions/unicode/regex_valid_1.xml";
		String schemapath = fDataDir+"/assertions/unicode/regex_test_1.xsd";		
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
	
	// the values are written with the whitespace that their types ignore
	public void testAssert164() {
		String xmlfile = fDataDir+"/assertions/whitespace/test6_1.xml";
		String schemapath = fDataDir+"/assertions/whitespace/test6.xsd";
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
	
	public void testAssert165() {
		String xmlfile = fDataDir+"/assertions/whitespace/test6_2.xml";
		String schemapath = fDataDir+"/assertions/whitespace/test6.xsd";
		try {
			Schema s = fSchemaFactory.newSchema(new StreamSource(schemapath));
			Validator v = s.newValidator();
			v.setErrorHandler(this);
			v.validate(new StreamSource(xmlfile));
			assertTrue(failureList.size() == 7);
		} catch(Exception ex) {
		   ex.printStackTrace();
		   assertTrue(false);
		}
	}
	
	// unions with assertions on member types, as the content of complex types
	public void testAssert166() {
		String xmlfile = fDataDir+"/assertions/list_union/listunion20_1.xml";
		String schemapath = fDataDir+"/assertions/list_union/listunion20.xsd";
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
	
	public void testAssert167() {
		String xmlfile = fDataDir+"/assertions/list_union/listunion20_2.xml";
		String schemapath = fDataDir+"/assertions/list_union/listunion20.xsd";
		try {
			Schema s = fSchemaFactory.newSchema(new StreamSource(schemapath));
			Validator v = s.newValidator();
			v.setErrorHandler(this);
			v.validate(new StreamSource(xmlfile));
			List expectedMsgList = new ArrayList();
			String[] elements = {"a", "b", "c"};
			for (int i = 0; i < elements.length; i++) {
				FailureMesgFragments mesgFragments = new FailureMesgFragments();
				mesgFragments.setMessageFragment("cvc-complex-type.2.2");
				mesgFragments.setMessageFragment("Element '" + elements[i] + "'");
				expectedMsgList.add(mesgFragments);
			}
			assertTrue(failureList.size() == 9);
			assertTrue(areErrorMessagesConsistent(expectedMsgList));
		} catch(Exception ex) {
		   ex.printStackTrace();
		   assertTrue(false);
		}
	}
	
	// restrictions of unions with assertions on more member types
	public void testAssert168() {
		String xmlfile = fDataDir+"/assertions/list_union/listunion21_1.xml";
		String schemapath = fDataDir+"/assertions/list_union/listunion21.xsd";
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
	
	public void testAssert169() {
		String xmlfile = fDataDir+"/assertions/list_union/listunion21_2.xml";
		String schemapath = fDataDir+"/assertions/list_union/listunion21.xsd";
		try {
			Schema s = fSchemaFactory.newSchema(new StreamSource(schemapath));
			Validator v = s.newValidator();
			v.setErrorHandler(this);
			v.validate(new StreamSource(xmlfile));
			List expectedMsgList = new ArrayList();
			FailureMesgFragments mesgFragments;
			mesgFragments = new FailureMesgFragments();
			mesgFragments.setMessageFragment("cvc-assertions-valid-union-elem");
			mesgFragments.setMessageFragment("on element 'a'");
			expectedMsgList.add(mesgFragments);
			mesgFragments = new FailureMesgFragments();
			mesgFragments.setMessageFragment("cvc-assertion");
			mesgFragments.setMessageFragment("for element 'b'");
			expectedMsgList.add(mesgFragments);
			mesgFragments = new FailureMesgFragments();
			mesgFragments.setMessageFragment("cvc-assertions-valid-union-elem");
			mesgFragments.setMessageFragment("on element 'c'");
			expectedMsgList.add(mesgFragments);
			assertTrue(failureList.size() == 9);
			assertTrue(areErrorMessagesConsistent(expectedMsgList));
		} catch(Exception ex) {
		   ex.printStackTrace();
		   assertTrue(false);
		}
	}
	
	public void testAssert170() {
		String xmlfile = fDataDir+"/assertions/list_union/listunion21_3.xml";
		String schemapath = fDataDir+"/assertions/list_union/listunion21.xsd";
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
	
	public void testAssert171() {
		String xmlfile = fDataDir+"/assertions/list_union/listunion21_4.xml";
		String schemapath = fDataDir+"/assertions/list_union/listunion21.xsd";
		try {
			Schema s = fSchemaFactory.newSchema(new StreamSource(schemapath));
			Validator v = s.newValidator();
			v.setErrorHandler(this);
			v.validate(new StreamSource(xmlfile));
			List expectedMsgList = new ArrayList();
			FailureMesgFragments mesgFragments;
			mesgFragments = new FailureMesgFragments();
			mesgFragments.setMessageFragment("cvc-assertions-valid-union-attr");
			mesgFragments.setMessageFragment("on attribute 'd/@n'");
			expectedMsgList.add(mesgFragments);
			assertTrue(failureList.size() == 3);
			assertTrue(areErrorMessagesConsistent(expectedMsgList));
		} catch(Exception ex) {
		   ex.printStackTrace();
		   assertTrue(false);
		}
	}
	
	// lists of unions with assertions on member types, as the content of complex types
	public void testAssert172() {
		String xmlfile = fDataDir+"/assertions/list_union/listunion22_1.xml";
		String schemapath = fDataDir+"/assertions/list_union/listunion22.xsd";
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
	
	public void testAssert173() {
		String xmlfile = fDataDir+"/assertions/list_union/listunion22_2.xml";
		String schemapath = fDataDir+"/assertions/list_union/listunion22.xsd";
		try {
			Schema s = fSchemaFactory.newSchema(new StreamSource(schemapath));
			Validator v = s.newValidator();
			v.setErrorHandler(this);
			v.validate(new StreamSource(xmlfile));
			List expectedMsgList = new ArrayList();
			FailureMesgFragments mesgFragments = new FailureMesgFragments();
			mesgFragments.setMessageFragment("cvc-datatype-valid.4.1.4");
			mesgFragments.setMessageFragment("of element 'a'");
			mesgFragments.setMessageFragment("Value '20'");
			expectedMsgList.add(mesgFragments);
			mesgFragments = new FailureMesgFragments();
			mesgFragments.setMessageFragment("cvc-datatype-valid.4.1.4");
			mesgFragments.setMessageFragment("of element 'b'");
			mesgFragments.setMessageFragment("Value '30'");
			expectedMsgList.add(mesgFragments);
			assertTrue(failureList.size() == 2);
			assertTrue(areErrorMessagesConsistent(expectedMsgList));
		} catch(Exception ex) {
		   ex.printStackTrace();
		   assertTrue(false);
		}
	}
	
	// the type of the attribute is also the type of the content
	public void testAssert174() {
		String xmlfile = fDataDir+"/assertions/attributes/test_attr_shared1.xml";
		String schemapath = fDataDir+"/assertions/attributes/test_attr_shared.xsd";
		try {
			Schema s = fSchemaFactory.newSchema(new StreamSource(schemapath));
			Validator v = s.newValidator();
			v.setErrorHandler(this);
			v.validate(new StreamSource(xmlfile));
			List expectedMsgList = new ArrayList();
			FailureMesgFragments mesgFragments = new FailureMesgFragments();
			mesgFragments.setMessageFragment("for element 'e' on schema type 'ST1'");
			expectedMsgList.add(mesgFragments);
			assertTrue(failureList.size() == 2);
			assertTrue(areErrorMessagesConsistent(expectedMsgList));
		} catch(Exception ex) {
		   ex.printStackTrace();
		   assertTrue(false);
		}
	}
	
	// validating an attribute doesn't change the assertions of the schema
	public void testAssert175() {
		String schemapath = fDataDir+"/assertions/attributes/test_attr_shared.xsd";
		try {
			Schema s = fSchemaFactory.newSchema(new StreamSource(schemapath));
			Validator v = s.newValidator();
			v.setErrorHandler(new DefaultHandler());
			v.validate(new StreamSource(fDataDir+"/assertions/attributes/test_attr_shared1.xml"));
			v = s.newValidator();
			v.setErrorHandler(this);
			v.validate(new StreamSource(fDataDir+"/assertions/attributes/test_attr_shared2.xml"));
			List expectedMsgList = new ArrayList();
			FailureMesgFragments mesgFragments = new FailureMesgFragments();
			mesgFragments.setMessageFragment("for element 's' on schema type 'ST1'");
			expectedMsgList.add(mesgFragments);
			assertTrue(failureList.size() == 2);
			assertTrue(areErrorMessagesConsistent(expectedMsgList));
		} catch(Exception ex) {
		   ex.printStackTrace();
		   assertTrue(false);
		}
	}
	
	// lists of unions with assertions on member types, when there are other assertions
	public void testAssert176() {
		String xmlfile = fDataDir+"/assertions/list_union/listunion23_1.xml";
		String schemapath = fDataDir+"/assertions/list_union/listunion23.xsd";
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
	
	public void testAssert177() {
		String xmlfile = fDataDir+"/assertions/list_union/listunion23_2.xml";
		String schemapath = fDataDir+"/assertions/list_union/listunion23.xsd";
		try {
			Schema s = fSchemaFactory.newSchema(new StreamSource(schemapath));
			Validator v = s.newValidator();
			v.setErrorHandler(this);
			v.validate(new StreamSource(xmlfile));
			List expectedMsgList = new ArrayList();
			FailureMesgFragments mesgFragments;
			mesgFragments = new FailureMesgFragments();
			mesgFragments.setMessageFragment("cvc-datatype-valid.4.1.4");
			mesgFragments.setMessageFragment("of element 'a'");
			mesgFragments.setMessageFragment("Value '20'");
			expectedMsgList.add(mesgFragments);
			mesgFragments = new FailureMesgFragments();
			mesgFragments.setMessageFragment("cvc-datatype-valid.4.1.4");
			mesgFragments.setMessageFragment("of element 'b'");
			mesgFragments.setMessageFragment("Value '30'");
			expectedMsgList.add(mesgFragments);
			mesgFragments = new FailureMesgFragments();
			mesgFragments.setMessageFragment("cvc-datatype-valid.4.1.4");
			mesgFragments.setMessageFragment("of attribute 'n' on element 'c'");
			mesgFragments.setMessageFragment("Value '40'");
			expectedMsgList.add(mesgFragments);
			mesgFragments = new FailureMesgFragments();
			mesgFragments.setMessageFragment("cvc-datatype-valid.4.1.4");
			mesgFragments.setMessageFragment("of attribute 'n' on element 'd'");
			mesgFragments.setMessageFragment("Value '50'");
			expectedMsgList.add(mesgFragments);
			assertTrue(failureList.size() == 4);
			assertTrue(areErrorMessagesConsistent(expectedMsgList));
		} catch(Exception ex) {
		   ex.printStackTrace();
		   assertTrue(false);
		}
	}
	
	// a list of union without assertions, with an item that isn't valid
	public void testAssert178() {
		String xmlfile = fDataDir+"/assertions/list_union/listunion23_3.xml";
		String schemapath = fDataDir+"/assertions/list_union/listunion23.xsd";
		try {
			Schema s = fSchemaFactory.newSchema(new StreamSource(schemapath));
			Validator v = s.newValidator();
			v.setErrorHandler(this);
			v.validate(new StreamSource(xmlfile));
			List expectedMsgList = new ArrayList();
			FailureMesgFragments mesgFragments = new FailureMesgFragments();
			mesgFragments.setMessageFragment("cvc-attribute.3");
			expectedMsgList.add(mesgFragments);
			assertTrue(failureList.size() == 2);
			assertTrue(areErrorMessagesConsistent(expectedMsgList));
		} catch(Exception ex) {
		   ex.printStackTrace();
		   assertTrue(false);
		}
	}
	
	// a list of union with a QName member type, with prefixes declared in the instance
	public void testAssert179() {
		String xmlfile = fDataDir+"/assertions/list_union/listunion24.xml";
		String schemapath = fDataDir+"/assertions/list_union/listunion24.xsd";
		try {
			Schema s = fSchemaFactory.newSchema(new StreamSource(schemapath));
			Validator v = s.newValidator();
			v.setErrorHandler(this);
			v.validate(new StreamSource(xmlfile));
			List expectedMsgList = new ArrayList();
			FailureMesgFragments mesgFragments;
			mesgFragments = new FailureMesgFragments();
			mesgFragments.setMessageFragment("cvc-datatype-valid.4.1.4");
			mesgFragments.setMessageFragment("The value '1 p:bad' of element 'a'");
			expectedMsgList.add(mesgFragments);
			mesgFragments = new FailureMesgFragments();
			mesgFragments.setMessageFragment("cvc-datatype-valid.4.1.4");
			mesgFragments.setMessageFragment("The value 'p:bad 2' of attribute 'n' on element 'b'");
			expectedMsgList.add(mesgFragments);
			assertTrue(failureList.size() == 2);
			assertTrue(areErrorMessagesConsistent(expectedMsgList));
		} catch(Exception ex) {
		   ex.printStackTrace();
		   assertTrue(false);
		}
	}
	
	// unions with a QName member type, with prefixes declared in the instance
	public void testAssert180() {
		String xmlfile = fDataDir+"/assertions/list_union/listunion25_1.xml";
		String schemapath = fDataDir+"/assertions/list_union/listunion25.xsd";
		try {
			Schema s = fSchemaFactory.newSchema(new StreamSource(schemapath));
			Validator v = s.newValidator();
			v.setErrorHandler(this);
			v.validate(new StreamSource(xmlfile));
			assertNull(fErrSysId);
			assertNull(fFatErrSysId);
			assertTrue(failureList.size() == 0);
		} catch(Exception ex) {
		   ex.printStackTrace();
		   assertTrue(false);
		}
	}
	
	// unions with a QName member type, with prefixes not declared in the instance
	public void testAssert181() {
		String xmlfile = fDataDir+"/assertions/list_union/listunion25_2.xml";
		String schemapath = fDataDir+"/assertions/list_union/listunion25.xsd";
		try {
			Schema s = fSchemaFactory.newSchema(new StreamSource(schemapath));
			Validator v = s.newValidator();
			v.setErrorHandler(this);
			v.validate(new StreamSource(xmlfile));
			List expectedMsgList = new ArrayList();
			FailureMesgFragments mesgFragments;
			mesgFragments = new FailureMesgFragments();
			mesgFragments.setMessageFragment("cvc-assertion");
			mesgFragments.setMessageFragment("for element 'c'");
			expectedMsgList.add(mesgFragments);
			mesgFragments = new FailureMesgFragments();
			mesgFragments.setMessageFragment("cvc-assertion");
			mesgFragments.setMessageFragment("for element 'd'");
			expectedMsgList.add(mesgFragments);
			mesgFragments = new FailureMesgFragments();
			mesgFragments.setMessageFragment("cvc-assertion");
			mesgFragments.setMessageFragment("for element 'e'");
			expectedMsgList.add(mesgFragments);
			assertTrue(failureList.size() == 6);
			assertTrue(areErrorMessagesConsistent(expectedMsgList));
		} catch(Exception ex) {
		   ex.printStackTrace();
		   assertTrue(false);
		}
	}
	
	// enumerations with QName values of unions and lists of unions, with prefixes declared in the schema
	public void testAssert182() {
		String xmlfile = fDataDir+"/assertions/list_union/listunion26_1.xml";
		String schemapath = fDataDir+"/assertions/list_union/listunion26.xsd";
		try {
			Schema s = fSchemaFactory.newSchema(new StreamSource(schemapath));
			Validator v = s.newValidator();
			v.setErrorHandler(this);
			v.validate(new StreamSource(xmlfile));
			assertNull(fErrSysId);
			assertNull(fFatErrSysId);
			assertTrue(failureList.size() == 0);
		} catch(Exception ex) {
		   ex.printStackTrace();
		   assertTrue(false);
		}
	}
	
	// enumerations with QName values of unions and lists of unions, with other namespaces in the instance
	public void testAssert183() {
		String xmlfile = fDataDir+"/assertions/list_union/listunion26_2.xml";
		String schemapath = fDataDir+"/assertions/list_union/listunion26.xsd";
		try {
			Schema s = fSchemaFactory.newSchema(new StreamSource(schemapath));
			Validator v = s.newValidator();
			v.setErrorHandler(this);
			v.validate(new StreamSource(xmlfile));
			List expectedMsgList = new ArrayList();
			FailureMesgFragments mesgFragments;
			mesgFragments = new FailureMesgFragments();
			mesgFragments.setMessageFragment("cvc-enumeration-valid");
			mesgFragments.setMessageFragment("Value 'q:x'");
			expectedMsgList.add(mesgFragments);
			mesgFragments = new FailureMesgFragments();
			mesgFragments.setMessageFragment("cvc-enumeration-valid");
			mesgFragments.setMessageFragment("Value 'q:x 1'");
			expectedMsgList.add(mesgFragments);
			assertTrue(failureList.size() == 4);
			assertTrue(areErrorMessagesConsistent(expectedMsgList));
		} catch(Exception ex) {
		   ex.printStackTrace();
		   assertTrue(false);
		}
	}
	
	// QName values with prefixes of the instance that are bound to the namespace of the schema
	public void testAssert184() {
		String xmlfile = fDataDir+"/assertions/namespace/ns8_1.xml";
		String schemapath = fDataDir+"/assertions/namespace/ns8.xsd";
		try {
			Schema s = fSchemaFactory.newSchema(new StreamSource(schemapath));
			Validator v = s.newValidator();
			v.setErrorHandler(this);
			v.validate(new StreamSource(xmlfile));
			assertNull(fErrSysId);
			assertNull(fFatErrSysId);
			assertTrue(failureList.size() == 0);
		} catch(Exception ex) {
		   ex.printStackTrace();
		   assertTrue(false);
		}
	}
	
	// QName values with the prefix of the schema, bound to another namespace in the instance
	public void testAssert185() {
		String xmlfile = fDataDir+"/assertions/namespace/ns8_2.xml";
		String schemapath = fDataDir+"/assertions/namespace/ns8.xsd";
		try {
			Schema s = fSchemaFactory.newSchema(new StreamSource(schemapath));
			Validator v = s.newValidator();
			v.setErrorHandler(this);
			v.validate(new StreamSource(xmlfile));
			List expectedMsgList = new ArrayList();
			FailureMesgFragments mesgFragments;
			mesgFragments = new FailureMesgFragments();
			mesgFragments.setMessageFragment("cvc-assertion");
			mesgFragments.setMessageFragment("for element 'a'");
			expectedMsgList.add(mesgFragments);
			mesgFragments = new FailureMesgFragments();
			mesgFragments.setMessageFragment("cvc-assertion");
			mesgFragments.setMessageFragment("for element 'b (attribute => n)'");
			expectedMsgList.add(mesgFragments);
			mesgFragments = new FailureMesgFragments();
			mesgFragments.setMessageFragment("cvc-assertion");
			mesgFragments.setMessageFragment("for element 'c'");
			expectedMsgList.add(mesgFragments);
			mesgFragments = new FailureMesgFragments();
			mesgFragments.setMessageFragment("cvc-assertion");
			mesgFragments.setMessageFragment("for element 'd'");
			expectedMsgList.add(mesgFragments);
			mesgFragments = new FailureMesgFragments();
			mesgFragments.setMessageFragment("cvc-assertion");
			mesgFragments.setMessageFragment("for element 'e'");
			expectedMsgList.add(mesgFragments);
			assertTrue(failureList.size() == 11);
			assertTrue(areErrorMessagesConsistent(expectedMsgList));
		} catch(Exception ex) {
		   ex.printStackTrace();
		   assertTrue(false);
		}
	}
	
	// QName values read from the nodes, with prefixes of the instance that are bound to the namespace of the schema
	public void testAssert186() {
		String xmlfile = fDataDir+"/assertions/namespace/ns9_1.xml";
		String schemapath = fDataDir+"/assertions/namespace/ns9.xsd";
		try {
			Schema s = fSchemaFactory.newSchema(new StreamSource(schemapath));
			Validator v = s.newValidator();
			v.setErrorHandler(this);
			v.validate(new StreamSource(xmlfile));
			assertNull(fErrSysId);
			assertNull(fFatErrSysId);
			assertTrue(failureList.size() == 0);
		} catch(Exception ex) {
		   ex.printStackTrace();
		   assertTrue(false);
		}
	}
	
	// QName values read from the nodes, with the prefix of the schema bound to another namespace in the instance
	public void testAssert187() {
		String xmlfile = fDataDir+"/assertions/namespace/ns9_2.xml";
		String schemapath = fDataDir+"/assertions/namespace/ns9.xsd";
		try {
			Schema s = fSchemaFactory.newSchema(new StreamSource(schemapath));
			Validator v = s.newValidator();
			v.setErrorHandler(this);
			v.validate(new StreamSource(xmlfile));
			List expectedMsgList = new ArrayList();
			FailureMesgFragments mesgFragments;
			mesgFragments = new FailureMesgFragments();
			mesgFragments.setMessageFragment("cvc-assertion");
			mesgFragments.setMessageFragment("for element 'a'");
			expectedMsgList.add(mesgFragments);
			mesgFragments = new FailureMesgFragments();
			mesgFragments.setMessageFragment("cvc-assertion");
			mesgFragments.setMessageFragment("for element 'b'");
			expectedMsgList.add(mesgFragments);
			mesgFragments = new FailureMesgFragments();
			mesgFragments.setMessageFragment("cvc-assertion");
			mesgFragments.setMessageFragment("for element 'c'");
			expectedMsgList.add(mesgFragments);
			mesgFragments = new FailureMesgFragments();
			mesgFragments.setMessageFragment("cvc-assertion");
			mesgFragments.setMessageFragment("for element 'd'");
			expectedMsgList.add(mesgFragments);
			mesgFragments = new FailureMesgFragments();
			mesgFragments.setMessageFragment("cvc-assertion");
			mesgFragments.setMessageFragment("for element 'e'");
			expectedMsgList.add(mesgFragments);
			assertTrue(failureList.size() == 5);
			assertTrue(areErrorMessagesConsistent(expectedMsgList));
		} catch(Exception ex) {
		   ex.printStackTrace();
		   assertTrue(false);
		}
	}
	
	// cvc-assertions-valid tells the name of the attribute with an argument that isn't in its message
	public void testAssert188() throws Exception {
		String xmlfile = fDataDir+"/assertions/attributes/test_attr_name.xml";
		String schemapath = fDataDir+"/assertions/attributes/test_attr_name.xsd";
		final Map attrNames = new HashMap();
		SAXParserFactory factory = new SAXParserFactoryImpl();
		factory.setNamespaceAware(true);
		factory.setSchema(fSchemaFactory.newSchema(new StreamSource(schemapath)));
		XMLReader reader = factory.newSAXParser().getXMLReader();
		reader.setProperty("http://apache.org/xml/properties/internal/error-reporter", new XMLErrorReporter() {
			public String reportError(XMLLocator location, String domain, String key, Object[] arguments, short severity, Exception exception) throws XNIException {
				if ("cvc-assertions-valid".equals(key)) {
					attrNames.put(arguments[0], arguments[3]);
				}
				return null;
			}
		});
		reader.parse(xmlfile);
		assertEquals(2, attrNames.size());
		assertEquals("a", attrNames.get("attribute"));
		assertTrue(attrNames.containsKey("element"));
		assertNull(attrNames.get("element"));
	}
	
	// the errors of the assertions tell whose value is invalid with two arguments that aren't in their message
	public void testAssert189() throws Exception {
		String xmlfile = fDataDir+"/assertions/attributes/test_attr_owner.xml";
		String schemapath = fDataDir+"/assertions/attributes/test_attr_owner.xsd";
		final List owners = new ArrayList();
		SAXParserFactory factory = new SAXParserFactoryImpl();
		factory.setNamespaceAware(true);
		factory.setSchema(fSchemaFactory.newSchema(new StreamSource(schemapath)));
		XMLReader reader = factory.newSAXParser().getXMLReader();
		reader.setProperty("http://apache.org/xml/properties/internal/error-reporter", new XMLErrorReporter() {
			public String reportError(XMLLocator location, String domain, String key, Object[] arguments, short severity, Exception exception) throws XNIException {
				if ("cvc-attribute.3".equals(key)) {
					owners.add(key + " " + arguments[0] + "/@" + arguments[1]);
				}
				else if (arguments.length > 1 && arguments[arguments.length - 2] instanceof QName) {
					QName element = (QName) arguments[arguments.length - 2];
					QName attribute = (QName) arguments[arguments.length - 1];
					owners.add(key + " " + element.rawname + (attribute != null ? "/@" + attribute.rawname : ""));
				}
				return null;
			}
		});
		reader.parse(xmlfile);
		assertEquals(Arrays.asList(new String[] {
			"cvc-assertions-valid atomic/@a",
			"cvc-assertion atomic/@a",
			"cvc-assertions-valid atomic/@q:a",
			"cvc-assertion atomic/@q:a",
			"cvc-assertions-valid atomic",
			"cvc-assertion atomic",
			"cvc-assertion-failure-mesg message/@a",
			"cvc-assertion-failure-mesg message",
			"cvc-assertions-valid list/@a",
			"cvc-assertion list/@a",
			"cvc-assertions-valid list",
			"cvc-assertion list",
			"cvc-assertions-valid restrictedList/@a",
			"cvc-assertion restrictedList/@a",
			"cvc-assertions-valid-union-attr union/@a",
			"cvc-datatype-valid.1.2.3 union/@a",
			"cvc-attribute.3 union/@a",
			"cvc-assertions-valid-union-attr union/@q:u",
			"cvc-datatype-valid.1.2.3 union/@q:u",
			"cvc-attribute.3 union/@q:u",
			"cvc-assertions-valid-union-elem union",
			"cvc-datatype-valid.1.2.3 union",
			"cvc-datatype-valid_attr.4.1.4 listOfUnion/@a",
			"cvc-datatype-valid.4.1.4 listOfUnion",
		}), owners);
	}

	// the assertions of the items of a restricted list aren't evaluated on the whole list
	public void testAssert190() {
		String xmlfile = fDataDir+"/assertions/list_union/restricted_list_valid.xml";
		String schemapath = fDataDir+"/assertions/list_union/restricted_list.xsd";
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

	// every invalid item of a restricted list is reported once
	public void testAssert191() throws Exception {
		String xmlfile = fDataDir+"/assertions/list_union/restricted_list_invalid.xml";
		String schemapath = fDataDir+"/assertions/list_union/restricted_list.xsd";
		final List errors = new ArrayList();
		SAXParserFactory factory = new SAXParserFactoryImpl();
		factory.setNamespaceAware(true);
		factory.setSchema(fSchemaFactory.newSchema(new StreamSource(schemapath)));
		XMLReader reader = factory.newSAXParser().getXMLReader();
		reader.setProperty("http://apache.org/xml/properties/internal/error-reporter", new XMLErrorReporter() {
			public String reportError(XMLLocator location, String domain, String key, Object[] arguments, short severity, Exception exception) throws XNIException {
				if ("cvc-assertions-valid".equals(key)) {
					QName element = (QName) arguments[arguments.length - 2];
					QName attribute = (QName) arguments[arguments.length - 1];
					errors.add(arguments[0] + " " + element.rawname + (attribute != null ? "/@" + attribute.rawname : "") + " " + arguments[2]);
				}
				else if (!"cvc-assertion".equals(key)) {
					errors.add(key);
				}
				return null;
			}
		});
		reader.parse(xmlfile);
		assertEquals(Arrays.asList(new String[] {
			"31 simple ",
			"33 complex/@a ",
			"35 complex ",
			"37 restricted ",
			"39 fewSimple ",
			"41 fewComplex/@a ",
			"43 fewComplex ",
		}), errors);
	}

	// every assertion is evaluated with its own namespaces, also when checking the enumerations of a schema
	public void testAssert192() {
		String xmlfile = fDataDir+"/assertions/xpath_context/context_valid.xml";
		String schemapath = fDataDir+"/assertions/xpath_context/context.xsd";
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

	// a value that isn't valid for its type doesn't stop the validation
	public void testAssert193() throws Exception {
		String xmlfile = fDataDir+"/assertions/xpath_context/context_invalid.xml";
		String schemapath = fDataDir+"/assertions/xpath_context/context.xsd";
		Schema s = fSchemaFactory.newSchema(new StreamSource(schemapath));
		Validator v = s.newValidator();
		v.setErrorHandler(this);
		v.validate(new StreamSource(xmlfile));
		assertNull(fFatErrSysId);
		List expectedMsgList = new ArrayList();
		FailureMesgFragments mesgFragments = new FailureMesgFragments();
		mesgFragments.setMessageFragment("cvc-datatype-valid.1.2.1: 'four' is not a valid value for 'integer'");
		expectedMsgList.add(mesgFragments);
		mesgFragments = new FailureMesgFragments();
		mesgFragments.setMessageFragment("cvc-datatype-valid.1.2.1: 'three' is not a valid value for 'integer'");
		expectedMsgList.add(mesgFragments);
		assertTrue(areErrorMessagesConsistent(expectedMsgList));
	}

	// the assertions of a member type of a union are for the values of that type only
	public void testAssert194() throws Exception {
		Schema s = fSchemaFactory.newSchema(new StreamSource(fDataDir+"/assertions/list_union/union_member.xsd"));
		assertEquals(new ArrayList(), getErrorKeys(s, fDataDir+"/assertions/list_union/union_member_valid.xml"));
		assertEquals(Arrays.asList(new String[] {
			"cvc-assertions-valid-union-attr", "cvc-datatype-valid.1.2.3", "cvc-attribute.3",
			"cvc-assertions-valid-union-elem", "cvc-datatype-valid.1.2.3", "cvc-type.3.1.3",
			"cvc-assertions-valid-union-elem", "cvc-datatype-valid.1.2.3", "cvc-type.3.1.3",
			"cvc-assertions-valid-union-elem", "cvc-datatype-valid.1.2.3", "cvc-type.3.1.3",
		}), getErrorKeys(s, fDataDir+"/assertions/list_union/union_member_invalid.xml"));
	}

	private List getErrorKeys(Schema schema, String xmlfile) throws Exception {
		final List keys = new ArrayList();
		SAXParserFactory factory = new SAXParserFactoryImpl();
		factory.setNamespaceAware(true);
		factory.setSchema(schema);
		XMLReader reader = factory.newSAXParser().getXMLReader();
		reader.setProperty("http://apache.org/xml/properties/internal/error-reporter", new XMLErrorReporter() {
			public String reportError(XMLLocator location, String domain, String key, Object[] arguments, short severity, Exception exception) throws XNIException {
				keys.add(key);
				return null;
			}
		});
		reader.parse(xmlfile);
		return keys;
	}

}
