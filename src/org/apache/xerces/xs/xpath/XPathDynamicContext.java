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

import java.util.List;

import org.apache.xerces.xs.XSModel;
import org.w3c.dom.Element;

/**
 * The dynamic context of the evaluation of an XPath expression of a schema.
 * It can be used only during the evaluation it's given to: the validator
 * changes what it refers to afterwards.
 */
public interface XPathDynamicContext {

    /**
     * The context item, or <code>null</code> when there isn't one (the
     * assertions of the simple types). Its document is the tree that the
     * expression can see: the elements implement
     * {@link org.apache.xerces.xs.ElementPSVI} and the attributes
     * {@link org.apache.xerces.xs.AttributePSVI}.
     */
    Element getContextNode();

    /**
     * The schema components, or <code>null</code> when they aren't known.
     */
    XSModel getSchema();

    /**
     * The items of the variable <code>$value</code>, when the static context
     * declares it.
     */
    List<XPathAtomicValue> getValue();

}
