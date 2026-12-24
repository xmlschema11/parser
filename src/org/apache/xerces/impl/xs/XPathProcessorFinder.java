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

package org.apache.xerces.impl.xs;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ServiceConfigurationError;
import java.util.ServiceLoader;

import org.apache.xerces.impl.xs.xpath.eclipse.EclipseXPathProcessor;
import org.apache.xerces.xni.parser.XMLConfigurationException;
import org.apache.xerces.xs.xpath.XPathProcessor;

/**
 * Finds the XPath processor that evaluates the XPath expressions of the schemas.
 * 
 * @xerces.internal
 */
public final class XPathProcessorFinder {

    /** The name of the service, and of the system property that chooses the processor. */
    public static final String PROCESSOR_ID = "org.apache.xerces.xs.xpath.XPathProcessor";

    private XPathProcessorFinder() {
    }

    /**
     * Returns the processor that was set with the property of the parser, or looks for one when none was set.
     */
    public static XPathProcessor find(XPathProcessor processor) throws NotFoundException {
        XPathProcessor found = processor != null ? processor : find();
        if (!isSupported(found.getXPathVersion())) {
            throw new NotFoundException("xpath-processor-version", found.getXPathVersion() + " (" + found.getClass().getName() + ")");
        }
        return found;
    }

    /**
     * Refuses a value of the property of the parser that isn't an XPath processor.
     */
    public static void checkProperty(String propertyId, Object value) throws XMLConfigurationException {
        if (value != null && !(value instanceof XPathProcessor)) {
            throw new XMLConfigurationException(XMLConfigurationException.NOT_SUPPORTED, propertyId);
        }
    }

    /*
     * XML Schema 1.1 needs XPath 2.0 or a later version.
     */
    private static boolean isSupported(String xpathVersion) {
        if (xpathVersion == null) {
            return false;
        }
        int dot = xpathVersion.indexOf('.');
        try {
            return Integer.parseInt(dot < 0 ? xpathVersion : xpathVersion.substring(0, dot)) >= 2;
        }
        catch (NumberFormatException ex) {
            return false;
        }
    }

    /**
     * Looks for the processor named by the system property, then for the one provided as a service, then for the
     * one of this parser.
     */
    private static XPathProcessor find() throws NotFoundException {
        String className;
        try {
            className = SecuritySupport.getSystemProperty(PROCESSOR_ID);
        }
        catch (SecurityException ex) {
            className = null;
        }
        ClassLoader classLoader = ObjectFactory.findClassLoader();
        if (className != null && className.length() > 0) {
            try {
                return (XPathProcessor) ObjectFactory.newInstance(className, classLoader, true);
            }
            catch (ObjectFactory.ConfigurationError ex) {
                throw new NotFoundException("xpath-processor-failure", ex.getMessage());
            }
            catch (ClassCastException ex) {
                throw new NotFoundException("xpath-processor-failure", className + " isn't an XPath processor");
            }
            catch (LinkageError ex) {
                throw new NotFoundException("xpath-processor-failure", ex.toString());
            }
        }

        List<XPathProcessor> processors = new ArrayList<XPathProcessor>();
        try {
            addServices(processors, classLoader);
            ClassLoader ownClassLoader = XPathProcessorFinder.class.getClassLoader();
            if (processors.isEmpty() && ownClassLoader != classLoader) {
                addServices(processors, ownClassLoader);
            }
        }
        catch (ServiceConfigurationError ex) {
            throw new NotFoundException("xpath-processor-failure", ex.getMessage());
        }
        catch (LinkageError ex) {
            // a provider that can't be loaded
            throw new NotFoundException("xpath-processor-failure", ex.toString());
        }
        if (processors.size() == 1) {
            return processors.get(0);
        }
        if (processors.size() > 1) {
            StringBuffer names = new StringBuffer();
            for (int idx = 0; idx < processors.size(); idx++) {
                names.append(idx == 0 ? "" : ", ").append(processors.get(idx).getClass().getName());
            }
            throw new NotFoundException("xpath-processor-ambiguous", names.toString());
        }

        try {
            return new EclipseXPathProcessor();
        }
        catch (LinkageError ex) {
            // the engine it needs isn't in the class path
            throw new NotFoundException("xpath-processor-missing", null);
        }
    }

    private static void addServices(List<XPathProcessor> processors, ClassLoader classLoader) {
        for (Iterator<XPathProcessor> iter = ServiceLoader.load(XPathProcessor.class, classLoader).iterator(); iter.hasNext(); ) {
            XPathProcessor processor = iter.next();
            boolean isKnown = false;
            for (int idx = 0; idx < processors.size() && !isKnown; idx++) {
                isKnown = processors.get(idx).getClass().getName().equals(processor.getClass().getName());
            }
            if (!isKnown) {
                processors.add(processor);
            }
        }
    }

    /**
     * Says why no XPath processor can be used, with the key and the argument of a schema message.
     */
    public static final class NotFoundException extends Exception {

        private static final long serialVersionUID = 3120542218067329871L;

        private final String fKey;
        private final String fDetail;

        NotFoundException(String key, String detail) {
            super(detail != null ? key + ": " + detail : key);
            fKey = key;
            fDetail = detail;
        }

        public String getKey() {
            return fKey;
        }

        /**
         * The arguments of the message, for an XPath expression that can't be compiled.
         */
        public Object[] getArguments(String expression) {
            return new Object[] {expression, fDetail};
        }

    }

}
