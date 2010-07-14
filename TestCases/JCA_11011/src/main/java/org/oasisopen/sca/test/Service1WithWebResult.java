/*
 *
 * Copyright(C) OASIS(R) 2005,2009. All Rights Reserved.
 * OASIS trademark, IPR and other policies apply.    
 *   
 */
package org.oasisopen.sca.test;

import javax.jws.WebMethod;
import javax.jws.WebResult;

import org.oasisopen.sca.annotation.Remotable;

/**
 * Version of Service1 interface with @WebResult annotation applied
 *
 */
@Remotable
public interface Service1WithWebResult {
	
	/**
	 * Method for invoking testcase service
	 * @param input - input parameter(s) as a String
	 * @return - output data as a String
	 */
	@WebMethod
    @WebResult(targetNamespace = "", header=true)
	public String operation1( String input );

}
