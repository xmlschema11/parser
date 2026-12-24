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

import java.util.Collections;
import java.util.Enumeration;
import java.util.LinkedHashMap;
import java.util.Map;

import javax.xml.XMLConstants;

import org.apache.xerces.xni.NamespaceContext;
import org.apache.xerces.xs.xpath.XPathStaticContext;

/**
 * The static context of an XPath expression of a schema.
 * 
 * @xerces.internal
 */
public final class XPathStaticContextImpl implements XPathStaticContext {

    private final Map<String, String> fNamespaces;
    private final String fDefaultElementNamespace;
    private final String fBaseURI;
    private final boolean fIsValueDeclared;

    /**
     * @param namespaceContext the in-scope namespaces of the schema element, read now: it may change later
     */
    public XPathStaticContextImpl(NamespaceContext namespaceContext, String defaultElementNamespace, String baseURI,
                                  boolean isValueDeclared) {
        Map<String, String> namespaces = new LinkedHashMap<String, String>();
        if (namespaceContext != null) {
            Enumeration prefixes = namespaceContext.getAllPrefixes();
            while (prefixes.hasMoreElements()) {
                String prefix = (String) prefixes.nextElement();
                namespaces.put(prefix, namespaceContext.getURI(prefix));
            }
        }
        namespaces.put(XMLConstants.XML_NS_PREFIX, XMLConstants.XML_NS_URI);
        fNamespaces = Collections.unmodifiableMap(namespaces);
        fDefaultElementNamespace = defaultElementNamespace;
        fBaseURI = baseURI;
        fIsValueDeclared = isValueDeclared;
    }

    public Map<String, String> getNamespaces() {
        return fNamespaces;
    }

    public String getDefaultElementNamespace() {
        return fDefaultElementNamespace;
    }

    public String getBaseURI() {
        return fBaseURI;
    }

    public boolean isValueDeclared() {
        return fIsValueDeclared;
    }

}
