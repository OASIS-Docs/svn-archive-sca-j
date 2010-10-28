/*
 *
 * Copyright(C) OASIS(R) 2009,2010. All Rights Reserved.
 * OASIS trademark, IPR and other policies apply.    
 *   
 */
package org.oasisopen.sca.test;

import javax.jws.WebService;
import org.oasisopen.sca.test.Service1WS;


/**
 * Java implementation - NOT used as an SCA component implementation, but instead used in the
 * process of generating a WSDL interface through the standard JDK wsgen tool, which follows JAXWS 2.1 rules
 * 1 service with interface Service1WS
 * 0 references
 *
 * Service1WS is a compatible variant of Service1
 */
// Note the presence of the @WebService annotation, which controls the WSDL generation for this class
@WebService
public class service1ImplWS implements Service1WS {
	
	public String serviceName = "service1";
	
	public String operation1(String input) {
		return serviceName + " operation1 invoked";
	}

}
