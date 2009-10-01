/*
 *
 * Copyright(C) OASIS(R) 2005,2009. All Rights Reserved.
 * OASIS trademark, IPR and other policies apply.    
 *   
 */
package org.oasisopen.sca.test;

import org.oasisopen.sca.annotation.Property;
import org.oasisopen.sca.annotation.Reference;
import org.oasisopen.sca.annotation.Service;

/**
 * Java component implementation with
 * 1 service with interface serviceCallbackImpl,
 * 1 reference (1..1) with interface serviceWithCallbackImpl which has a Callback
 * interface Service3Callback which is implemented by this class
 * reference gets called when service1 operation1 is invoked
 * @author DaveBooz
 *
 */
@Service(serviceCallbackImpl.class)
public class serviceCallbackImpl {
	
	@Property
	public String serviceName = "service1";
	// Reference with an implied multiplicity of (1..1) since required=true is the default
	@Reference
	public serviceWithCallbackImpl reference1 = null;

	public String operation1(String input) {
		String result = reference1.operation1(input);
		return serviceName + " operation1 invoked" + " " + result;
	}
	
	public String callback1( String input ) {
		String output = serviceName + " callback1 invoked";
		return output;
	} // end 

}
