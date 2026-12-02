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
import java.util.List;

import javax.xml.transform.stream.StreamSource;
import javax.xml.validation.Schema;
import javax.xml.validation.Validator;

/**
 * @xerces.internal
 * 
 * @author: Mukul Gandhi IBM
 * @version $Id: TypeAlternativeTests.java 1869720 2019-11-13 05:42:47Z mukulg $
 */
public class TypeAlternativeTests extends XercesAbstractTestCase {

	public TypeAlternativeTests(String name) {
		super(name);		
	}
	
	public void testCTA1() {
		String xmlfile = fDataDir+"/type-alternatives/test15.xml";
		String schemapath = fDataDir+"/type-alternatives/test15.xsd";		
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
	
	public void testCTA2() {
		String xmlfile = fDataDir+"/type-alternatives/test16.xml";
		String schemapath = fDataDir+"/type-alternatives/test16.xsd";		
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
	
	public void testCTA3() {
		String xmlfile = fDataDir+"/type-alternatives/test17.xml";
		String schemapath = fDataDir+"/type-alternatives/test17.xsd";		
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
	
	public void testCTA4() {
		String xmlfile = fDataDir+"/type-alternatives/test18.xml";
		String schemapath = fDataDir+"/type-alternatives/test18.xsd";		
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
	
	public void testCTA5() {
		String xmlfile = fDataDir+"/type-alternatives/test19.xml";
		String schemapath = fDataDir+"/type-alternatives/test19.xsd";		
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
	
	public void testCTA6() {
		String xmlfile = fDataDir+"/type-alternatives/test20.xml";
		String schemapath = fDataDir+"/type-alternatives/test20.xsd";		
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
	
	public void testCTA7() {
		String xmlfile = fDataDir+"/roger/type-alternatives/beverage/beverage.xml";
		String schemapath = fDataDir+"/roger/type-alternatives/beverage/beverage.xsd";		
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
	
	public void testCTA8() {
		String xmlfile = fDataDir+"/roger/type-alternatives/meeting/meeting.xml";
		String schemapath = fDataDir+"/roger/type-alternatives/meeting/meeting.xsd";		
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
	
	public void testCTA9() {
		String xmlfile = fDataDir+"/roger/type-alternatives/publication/publication.xml";
		String schemapath = fDataDir+"/roger/type-alternatives/publication/publication_v1.xsd";		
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
		
	public void testCTA10() {
		String xmlfile = fDataDir+"/roger/type-alternatives/publication/publication.xml";
		String schemapath = fDataDir+"/roger/type-alternatives/publication/publication_v5.xsd";		
		try {
		    Schema s = fSchemaFactory.newSchema(new StreamSource(schemapath));
            Validator v = s.newValidator();
		    v.setErrorHandler(this);
            v.validate(new StreamSource(xmlfile));
            assertTrue(fErrSysId != null || fFatErrSysId != null);
		} catch(Exception ex) {
		   ex.printStackTrace();
		   assertTrue(false);
		}
	}
	
	public void testCTA11() {
		String xmlfile = fDataDir+"/roger/type-alternatives/holiday.xml";
		String schemapath = fDataDir+"/roger/type-alternatives/holiday.xsd";		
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
	
	public void testCTA12() {
		String xmlfile = fDataDir+"/type-alternatives/test24.xml";
		String schemapath = fDataDir+"/type-alternatives/test24.xsd";		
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
	
	public void testCTA13() {
		String xmlfile = fDataDir+"/type-alternatives/test25.xml";
		String schemapath = fDataDir+"/type-alternatives/test25.xsd";		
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
	
	public void testCTA14() {
		// the test only tries to compile the schema
		String schemapath = fDataDir+"/xpath/xp2.xsd";			
		try {
			checkOnlyWarnings = true;
			fSchemaFactory.setErrorHandler(this);
		    Schema s = fSchemaFactory.newSchema(new StreamSource(schemapath));
		    fSchemaFactory.setErrorHandler(null);
            assertTrue(warningList.size() == 1);
            // test expected warning messages
            List expectedMsgList = new ArrayList();
            FailureMesgFragments mesgFragments = new FailureMesgFragments();
            mesgFragments.setMessageFragment("c-cta-xpath-b: The CTA XPath expression such as ('/E1') starting with / or // is not acceptable, while in 'cta-full' mode (since a CTA XPath tree is rooted at a parentless element).");
            expectedMsgList.add(mesgFragments);
            assertTrue(areErrorMessagesConsistent(expectedMsgList));
		} catch(Exception ex) {
		   ex.printStackTrace();
		   assertTrue(false);
		}
	}

	// chains of "or" and of "and" are in the XPath subset that every processor must support
	public void testCTA15() throws Exception {
		assertIntegerTypeSelected(false, "test26", 7);
	}

	public void testCTA16() throws Exception {
		assertIntegerTypeSelected(true, "test26", 7);
	}

	// so is the "not" function, also without a prefix
	public void testCTA17() throws Exception {
		assertIntegerTypeSelected(false, "test27", 3);
	}

	public void testCTA18() throws Exception {
		assertIntegerTypeSelected(true, "test27", 3);
	}

	// a comparison with a missing attribute is false, it doesn't make the whole test false
	public void testCTA19() throws Exception {
		assertIntegerTypeSelected(false, "test28", 6);
	}

	public void testCTA20() throws Exception {
		assertIntegerTypeSelected(true, "test28", 6);
	}

	// an attribute with an empty value is present
	public void testCTA21() throws Exception {
		assertIntegerTypeSelected(false, "test29", 5);
	}

	public void testCTA22() throws Exception {
		assertIntegerTypeSelected(true, "test29", 5);
	}

	// a constructor function can be the second operand of a comparison
	public void testCTA23() throws Exception {
		assertIntegerTypeSelected(false, "test30", 3);
	}

	public void testCTA24() throws Exception {
		assertIntegerTypeSelected(true, "test30", 3);
	}

	// the empty string is a valid literal
	public void testCTA25() throws Exception {
		assertIntegerTypeSelected(false, "test31", 4);
	}

	public void testCTA26() throws Exception {
		assertIntegerTypeSelected(true, "test31", 4);
	}

	// inside a string literal a doubled delimiter stands for a single one
	public void testCTA27() throws Exception {
		assertIntegerTypeSelected(false, "test32", 3);
	}

	public void testCTA28() throws Exception {
		assertIntegerTypeSelected(true, "test32", 3);
	}

	// a number used as a boolean is false when it is zero or NaN
	public void testCTA29() throws Exception {
		assertIntegerTypeSelected(false, "test33", 5);
	}

	public void testCTA30() throws Exception {
		assertIntegerTypeSelected(true, "test33", 5);
	}

	// a value like a date can't be used as a boolean: it's an error, so the test is false
	public void testCTA31() throws Exception {
		assertIntegerTypeSelected(false, "test34", 2);
	}

	public void testCTA32() throws Exception {
		assertIntegerTypeSelected(true, "test34", 2);
	}

	// strings and booleans can be compared with <, <=, > and >=
	public void testCTA33() throws Exception {
		assertIntegerTypeSelected(false, "test35", 8);
	}

	public void testCTA34() throws Exception {
		assertIntegerTypeSelected(true, "test35", 8);
	}

	// NaN is different from every value, itself included, and it has no order
	public void testCTA35() throws Exception {
		assertIntegerTypeSelected(false, "test36", 5);
	}

	public void testCTA36() throws Exception {
		assertIntegerTypeSelected(true, "test36", 5);
	}

	// anyURI and the types derived from string can be compared with strings
	public void testCTA37() throws Exception {
		assertIntegerTypeSelected(false, "test37", 4);
	}

	public void testCTA38() throws Exception {
		assertIntegerTypeSelected(true, "test37", 4);
	}

	// a numeric literal is cast as a number, not as its text
	public void testCTA39() throws Exception {
		assertIntegerTypeSelected(false, "test38", 4);
	}

	public void testCTA40() throws Exception {
		assertIntegerTypeSelected(true, "test38", 4);
	}

	// integers and decimals are compared exactly, not as doubles
	public void testCTA41() throws Exception {
		assertIntegerTypeSelected(false, "test39", 4);
	}

	public void testCTA42() throws Exception {
		assertIntegerTypeSelected(true, "test39", 4);
	}

	// a float becomes a double with the same value, and a decimal compared with a float becomes a float
	public void testCTA43() throws Exception {
		assertIntegerTypeSelected(false, "test40", 4);
	}

	public void testCTA44() throws Exception {
		assertIntegerTypeSelected(true, "test40", 4);
	}

	// the text of a duration value is not always valid for the type of the value
	public void testCTA45() throws Exception {
		assertIntegerTypeSelected(false, "test41", 4);
	}

	public void testCTA46() throws Exception {
		assertIntegerTypeSelected(true, "test41", 4);
	}

	// two different types, one derived from the other or both from a third
	public void testCTA47() throws Exception {
		assertIntegerTypeSelected(false, "test42", 4);
	}

	public void testCTA48() throws Exception {
		assertIntegerTypeSelected(true, "test42", 4);
	}

	// an order comparison of types that have no order in XPath is an error
	public void testCTA49() throws Exception {
		assertIntegerTypeSelected(false, "test43", 4);
	}

	public void testCTA50() throws Exception {
		assertIntegerTypeSelected(true, "test43", 4);
	}

	// a date or a time without a timezone is in the implicit timezone, which is UTC
	public void testCTA51() throws Exception {
		assertIntegerTypeSelected(false, "test44", 6);
	}

	public void testCTA52() throws Exception {
		assertIntegerTypeSelected(true, "test44", 6);
	}

	// a timezone can move a time to another day
	public void testCTA53() throws Exception {
		assertIntegerTypeSelected(false, "test45", 4);
	}

	public void testCTA54() throws Exception {
		assertIntegerTypeSelected(true, "test45", 4);
	}

	private void assertIntegerTypeSelected(boolean fullXPath, String test, int elements) throws Exception {
		fSchemaFactory.setFeature(CTA_FULL_XPATH, fullXPath);
		Schema s = fSchemaFactory.newSchema(new StreamSource(fDataDir+"/type-alternatives/"+test+".xsd"));
		Validator v = s.newValidator();
		v.setErrorHandler(this);
		v.validate(new StreamSource(fDataDir+"/type-alternatives/"+test+"_1.xml"));
		assertEquals(0, failureList.size());
		v.validate(new StreamSource(fDataDir+"/type-alternatives/"+test+"_2.xml"));
		int invalidValues = 0;
		for (int i = 0; i < failureList.size(); i++) {
			if (((Error) failureList.get(i)).getFailureMessage().startsWith("cvc-datatype-valid.1.2.1:")) {
				invalidValues++;
			}
		}
		// every X element of the second document selects the integer type
		assertEquals(elements, invalidValues);
	}

}
