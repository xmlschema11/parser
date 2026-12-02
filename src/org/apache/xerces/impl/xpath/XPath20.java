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

package org.apache.xerces.impl.xpath;

import java.io.StringReader;
import java.math.BigDecimal;
import java.math.BigInteger;

import javax.xml.XMLConstants;

import org.apache.xerces.impl.Constants;
import org.apache.xerces.impl.dv.SchemaDVFactory;
import org.apache.xerces.impl.dv.ValidationContext;
import org.apache.xerces.impl.dv.XSSimpleType;
import org.apache.xerces.impl.dv.xs.AbstractDateTimeDV;
import org.apache.xerces.impl.dv.xs.TypeValidator;
import org.apache.xerces.impl.dv.xs.TypeValidatorHelper;
import org.apache.xerces.impl.dv.xs.XSSimpleTypeDecl;
import org.apache.xerces.impl.validation.ValidationState;
import org.apache.xerces.util.SymbolTable;
import org.apache.xerces.xni.NamespaceContext;
import org.apache.xerces.xni.QName;
import org.apache.xerces.xni.XMLAttributes;
import org.apache.xerces.xs.ShortList;
import org.apache.xerces.xs.XSConstants;
import org.apache.xerces.xs.datatypes.XSDecimal;
import org.apache.xerces.xs.datatypes.XSDouble;
import org.apache.xerces.xs.datatypes.XSFloat;

/**
 * Bare minimal XPath 2.0 implementation for schema type alternatives.
 *
 * @author Hiranya Jayathilaka, University of Moratuwa
 * @version $Id$
 */
public class XPath20 {

    protected final String fExpression;
    protected final NamespaceContext fNsContext;

    private XPathSyntaxTreeNode fRootNode;

    public XPath20(String xpath, SymbolTable symbolTable, NamespaceContext nsContext) throws XPathException {
        fExpression = xpath;
        fNsContext = nsContext;
        
        //The parser expects '\n' at the end of the expression. So insert it.
        StringReader reader = new StringReader(fExpression + "\n");
        XPath20Parser parser = new XPath20Parser(reader, nsContext);
        fRootNode = parser.parseExpression();
    }

    /**
     * Evaluate the test XPath expression using the attribute information and element information.
     * 
     * @param element QName of the current element
     * @param attributes attributes collection of the current element
     * @return true if the test evaluates successfully and false otherwise
     */
    public boolean evaluateTest(QName element, XMLAttributes attributes) {
        try {
            return fRootNode.evaluate(element, attributes, fNsContext);
        } catch (Exception e) {
            return false;
        }
    }
    
    public String getXPathStrValue() {
       return fExpression; 
    }

}

abstract class XPathSyntaxTreeNode {

    public static final int TYPE_UNDEFINED  = -1;
    public static final int TYPE_DOUBLE     = 0;    //for all numerics (double, integer, float, decimal etc)
    public static final int TYPE_STRING     = 1;    //for strings (xs:string)
    public static final int TYPE_UNTYPED    = 2;    //for attributes (untypedAtomic)
    public static final int TYPE_OTHER      = 3;    //for everything else which should have some valid type

    private static final String SCHEMA11_FACTORY_CLASS = "org.apache.xerces.impl.dv.xs.Schema11DVFactoryImpl";
    protected static SchemaDVFactory dvFactory;
    private static final ValidationState xsd11Context = new ValidationState();
    
    static {
        dvFactory = SchemaDVFactory.getInstance(SCHEMA11_FACTORY_CLASS);
        xsd11Context.setExtraChecking(false);
        xsd11Context.setTypeValidatorHelper(TypeValidatorHelper.getInstance(Constants.SCHEMA_VERSION_1_1));
    }

    // a timezone can move a time to another day: XPath keeps that day, like XSD 1.1, and XSD 1.0 drops it
    protected static ValidationContext contextOf(XSSimpleType type) {
        return type.getBuiltInKind() == XSConstants.TIME_DT ? xsd11Context : null;
    }

    // a number is false when it is zero or NaN
    protected static boolean toBoolean(XSDouble number) {
        double value = number.getValue();
        return value != 0 && !Double.isNaN(value);
    }

    public abstract boolean evaluate(QName element, XMLAttributes attributes, NamespaceContext nsContext) throws Exception;
    
    public Object getValue(XMLAttributes attributes, NamespaceContext nsContext) throws Exception {
        return null;
    }
    
    // the value in its own type: getValue gives every number as a double
    public Object getTypedValue(XMLAttributes attributes, NamespaceContext nsContext) throws Exception {
        return getValue(attributes, nsContext);
    }

    // whether the value is the empty sequence
    public boolean isEmpty(XMLAttributes attributes) throws Exception {
        return false;
    }

    public String getStringValue() {
        return null;
    }

    public int getType() {
        return TYPE_UNDEFINED;
    }

    public XSSimpleType getSimpleType() {
        return null;
    }
}

class LiteralNode extends XPathSyntaxTreeNode {
    private String value;
    private boolean isNumeric;

    public LiteralNode(String value, boolean isNumeric) {
        this.value = value;
        this.isNumeric = isNumeric;
    }

    public boolean evaluate(QName element, XMLAttributes attributes, NamespaceContext nsContext) throws Exception {
        Object obj = getValue(attributes, nsContext);
        if (isNumeric) {
            return obj != null && toBoolean((XSDouble) obj);
        } 
        else {
            return obj != null && value.length() != 0;
        }
    }

    public Object getValue(XMLAttributes attributes, NamespaceContext nsContext) throws Exception {
        XSSimpleType type;
        if (isNumeric) {
            type = dvFactory.getBuiltInType("double");
        } else {
            type = dvFactory.getBuiltInType("string");
        }
        return type.validate(value, contextOf(type), null);
    }

    public Object getTypedValue(XMLAttributes attributes, NamespaceContext nsContext) throws Exception {
        if (!isNumeric) {
            return getValue(attributes, nsContext);
        }
        // a numeric literal without an exponent is an integer or a decimal
        boolean hasExponent = value.indexOf('e') >= 0 || value.indexOf('E') >= 0;
        return dvFactory.getBuiltInType(hasExponent ? "double" : "decimal").validate(value, null, null);
    }
    
    public String getStringValue() {
        return value;
    }

    public int getType() {
        return isNumeric ? TYPE_DOUBLE : TYPE_STRING;
    }
}

class ConjunctionNode extends XPathSyntaxTreeNode {
    private int conjunction;
    private XPathSyntaxTreeNode child1;
    private XPathSyntaxTreeNode child2;

    public static final int OR = 0;
    public static final int AND = 1;

    public ConjunctionNode(int conjunction, XPathSyntaxTreeNode child1, XPathSyntaxTreeNode child2) {
        this.conjunction = conjunction;
        this.child1 = child1;
        this.child2 = child2;
    }

    public boolean evaluate(QName element, XMLAttributes attributes, NamespaceContext nsContext) throws Exception {
        boolean lhs = child1.evaluate(element, attributes, nsContext);
        boolean rhs = child2.evaluate(element, attributes, nsContext);
        if (conjunction == OR) {
            return lhs || rhs;
        } else {
            return lhs && rhs;
        }
    }
}

class AttrNode extends XPathSyntaxTreeNode {
    private QName name;

    public AttrNode(QName name) {
        this.name = name;
    }

    public boolean evaluate(QName element, XMLAttributes attributes, NamespaceContext nsContext) throws Exception {
        // an attribute that is present is true, even when its value is empty
        return !isEmpty(attributes);
    }

    public Object getValue(XMLAttributes attributes, NamespaceContext nsContext) throws Exception {
        String attrValue = attributes.getValue(name.uri, name.localpart);
        if (attrValue == null) {
            throw new XPathException("Attribute value is null");
        }
        return attrValue;
    }

    public boolean isEmpty(XMLAttributes attributes) {
        return attributes.getValue(name.uri, name.localpart) == null;
    }

    public int getType() {
        return TYPE_UNTYPED;
    }
}

class CompNode extends XPathSyntaxTreeNode {
    private int comp;
    private XPathSyntaxTreeNode child1;
    private XPathSyntaxTreeNode child2;

    public static final int EQ = 0;
    public static final int NE = 1;
    public static final int LT = 2;
    public static final int GT = 3;
    public static final int LE = 4;
    public static final int GE = 5;

    public CompNode(int comp, XPathSyntaxTreeNode child1,
            XPathSyntaxTreeNode child2) {
        this.comp = comp;
        this.child1 = child1;
        this.child2 = child2;
    }

    public boolean evaluate(QName element, XMLAttributes attributes, NamespaceContext nsContext) throws Exception {
        // a comparison with the empty sequence is false, it is not an error
        if (child1.isEmpty(attributes) || child2.isEmpty(attributes)) {
            return false;
        }
        int type1 = child1.getType();
        int type2 = child2.getType();
        Object obj1, obj2;
        XSSimpleTypeDecl simpleType;

        if (type1 == TYPE_UNTYPED && type2 == TYPE_DOUBLE) {
            // attribute and numeral
            String attrValue = child1.getValue(attributes, nsContext).toString();
            simpleType = (XSSimpleTypeDecl) dvFactory.getBuiltInType("double");
            //cast the attribute value into double as per the XPath 2.0 general comparison rules
            obj1 = simpleType.validate(attrValue, contextOf(simpleType), null);
            obj2 = child2.getValue(attributes, nsContext);
            return DataMatcher.compareActualValues(obj1, obj2, comp, simpleType);
            
        } else if (type1 == TYPE_UNTYPED && type2 == TYPE_STRING) {
            // attribute and string
            String attrValue = child1.getValue(attributes, nsContext).toString();
            simpleType = (XSSimpleTypeDecl) dvFactory.getBuiltInType("string");
            //cast the attribute value into string as per the XPath 2.0 general comparison rules
            obj1 = simpleType.validate(attrValue, contextOf(simpleType), null);
            obj2 = child2.getValue(attributes, nsContext);
            return DataMatcher.compareActualValues(obj1, obj2, comp, simpleType);
            
        } else if (type1 == TYPE_DOUBLE && type2 == TYPE_UNTYPED) {
            // numeral and attribute
            String attrValue = child2.getValue(attributes, nsContext).toString();
            simpleType = (XSSimpleTypeDecl) dvFactory.getBuiltInType("double");
            obj1 = child1.getValue(attributes, nsContext);
            //cast the attribute value into double as per the XPath 2.0 general comparison rules
            obj2 = simpleType.validate(attrValue, contextOf(simpleType), null);
            return DataMatcher.compareActualValues(obj1, obj2, comp, simpleType);
            
        } else if (type1 == TYPE_STRING && type2 == TYPE_UNTYPED) {
            // string and attribute
            String attrValue = child2.getValue(attributes, nsContext).toString();
            simpleType = (XSSimpleTypeDecl) dvFactory.getBuiltInType("string");
            obj1 = child1.getValue(attributes, nsContext);
            //cast the attribute value into string as per the XPath 2.0 general comparison rules
            obj2 = simpleType.validate(attrValue, contextOf(simpleType), null);
            return DataMatcher.compareActualValues(obj1, obj2, comp, simpleType);
            
        } else if (type1 == TYPE_UNTYPED && type2 == TYPE_UNTYPED) {
            // attr and attr
            String attrVal1 = child1.getValue(attributes, nsContext).toString();
            String attrVal2 = child2.getValue(attributes, nsContext).toString();
            simpleType = (XSSimpleTypeDecl) dvFactory.getBuiltInType("string");
            //cast the both attribute values into string as per the XPath 2.0 general comparison rules
            obj1 = simpleType.validate(attrVal1, contextOf(simpleType), null);
            obj2 = simpleType.validate(attrVal2, contextOf(simpleType), null);
            return DataMatcher.compareActualValues(obj1, obj2, comp, simpleType);
            
        } else if (type1 == TYPE_UNTYPED && type2 == TYPE_OTHER) {
            // attr and cast expr
            String attrVal = child1.getValue(attributes, nsContext).toString();
            
            simpleType = (XSSimpleTypeDecl)child2.getSimpleType();
            if (simpleType == null) {
                throw new XPathException("Casted type is not a built-in type");
            }
            //try to cast the attribute value into the type of the cast expression
            obj1 = simpleType.validate(attrVal, contextOf(simpleType), null);
            obj2 = child2.getValue(attributes, nsContext);
            return DataMatcher.compareActualValues(obj1, obj2, comp, simpleType);
            
        } else if (type1 == TYPE_OTHER && type2 == TYPE_UNTYPED) {
            // cast expr and attr
            String attrVal = child2.getValue(attributes, nsContext).toString();
            
            simpleType = (XSSimpleTypeDecl)child1.getSimpleType();
            if (simpleType == null) {
                throw new XPathException("Casted type is not a built-in type");
            }
            obj1 = child1.getValue(attributes, nsContext);
            //try to cast the attribute value into the type of the cast expression
            obj2 = simpleType.validate(attrVal, contextOf(simpleType), null);
            return DataMatcher.compareActualValues(obj1, obj2, comp, simpleType);
            
        } else if (type1 == TYPE_OTHER && type2 == TYPE_OTHER) {
            //cast expr and cast expr
            simpleType = (XSSimpleTypeDecl)child1.getSimpleType();
            if (simpleType == null) {
                throw new XPathException("Casted type is not a built-in type");
            }
            short dt1 = simpleType.getBuiltInKind();
            
            simpleType = (XSSimpleTypeDecl)child2.getSimpleType();
            if (simpleType == null) {
                throw new XPathException("Casted type is not a built-in type");
            }
            short dt2 = simpleType.getBuiltInKind();
            
            XSSimpleTypeDecl relatedType = getRelatedType(dt1, dt2);
            if (relatedType != null) {
                obj1 = child1.getValue(attributes, nsContext);
                obj2 = child2.getValue(attributes, nsContext);
                return DataMatcher.compareActualValues(obj1, obj2, comp, relatedType);
            }

            // check whether the two types are comparable
            if (DataMatcher.isComparable(dt1, dt2, null, null)) {
                obj1 = child1.getValue(attributes, nsContext);
                obj2 = child2.getValue(attributes, nsContext);
                return DataMatcher.compareActualValues(obj1, obj2, comp, simpleType);
            } else {
                throw new XPathException("Invalid comparison between incompatible types");
            }
            
        } else if (type1 == TYPE_DOUBLE && type2 == TYPE_DOUBLE) {
            // numeric and numeric
            obj1 = child1.getTypedValue(attributes, nsContext);
            obj2 = child2.getTypedValue(attributes, nsContext);
            if (obj1 instanceof XSDecimal && obj2 instanceof XSDecimal) {
                // integers and decimals are compared exactly, the other numbers as doubles
                simpleType = (XSSimpleTypeDecl) dvFactory.getBuiltInType("decimal");
                return DataMatcher.compareActualValues(obj1, obj2, comp, simpleType);
            }
            if ((obj1 instanceof XSFloat || obj1 instanceof XSDecimal)
                    && (obj2 instanceof XSFloat || obj2 instanceof XSDecimal)) {
                // a float is compared with a float or a decimal as floats
                simpleType = (XSSimpleTypeDecl) dvFactory.getBuiltInType("float");
                if (obj1 instanceof XSDecimal) {
                    obj1 = simpleType.validate(obj1, contextOf(simpleType), null);
                }
                if (obj2 instanceof XSDecimal) {
                    obj2 = simpleType.validate(obj2, contextOf(simpleType), null);
                }
                return DataMatcher.compareActualValues(obj1, obj2, comp, simpleType);
            }
            obj1 = child1.getValue(attributes, nsContext);
            obj2 = child2.getValue(attributes, nsContext);
            simpleType = (XSSimpleTypeDecl) dvFactory.getBuiltInType("double");
            return DataMatcher.compareActualValues(obj1, obj2, comp, simpleType);
            
        } else if (type1 == TYPE_STRING && type2 == TYPE_STRING) {
            // string and string
            obj1 = child1.getValue(attributes, nsContext);
            obj2 = child2.getValue(attributes, nsContext);
            simpleType = (XSSimpleTypeDecl) dvFactory.getBuiltInType("string");
            return DataMatcher.compareActualValues(obj1, obj2, comp, simpleType);
            
        } else {
            throw new XPathException("Invalid comparison");
        }
 
    }

    // the type to compare two different types that XPath can compare
    private XSSimpleTypeDecl getRelatedType(short dt1, short dt2) {
        if (dt1 == dt2) {
            return null;
        }
        if (isDateTime(dt1) && isDateTime(dt2)) {
            return (XSSimpleTypeDecl) dvFactory.getBuiltInType("dateTime");
        }
        // two durations of different types can be equal, but they have no order
        if (isDuration(dt1) && isDuration(dt2) && (comp == EQ || comp == NE)) {
            return (XSSimpleTypeDecl) dvFactory.getBuiltInType("duration");
        }
        return null;
    }

    private static boolean isDateTime(short dt) {
        return dt == XSConstants.DATETIME_DT || dt == XSConstants.DATETIMESTAMP_DT;
    }

    private static boolean isDuration(short dt) {
        return dt == XSConstants.DURATION_DT || dt == XSConstants.YEARMONTHDURATION_DT
                || dt == XSConstants.DAYTIMEDURATION_DT;
    }
}

class CastNode extends XPathSyntaxTreeNode {
    private XSSimpleType castedType;
    private XPathSyntaxTreeNode child;
    // true for constructor functions and for "cast as T?"
    private boolean emptyAllowed;

    public CastNode(XPathSyntaxTreeNode child, QName type, boolean emptyAllowed) throws XPathException {
        this.child = child;
        this.emptyAllowed = emptyAllowed;
        if (!XMLConstants.W3C_XML_SCHEMA_NS_URI.equals(type.uri)) {
            throw new XPathException("Casted type is not a built-in type");
        }
        castedType = dvFactory.getBuiltInType(type.localpart);
        if (castedType == null) {
            throw new XPathException("Casted type is not a built-in type");
        }
    }

    public boolean evaluate(QName element, XMLAttributes attributes, NamespaceContext nsContext) throws Exception {
        Object obj = getValue(attributes, nsContext);
        // Implement XPath fn:boolean() function:
        // If $arg is the empty sequence, fn:boolean returns false.
        // TODO: how is this checked?
        if (obj == null) {
            return false;
        }
        // If $arg is a sequence whose first item is a node, fn:boolean returns true.
        // TODO: how to implement this?
        // If $arg is a singleton value of type xs:boolean or a derived from xs:boolean, fn:boolean returns $arg.
        if (obj instanceof Boolean) {
            return ((Boolean)obj).booleanValue();
        }
        // If $arg is a singleton value of type xs:string or a type derived from xs:string, xs:anyURI or a type derived from xs:anyURI or xs:untypedAtomic, fn:boolean returns false if the operand value has zero length; otherwise it returns true.
        if (obj instanceof String) {
            return ((String)obj).length() > 0;
        }
        // If $arg is a singleton value of any numeric type or a type derived from a numeric type, fn:boolean returns false if the operand value is NaN or is numerically equal to zero; otherwise it returns true.
        // TODO: should check type and handle different numeric types differntly
        if (obj instanceof XSDouble) {
            return toBoolean((XSDouble) obj);
        }
        // In all other cases, fn:boolean raises a type error [err:FORG0006].
        throw new XPathException("The value can't be converted to a boolean");
    }

    public boolean isEmpty(XMLAttributes attributes) throws Exception {
        if (!child.isEmpty(attributes)) {
            return false;
        }
        if (!emptyAllowed) {
            throw new XPathException("The empty sequence cannot be cast");
        }
        return true;
    }

    public Object getValue(XMLAttributes attributes, NamespaceContext nsContext) throws Exception {
        Object obj = getTypedValue(attributes, nsContext);
        //Workaround (this is here because double validator can only validate double values)
        if (obj != null && castedType.getNumeric()) {
           if (obj instanceof XSFloat) {
               float number = ((XSFloat) obj).getValue();
               if (!Float.isNaN(number) && !Float.isInfinite(number)) {
                   // the double has the value of the float, not its text: 0.1 becomes 0.10000000149011612
                   obj = Double.toString((double) number);
               }
           }
           obj = dvFactory.getBuiltInType("double").validate(obj, null, null);
        }
        return obj;
    }

    public Object getTypedValue(XMLAttributes attributes, NamespaceContext nsContext) throws Exception {
        if (isEmpty(attributes)) {
            return null;
        }
        XSSimpleType type = getSimpleType();
        
        Object obj;
        if (child.getType() == TYPE_UNTYPED) {
            //attribute cast
            String attrValue = child.getValue(attributes, nsContext).toString();
            obj = type.validate(attrValue, contextOf(type), null);
        } else if (child.getType() == TYPE_DOUBLE) {
            obj = type.validate(castNumber(child.getStringValue()), contextOf(type), null);
        } else {
            //literal cast (perform using the string value of the literal node)
            obj = type.validate(child.getStringValue(), contextOf(type), null);
        }
        return obj;
    }

    // a numeric literal is cast as a number: this gives the text that the casted type has to validate
    private String castNumber(String literal) throws XPathException {
        boolean hasExponent = literal.indexOf('e') >= 0 || literal.indexOf('E') >= 0;
        double number = Double.parseDouble(literal);
        switch (castedType.getPrimitiveKind()) {
            case XSSimpleType.PRIMITIVE_FLOAT:
            case XSSimpleType.PRIMITIVE_DOUBLE:
                return Double.isInfinite(number) ? "INF" : literal;
            case XSSimpleType.PRIMITIVE_BOOLEAN:
                return number == 0 ? "false" : "true";
            case XSSimpleType.PRIMITIVE_DECIMAL:
            case XSSimpleType.PRIMITIVE_STRING:
                break;
            default:
                throw new XPathException("A number cannot be cast to " + castedType.getName());
        }
        boolean toString = castedType.getPrimitiveKind() == XSSimpleType.PRIMITIVE_STRING;
        if (hasExponent && Double.isInfinite(number)) {
            if (toString) {
                return "INF";
            }
            throw new XPathException("An infinite number cannot be cast to " + castedType.getName());
        }
        BigDecimal decimal = hasExponent ? BigDecimal.valueOf(number) : new BigDecimal(literal);
        if (hasExponent && toString && number != 0 && (number < 1e-6 || number >= 1e6)) {
            // XPath writes these doubles with an exponent, like 1.5E-7
            BigDecimal stripped = decimal.stripTrailingZeros();
            String digits = stripped.unscaledValue().toString();
            return digits.charAt(0) + "." + (digits.length() == 1 ? "0" : digits.substring(1))
                    + "E" + (digits.length() - 1 - stripped.scale());
        }
        BigInteger integer = decimal.toBigInteger();
        short kind = castedType.getBuiltInKind();
        if (kind >= XSConstants.INTEGER_DT && kind <= XSConstants.POSITIVEINTEGER_DT) {
            // casting to an integer drops the fractional part
            return integer.toString();
        }
        if (decimal.compareTo(new BigDecimal(integer)) == 0) {
            return integer.toString();
        }
        return decimal.stripTrailingZeros().toPlainString();
    }

    public XSSimpleType getSimpleType() {
        return castedType;
    }

    public int getType() {
        if (castedType.getNumeric()) {
            return TYPE_DOUBLE;
        } else if (castedType.getPrimitiveKind() == XSSimpleType.PRIMITIVE_STRING
                || castedType.getPrimitiveKind() == XSSimpleType.PRIMITIVE_ANYURI) {
            // the types derived from string are strings too, and anyURI is promoted to string
            return TYPE_STRING;
        } else {
            return TYPE_OTHER;
        }
    }
}

class FunctionNode extends XPathSyntaxTreeNode {
    private QName name;
    private XPathSyntaxTreeNode child;

    public FunctionNode(QName name, XPathSyntaxTreeNode child) throws XPathException {
        if (!"not".equals(name.localpart) || !"http://www.w3.org/2005/xpath-functions".equals(name.uri)) {
            throw new XPathException("Only support fn:not function.");
        }
        this.name = name;
        this.child = child;
    }

    public boolean evaluate(QName element, XMLAttributes attributes, NamespaceContext nsContext) throws Exception {
        return !child.evaluate(element, attributes, nsContext);
    }

    public String getValue(QName element, XMLAttributes attributes) {
        return null;
    }
}

class DataMatcher {

    public static boolean compareActualValues(Object value1, Object value2, int comparator, XSSimpleTypeDecl type) throws XPathException {

        // NaN is different from every value, itself included, and it has no order
        if (isNaN(value1) || isNaN(value2)) {
            return comparator == CompNode.NE;
        }

        TypeValidator typeValidator = type.getTypeValidator();
        short ordered = type.getOrdered();

        if (ordered == XSSimpleTypeDecl.ORDERED_FALSE) {
            //if the type is not ordered then only equality can be tested. delegate the test to the type.
            if (comparator == CompNode.EQ) {
                return type.isEqual(value1, value2);
            }
            else if (comparator == CompNode.NE) {
                return !type.isEqual(value1, value2);
            }
            else {
                // these types have no order in XSD, but strings and booleans have one in XPath
                int order;
                if (value1 instanceof String && value2 instanceof String) {
                    order = compareCodepoints((String) value1, (String) value2);
                }
                else if (value1 instanceof Boolean && value2 instanceof Boolean) {
                    order = ((Boolean) value1).compareTo((Boolean) value2);
                }
                else {
                    throw new XPathException("Invalid comparison between values without an order");
                }
                switch (comparator) {
                   case CompNode.GT: return order > 0;
                   case CompNode.GE: return order >= 0;
                   case CompNode.LT: return order < 0;
                   default: return order <= 0;
                }
            }
        }

        if (comparator != CompNode.EQ && comparator != CompNode.NE && hasNoXPathOrder(type)) {
            throw new XPathException("Invalid comparison between values without an order");
        }

        //if the type is ordered then the corresponding TypeValidator should know how to compare the values
        int order;
        if (typeValidator instanceof AbstractDateTimeDV) {
            // in XSD a value with a timezone and one without may have no order: in XPath they always have one
            order = ((AbstractDateTimeDV) typeValidator).compareInUTC(value1, value2);
        }
        else {
            order = typeValidator.compare(value1, value2);
        }
        switch (comparator) {
           case CompNode.EQ: return order == 0;
           case CompNode.NE: return order != 0;
           case CompNode.GT: return order > 0;
           case CompNode.GE: return order >= 0;
           case CompNode.LT: return order < 0;
           case CompNode.LE: return order <= 0;
        }
        
        return false;
        
    }

    // these types have a partial order in XSD, but no order in XPath
    private static boolean hasNoXPathOrder(XSSimpleTypeDecl type) {
        switch (type.getBuiltInKind()) {
            case XSConstants.DURATION_DT:
            case XSConstants.GYEARMONTH_DT:
            case XSConstants.GYEAR_DT:
            case XSConstants.GMONTHDAY_DT:
            case XSConstants.GDAY_DT:
            case XSConstants.GMONTH_DT:
                return true;
            default:
                return false;
        }
    }

    private static boolean isNaN(Object value) {
        return value instanceof XSDouble && Double.isNaN(((XSDouble) value).getValue())
                || value instanceof XSFloat && Float.isNaN(((XSFloat) value).getValue());
    }

    // String.compareTo compares UTF-16 code units, which sorts supplementary characters differently
    private static int compareCodepoints(String s1, String s2) {
        int i1 = 0, i2 = 0;
        while (i1 < s1.length() && i2 < s2.length()) {
            int c1 = s1.codePointAt(i1), c2 = s2.codePointAt(i2);
            if (c1 != c2) {
                return c1 < c2 ? -1 : 1;
            }
            i1 += Character.charCount(c1);
            i2 += Character.charCount(c2);
        }
        return (s1.length() - i1) - (s2.length() - i2);
    }

    /**
     * Checks whether two specified data types are comparable. The types passed
     * into this method should be defined in XSConstants as *_DT values.
     */
    public static boolean isComparable(short type1, short type2, ShortList typeList1, ShortList typeList2) {

        short primitiveType1 = convertToPrimitiveKind(type1);
        short primitiveType2 = convertToPrimitiveKind(type2);

        if (primitiveType1 != primitiveType2) {
            return (primitiveType1 == XSConstants.ANYSIMPLETYPE_DT && primitiveType2 == XSConstants.STRING_DT ||
                    primitiveType1 == XSConstants.STRING_DT && primitiveType2 == XSConstants.ANYSIMPLETYPE_DT);
        }
        else if (primitiveType1 == XSConstants.LIST_DT || primitiveType1 == XSConstants.LISTOFUNION_DT) {
            final int typeList1Length = typeList1 != null ? typeList1.getLength() : 0;
            final int typeList2Length = typeList2 != null ? typeList2.getLength() : 0;
            if (typeList1Length != typeList2Length) {
                return false;
            }
            for (int i = 0; i < typeList1Length; ++i) {
                final short primitiveItem1 = convertToPrimitiveKind(typeList1.item(i));
                final short primitiveItem2 = convertToPrimitiveKind(typeList2.item(i));
                if (primitiveItem1 != primitiveItem2) {
                    if (primitiveItem1 == XSConstants.ANYSIMPLETYPE_DT && primitiveItem2 == XSConstants.STRING_DT ||
                            primitiveItem1 == XSConstants.STRING_DT && primitiveItem2 == XSConstants.ANYSIMPLETYPE_DT) {
                        continue;
                    }
                    return false;
                }
            }
        }
        return true;
    }

    private static short convertToPrimitiveKind(short valueType) {
        //Primitive data types
        if (valueType <= XSConstants.NOTATION_DT) {
            return valueType;
        }
        // Types derived from string
        if (valueType <= XSConstants.ENTITY_DT) {
            return XSConstants.STRING_DT;
        }
        // Types derived from decimal
        if (valueType <= XSConstants.POSITIVEINTEGER_DT) {
            return XSConstants.DECIMAL_DT;
        }
        // Other types
        return valueType;
    }
    
} // class XPath20


