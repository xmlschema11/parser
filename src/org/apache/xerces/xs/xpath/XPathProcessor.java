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

/**
 * An XPath processor for the expressions of XML Schema 1.1: the tests of the
 * assertions and of the type alternatives.
 * <p>
 * An implementation must support XPath 2.0 or a later version, and it must
 * be schema-aware: the nodes it works on carry the PSVI. It needs a public
 * constructor without arguments. It is found with
 * {@link java.util.ServiceLoader}, or it is named by the system property
 * <code>org.apache.xerces.xs.xpath.XPathProcessor</code>.
 * <p>
 * An instance can also be set with the property
 * <code>http://apache.org/xml/properties/validation/schema/xpath-processor</code>
 * of a schema factory, of a validator or of a parser. Reading that property
 * from a schema factory gives the processor it uses.
 * <p>
 * A processor that is set with that property can be used by more than one
 * thread at the same time: it must be thread-safe.
 * <p>
 * This interface is provisional: it may change in the next releases.
 */
public interface XPathProcessor {

    /**
     * The XPath version that is implemented, for example <code>2.0</code>.
     * A processor of a version before 2.0 is refused.
     */
    String getXPathVersion();

    /**
     * Compiles an expression.
     * 
     * @param expression the expression, as written in the schema
     * @param context the static context of the expression
     * @throws XPathException if the expression has a static error, or, with
     *         the code {@link XPathException#NO_DOCUMENT_NODE}, if it needs
     *         a document node: such an expression is only reported with a
     *         warning, and it is never true
     */
    XPathExpression compile(String expression, XPathStaticContext context) throws XPathException;

}
