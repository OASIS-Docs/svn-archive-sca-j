/*
 *
 * Copyright(C) OASIS(R) 2005,2009. All Rights Reserved.
 * OASIS trademark, IPR and other policies apply.    
 *   
 */
package org.oasisopen.sca.test;

import org.oasisopen.sca.annotation.Remotable;
import org.oasisopen.sca.test.JAXB.JAXB_Class1;
import org.oasisopen.sca.test.JAXB.JAXB_Class2;

/**
 * ServiceJAXB service interface
 * - 1 operation "operation1", JAXB_Class1 input, JAXB_Class2 output
 * This interface has JAXB classes as parameters
 */
@Remotable
public interface ServiceJAXB {
	
	/**
	 * Method for invoking testcase service
	 * @param input - input parameter as a JAXB_Class1 object
	 * @return - output data as a JAXB_Class2 object
	 */
	public JAXB_Class2 operation1( JAXB_Class1 input );

}
