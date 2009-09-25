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
 * 1 reference (1..1) with interface ParallelService
 * The reference gets called multiple times in parallel when service1 operation1 is invoked
 *
 */
@Service(Service1.class)
public class parallelServiceClientImpl implements Service1 {
	
	@Property
	public String serviceName = "service1";
	// Reference with an implied multiplicity of (1..1) since required=true is the default
	@Reference
	public ParallelService reference1 = null;

	public String operation1(String input) {
		int parallelResult = reference1.operation1(input);
		return serviceName + " operation1 invoked";
	}

}
