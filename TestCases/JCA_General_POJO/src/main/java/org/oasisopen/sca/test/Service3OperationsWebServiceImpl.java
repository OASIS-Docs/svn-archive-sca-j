/*
 *
 * Copyright(C) OASIS(R) 2009,2010. All Rights Reserved.
 * OASIS trademark, IPR and other policies apply.    
 *   
 */
package org.oasisopen.sca.test;

import javax.jws.WebService;

import org.oasisopen.sca.annotation.Property;

/**
 * Java component implementation with
 * 1 service with interface Service3Operations, but declared through an @WebService annotation
 * 0 references 
 *
 */
@WebService( name="Service3Operations", endpointInterface="org.oasisopen.sca.test.Service3Operations.java")
public class Service3OperationsWebServiceImpl {

	@Property
	public String serviceName = "service1";
	
	public String operation1(String input) {
		return serviceName + " operation1 invoked";
	}

	public String operation2(String input) {
		return serviceName + " operation2 invoked";
	}

	public String operation3(String input) {
		return serviceName + " operation3 invoked";
	}

} // end class Service3OperationsWebServiceImpl
