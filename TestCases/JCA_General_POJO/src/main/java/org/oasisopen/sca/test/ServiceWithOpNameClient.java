/*
 *
 * Copyright(C) OASIS(R) 2009,2010. All Rights Reserved.
 * OASIS trademark, IPR and other policies apply.    
 *   
 */
package org.oasisopen.sca.test;

import javax.jws.WebService;
import javax.jws.WebMethod;

import org.oasisopen.sca.annotation.Remotable;

/**
 * ServiceWithOpName service interface
 * - a variant which uses the operation name specified in the @WebMethod annotation of ServiceWithOpName.java
 */
@WebService
@Remotable
public interface ServiceWithOpNameClient {
	
	/**
	 * Method for invoking testcase service
	 * @param input - input parameter(s) as a String
	 * @return - output data as a String
	 */
	public String opA( String input );
	
}
