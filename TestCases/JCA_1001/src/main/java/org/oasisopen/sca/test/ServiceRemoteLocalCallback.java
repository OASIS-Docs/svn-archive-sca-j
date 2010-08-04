/*
 *
 * Copyright(C) OASIS(R) 2009, 2010. All Rights Reserved.
 * OASIS trademark, IPR and other policies apply.    
 *   
 */
package org.oasisopen.sca.test;


/**
 * A remotable service interface used for a Callback
 * from ServiceRemoteLocal - marked local
 * @author MikeEdwards
 *
 */
public interface ServiceRemoteLocalCallback {
	
	/**
	 * Method 1 for invoking callback service
	 * @param input - input parameter(s) as a String
	 * @return - output data as a String
	 */
	public String callback1( String input );
	
} // end interface
