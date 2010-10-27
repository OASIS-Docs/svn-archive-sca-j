/*
 *
 * Copyright(C) OASIS(R) 2005,2009. All Rights Reserved.
 * OASIS trademark, IPR and other policies apply.    
 *   
 */
package org.oasisopen.sca.test;

import org.oasisopen.sca.annotation.OneWay;
import org.oasisopen.sca.annotation.Remotable;

/**
 * ServiceOneWayNoVoid service interface
 * 2 operations:
 * - operation2 an incorrect OneWay method, string input, string output
 * - "operation1" a Request/Response method, string input, string output
 */
@Remotable
public interface ServiceOneWayNoVoid {
	
	/**
	 * Request/Response method for invoking testcase service
	 * @param input - input parameter as a String
	 * @return - output data as a String
	 */
	public String operation1( String input );
	
	/**
	 * OneWay method for invoking testcase service
	 * @param input - input parameter as a String
	 * @return - output data as a String
	 */
	@OneWay
	public String operation2( String input );

}
