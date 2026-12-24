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

package org.apache.xerces.xs.xpath;

import javax.xml.namespace.NamespaceContext;

import org.apache.xerces.xs.XSSimpleTypeDefinition;

/**
 * An atomic value of the variable <code>$value</code>.
 */
public interface XPathAtomicValue {

    /**
     * The value, as written in the document. It may not be valid for its
     * type: the evaluation must fail then, even if the expression doesn't
     * use the value.
     */
    String getLexicalValue();

    /**
     * The type of the value.
     */
    XSSimpleTypeDefinition getTypeDefinition();

    /**
     * The namespaces in scope where the value is written, that resolve the
     * prefix of a QName, or <code>null</code> when they aren't known.
     */
    NamespaceContext getNamespaceContext();

}
