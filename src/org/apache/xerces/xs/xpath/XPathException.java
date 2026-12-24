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
 * An error of an XPath expression.
 */
public class XPathException extends Exception {

    private static final long serialVersionUID = 6352089512379246437L;

    /**
     * The code of the error raised by an expression that needs a document
     * node, in a tree that has none.
     */
    public static final String NO_DOCUMENT_NODE = "XPDY0050";

    private final String fCode;

    /**
     * @param code the XPath error code (for example <code>XPST0003</code>),
     *        or <code>null</code> when there isn't one
     */
    public XPathException(String code, String message) {
        this(code, message, null);
    }

    public XPathException(String code, String message, Throwable cause) {
        super(message, cause);
        fCode = code;
    }

    /**
     * The XPath error code, or <code>null</code> when there isn't one.
     */
    public String getCode() {
        return fCode;
    }

}
