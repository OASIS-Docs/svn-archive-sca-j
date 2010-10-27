/*
 *
 * Copyright(C) OASIS(R) 2005,2009. All Rights Reserved.
 * OASIS trademark, IPR and other policies apply.    
 *   
 */
package org.oasisopen.sca.test;

import org.oasisopen.sca.annotation.Remotable;

/**
 * A remotable service interface that is not used for a Callback from Service3
 * 1 operation "callback1", string input, string output
 *
 */
@Remotable
public interface Service3BadCallback {
	
	/**
	 * Method 1 for invoking callback service
	 * @param input - input parameter(s) as a String
	 * @return - output data as a String
	 */
	public String callback1( String input );
	
} // end interface
