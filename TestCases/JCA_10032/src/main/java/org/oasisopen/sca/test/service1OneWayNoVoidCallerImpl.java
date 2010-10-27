/*
 *
 * Copyright(C) OASIS(R) 2005,2009. All Rights Reserved.
 * OASIS trademark, IPR and other policies apply.    
 *   
 */
package org.oasisopen.sca.test;

import org.oasisopen.sca.annotation.*;
import org.oasisopen.sca.test.Service1;


/**
 * Java component implementation with
 * 1 service with interface Service1,
 * 1 reference (1..1) with interface ServiceOneWayNoVoid
 * - reference OneWay operation gets called first when service1 operation1 is invoked
 * - then reference request/response operation gets called
 */
@Service(Service1.class)
public class service1OneWayNoVoidCallerImpl implements Service1 {
	
	@Property
	public String serviceName = "service1";
	// Reference with an implied multiplicity of (1..1) since required=true is the default
	@Reference
	public ServiceOneWayNoVoid reference1 = null;

	public String operation1(String input) {
		// First invoke the OneWay operation
		reference1.operation2("testInvoke");
		
		// Second invoke the request/response operation
		String result = reference1.operation1(input);
		return serviceName + " operation1 invoked" + " " + result;
	}

}
