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
import java.util.List;

import org.apache.xerces.xs.XSModel;
import org.apache.xerces.xs.xpath.XPathAtomicValue;
import org.apache.xerces.xs.xpath.XPathDynamicContext;
import org.w3c.dom.Element;

/**
 * The dynamic context of the evaluation of an XPath expression of a schema.
 * 
 * @xerces.internal
 */
public final class XPathDynamicContextImpl implements XPathDynamicContext {

    private final Element fContextNode;
    private final XSModel fSchema;
    private final List<XPathAtomicValue> fValue;

    public XPathDynamicContextImpl(Element contextNode, XSModel schema, List<XPathAtomicValue> value) {
        fContextNode = contextNode;
        fSchema = schema;
        fValue = value != null ? Collections.unmodifiableList(value) : Collections.<XPathAtomicValue>emptyList();
    }

    public Element getContextNode() {
        return fContextNode;
    }

    public XSModel getSchema() {
        return fSchema;
    }

    public List<XPathAtomicValue> getValue() {
        return fValue;
    }

}
