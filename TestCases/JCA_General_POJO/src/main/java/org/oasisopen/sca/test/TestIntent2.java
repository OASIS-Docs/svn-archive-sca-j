/*
 * (c) Copyright BEA Systems, Inc., Cape Clear Software, International Business Machines Corp, Interface21, IONA Technologies,
 * Oracle, Primeton Technologies, Progress Software, Red Hat, Rogue Wave Software, SAP AG., Siemens AG., Software AG., Sybase
 * Inc., TIBCO Software Inc., 2005, 2007. All rights reserved.
 * 
 * see http://www.osoa.org/display/Main/Service+Component+Architecture+Specifications
 */
package org.oasisopen.sca.test;

import static java.lang.annotation.ElementType.METHOD;
import static java.lang.annotation.ElementType.FIELD;
import static java.lang.annotation.ElementType.PARAMETER;
import static java.lang.annotation.ElementType.TYPE;
import static java.lang.annotation.RetentionPolicy.RUNTIME;

import java.lang.annotation.Inherited;
import java.lang.annotation.Retention;
import java.lang.annotation.Target;

import org.oasisopen.sca.annotation.Intent;

/**
 * A test annotation that is mutually exclusive with TestIntent1.
 * 
 */
@Inherited
@Target({METHOD,FIELD,PARAMETER,TYPE})
@Retention(RUNTIME)
@Intent(TestIntent2.TEST_INTENT2)
public @interface TestIntent2 {
    static String TEST_INTENT2 = Constants.TEST_PREFIX + "testIntent2";
}
