/*
 *
 * Copyright(C) OASIS(R) 2005,2009. All Rights Reserved.
 * OASIS trademark, IPR and other policies apply.    
 *   
 */
package org.oasisopen.sca.test;

import org.oasisopen.sca.annotation.*;
import org.oasisopen.sca.test.Service1;
import org.oasisopen.sca.test.PropagatesTransaction;


/**
 * Java component implementation
 * 1 service with interface Service1
 * 1 reference (1..1) with interface Service1
 * reference gets called when service1 operation1 is invoked
 *
 * Reference field has a @Requires attribute applied to it, containing the "propagatesTransaction" intent
 */
@Service(Service1.class)
@Requires(PropagatesTransaction.PROPAGATESTRANSACTION)
public class service1WithRefIntentImpl implements Service1 {
	
	@Property
	public String serviceName = "service1";
	// Reference with an implied multiplicity of (1..1) since required=true is the default
	@Reference
	public Service1 reference1 = null;
	
	public String operation1(String input) {
		String result = reference1.operation1(input);
		return serviceName + " operation1 invoked" + " " + result;
	}

}
