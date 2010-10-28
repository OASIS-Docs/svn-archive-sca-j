/*
 *
 * Copyright(C) OASIS(R) 2009,2010. All Rights Reserved.
 * OASIS trademark, IPR and other policies apply.    
 *   
 */
package org.oasisopen.sca.test;

import org.oasisopen.sca.annotation.Callback;
import org.oasisopen.sca.annotation.Remotable;

/**
 * A bi-directional service interface with callback interface Service3Callback
 * - 1 operation "operation3", string input, string output
 */
@Remotable
@Callback(Service3Callback.class)
public interface Service3WithCallback {
	
	/**
	 * Method for invoking testcase service
	 * @param input - input parameter(s) as a String
	 * @return - output data as a String
	 */
	public String operation3( String input );

}
