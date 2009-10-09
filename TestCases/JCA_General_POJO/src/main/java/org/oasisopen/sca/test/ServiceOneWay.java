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
 * ServiceOneWay service interface
 * This interface has 2 methods
 * - a OneWay method
 * - a Request/Response method
 */
@Remotable
public interface ServiceOneWay {
	
	/**
	 * Request/Response method for invoking testcase service
	 * @param input - input parameter as a String
	 * @return - output data as a String
	 */
	public String operation1( String input );
	
	/**
	 * OneWay method for invoking testcase service
	 * @param input - input parameter as a String
	 */
	@OneWay
	public void inonly1( String input );

}
