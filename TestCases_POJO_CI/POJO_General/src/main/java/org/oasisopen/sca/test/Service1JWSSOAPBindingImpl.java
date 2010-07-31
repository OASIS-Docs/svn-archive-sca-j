/*
 *
 * Copyright(C) OASIS(R) 2009,2010. All Rights Reserved.
 * OASIS trademark, IPR and other policies apply.    
 *   
 */
package org.oasisopen.sca.test;

import javax.jws.WebService;
import javax.jws.soap.SOAPBinding;

import org.oasisopen.sca.annotation.*;
import org.oasisopen.sca.test.Service1;


/**
 * Java component implementation
 * 1 service with interface "Service1" indicated via a JAXWS @WebService annotation
 * 0 references
 * 
 * Class has a @SOAPBinding annotation
 */
@WebService(name="Service1")
@SOAPBinding
// Note that this implementation does not claim to implement the "Service1" interface, but the actual
// method offered does match the "Service1" interface
public class Service1JWSSOAPBindingImpl {
	
	@Property(required=true)
	public String serviceName = "service1";
	
	public String operation1(String input) {
		return serviceName + " operation1 invoked";
	}

}
