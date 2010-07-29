/*
 *
 * Copyright(C) OASIS(R) 2005,2009. All Rights Reserved.
 * OASIS trademark, IPR and other policies apply.    
 *   
 */
package org.oasisopen.sca.test;

import javax.jws.WebParam;
import javax.jws.WebService;

import org.oasisopen.sca.annotation.*;
import org.oasisopen.sca.test.Service1;


/**
 * Java component implementation
 * 1 service with interface Service1
 * - method parameter is annotated with @WebParam with @header = "true"
 * 0 references
 *
 * @author MikeEdwards
 *
 */
@WebService(name="Service1")
public class Service1JWSWebParamImpl implements Service1 {
	
	@Property(required=true)
	public String serviceName = "service1";
	
	// Method parameter is marked with @WebParam with @header = true
	public String operation1(@WebParam(header=true) String input) {
		return serviceName + " operation1 invoked";
	}

}
