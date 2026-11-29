/*
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package org.apache.xerces.impl.dv.xs;

import org.apache.xerces.impl.Constants;
import org.apache.xerces.impl.dv.XSSimpleType;
import org.apache.xerces.impl.validation.ValidationState;
import org.apache.xerces.xs.datatypes.XSDateTime;

import junit.framework.TestCase;

/**
 * Tests the datatype rules that depend on the XML Schema version.
 */
public class Schema11DVTest extends TestCase {

    public void testYearZeroAtEndOfDay() throws Exception {
        assertEquals(1, year("-0001-12-31T24:00:00Z", Constants.SCHEMA_VERSION_1_0));
        assertEquals(0, year("-0001-12-31T24:00:00Z", Constants.SCHEMA_VERSION_1_1));
    }

    public void testYearZeroWithTimeZone() throws Exception {
        assertEquals(1, year("-0001-12-31T23:00:00-02:00", Constants.SCHEMA_VERSION_1_0));
        assertEquals(0, year("-0001-12-31T23:00:00-02:00", Constants.SCHEMA_VERSION_1_1));
        assertEquals(-1, year("0001-01-01T01:00:00+02:00", Constants.SCHEMA_VERSION_1_0));
        assertEquals(0, year("0001-01-01T01:00:00+02:00", Constants.SCHEMA_VERSION_1_1));
    }

    public void testYearZeroInComparison() throws Exception {
        DateTimeDV dv = new DateTimeDV();
        Object withTimeZone = dv.getActualValue("0000-06-01T00:00:00Z", context(Constants.SCHEMA_VERSION_1_1));
        Object withoutTimeZone = dv.getActualValue("-0001-12-31T20:00:00", context(Constants.SCHEMA_VERSION_1_1));
        assertEquals(TypeValidator.GREATER_THAN, dv.compare(withTimeZone, withoutTimeZone));
    }

    public void testPrimitiveKindOfDurations() {
        Schema11DVFactoryImpl factory = new Schema11DVFactoryImpl();
        assertEquals(XSSimpleType.PRIMITIVE_DURATION, factory.getBuiltInType("yearMonthDuration").getPrimitiveKind());
        assertEquals(XSSimpleType.PRIMITIVE_DURATION, factory.getBuiltInType("dayTimeDuration").getPrimitiveKind());
    }

    private static int year(String content, short schemaVersion) throws Exception {
        XSDateTime value = (XSDateTime) new DateTimeDV().getActualValue(content, context(schemaVersion));
        // without normalize(), getYears() gives the year as written when there is a time zone
        return value.normalize().getYears();
    }

    private static ValidationState context(short schemaVersion) {
        ValidationState context = new ValidationState();
        context.setTypeValidatorHelper(TypeValidatorHelper.getInstance(schemaVersion));
        return context;
    }
}
