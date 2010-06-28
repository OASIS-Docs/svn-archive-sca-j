/*
 *
 * Copyright(C) OASIS(R) 2009,2010. All Rights Reserved.
 * OASIS trademark, IPR and other policies apply.    
 *   
 */
package org.oasisopen.sca.test;

import org.oasisopen.sca.annotation.Remotable;

/**
 * Version of the Service1 interface with a series of declared business faults on operation1
 *
 */
@Remotable
public interface Service1WithFaults {
	
	/**
	 * Method for invoking testcase service
	 * @param input - input parameter(s) as a String
	 * @return - output data as a String
	 * @throws - BusinessFault1, BusinessFault2 - two different exceptions
	 */
	public String operation1 ( String input ) throws BusinessFault1, BusinessFault2;

}
