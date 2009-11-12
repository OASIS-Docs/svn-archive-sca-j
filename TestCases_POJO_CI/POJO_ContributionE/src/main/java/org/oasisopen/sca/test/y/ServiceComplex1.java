/*
 *
 * Copyright(C) OASIS(R) 2005,2009. All Rights Reserved.
 * OASIS trademark, IPR and other policies apply.    
 *   
 */
package org.oasisopen.sca.test.y;

import org.oasisopen.sca.annotation.Remotable;
import org.oasisopen.sca.test.z.ComplexClass;

/**
 * A service interface with an operation which uses a Java class 
 * as input parameter
 */
@Remotable
public interface ServiceComplex1 {
	
	/**
	 * Method for invoking testcase service
	 * @param input - input parameter as a ComplexClass object
	 * @return - output data as a String
	 */
	public String operation1( ComplexClass input );

}
