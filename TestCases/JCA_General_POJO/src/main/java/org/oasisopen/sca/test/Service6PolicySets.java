/*
 *
 * Copyright(C) OASIS(R) 2005,2009. All Rights Reserved.
 * OASIS trademark, IPR and other policies apply.    
 *   
 */
package org.oasisopen.sca.test;

import org.oasisopen.sca.annotation.Remotable;
import org.oasisopen.sca.test.Constants;
import org.oasisopen.sca.annotation.PolicySets;

/**
 * A test service interface
 * @author Dave Booz
 *
 */
@Remotable
@PolicySets({Constants.POLICYSET1})
public interface Service6PolicySets {
	
	/**
	 * Method for invoking testcase service
	 * @param input - input parameter(s) as a String
	 * @return - output data as a String
	 */
	@PolicySets({Constants.POLICYSET2})
	public String operation1( String input );

}
