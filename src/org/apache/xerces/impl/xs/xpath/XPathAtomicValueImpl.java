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

package org.apache.xerces.impl.xs.xpath;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.List;

import javax.xml.XMLConstants;

import org.apache.xerces.xni.NamespaceContext;
import org.apache.xerces.xs.XSSimpleTypeDefinition;
import org.apache.xerces.xs.xpath.XPathAtomicValue;

/**
 * An atomic value of the XPath variable <code>$value</code>.
 * 
 * @xerces.internal
 */
public final class XPathAtomicValueImpl implements XPathAtomicValue {

    private final String fLexicalValue;
    private final XSSimpleTypeDefinition fTypeDefinition;
    private final javax.xml.namespace.NamespaceContext fNamespaceContext;

    /**
     * @param namespaceContext the namespaces in scope where the value is written, or null when they aren't known
     */
    public XPathAtomicValueImpl(String lexicalValue, XSSimpleTypeDefinition typeDefinition, NamespaceContext namespaceContext) {
        fLexicalValue = lexicalValue;
        fTypeDefinition = typeDefinition;
        fNamespaceContext = namespaceContext != null ? new JAXPNamespaceContext(namespaceContext) : null;
    }

    public String getLexicalValue() {
        return fLexicalValue;
    }

    public XSSimpleTypeDefinition getTypeDefinition() {
        return fTypeDefinition;
    }

    public javax.xml.namespace.NamespaceContext getNamespaceContext() {
        return fNamespaceContext;
    }

    private static final class JAXPNamespaceContext implements javax.xml.namespace.NamespaceContext {

        private final NamespaceContext fNamespaceContext;

        JAXPNamespaceContext(NamespaceContext namespaceContext) {
            fNamespaceContext = namespaceContext;
        }

        public String getNamespaceURI(String prefix) {
            if (prefix == null) {
                throw new IllegalArgumentException();
            }
            if (XMLConstants.XML_NS_PREFIX.equals(prefix)) {
                return XMLConstants.XML_NS_URI;
            }
            if (XMLConstants.XMLNS_ATTRIBUTE.equals(prefix)) {
                return XMLConstants.XMLNS_ATTRIBUTE_NS_URI;
            }
            // the XNI namespace contexts compare the prefixes by reference
            String uri = fNamespaceContext.getURI(prefix.intern());
            return uri != null ? uri : XMLConstants.NULL_NS_URI;
        }

        public String getPrefix(String namespaceURI) {
            Iterator prefixes = getPrefixes(namespaceURI);
            return prefixes.hasNext() ? (String) prefixes.next() : null;
        }

        public Iterator getPrefixes(String namespaceURI) {
            if (namespaceURI == null) {
                throw new IllegalArgumentException();
            }
            // the XNI namespace contexts don't list the two reserved prefixes
            if (XMLConstants.XML_NS_URI.equals(namespaceURI)) {
                return Collections.singletonList(XMLConstants.XML_NS_PREFIX).iterator();
            }
            if (XMLConstants.XMLNS_ATTRIBUTE_NS_URI.equals(namespaceURI)) {
                return Collections.singletonList(XMLConstants.XMLNS_ATTRIBUTE).iterator();
            }
            List<String> result = new ArrayList<String>();
            Enumeration prefixes = fNamespaceContext.getAllPrefixes();
            while (prefixes.hasMoreElements()) {
                String prefix = (String) prefixes.nextElement();
                if (namespaceURI.equals(fNamespaceContext.getURI(prefix))) {
                    result.add(prefix);
                }
            }
            return Collections.unmodifiableList(result).iterator();
        }

    }

}
