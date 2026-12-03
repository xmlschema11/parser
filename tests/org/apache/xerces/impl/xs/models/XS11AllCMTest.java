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

package org.apache.xerces.impl.xs.models;

import java.util.Arrays;
import java.util.Collections;

import junit.framework.TestCase;

import org.apache.xerces.impl.xs.SchemaSymbols;
import org.apache.xerces.impl.xs.SubstitutionGroupHandler;
import org.apache.xerces.impl.xs.XSElementDecl;
import org.apache.xerces.impl.xs.XSParticleDecl;
import org.apache.xerces.xni.QName;

/**
 * Tests the particles that an all group of XML Schema 1.1 accepts after some
 * elements have been seen.
 */
public class XS11AllCMTest extends TestCase {

    public void testWhatCanGoHereKeepsUnboundedElements() {
        XSElementDecl unbounded = element("unbounded");
        XSElementDecl twice = element("twice");
        XS11AllCM cm = new XS11AllCM(false, 2, new XSParticleDecl[] {
                particle(unbounded, SchemaSymbols.OCCURRENCE_UNBOUNDED), particle(twice, 2) }, null);
        SubstitutionGroupHandler handler = new SubstitutionGroupHandler(null);
        int[] state = cm.startContentModel();

        for (int i = 0; i < 3; i++) {
            assertSame(unbounded, cm.oneTransition(qname("unbounded"), state, handler, null));
        }
        assertSame(twice, cm.oneTransition(qname("twice"), state, handler, null));
        assertEquals(Arrays.asList(unbounded, twice), cm.whatCanGoHere(state));

        assertSame(twice, cm.oneTransition(qname("twice"), state, handler, null));
        assertEquals(Collections.singletonList(unbounded), cm.whatCanGoHere(state));
    }

    private static XSElementDecl element(String name) {
        XSElementDecl element = new XSElementDecl();
        element.fName = name;
        return element;
    }

    private static XSParticleDecl particle(XSElementDecl element, int maxOccurs) {
        XSParticleDecl particle = new XSParticleDecl();
        particle.fType = XSParticleDecl.PARTICLE_ELEMENT;
        particle.fValue = element;
        particle.fMaxOccurs = maxOccurs;
        return particle;
    }

    private static QName qname(String localpart) {
        return new QName(null, localpart, localpart, null);
    }
}
