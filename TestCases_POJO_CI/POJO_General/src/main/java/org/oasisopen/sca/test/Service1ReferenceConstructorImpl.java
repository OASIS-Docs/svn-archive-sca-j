/*
 *
 * Copyright(C) OASIS(R) 2009, 2010. All Rights Reserved.
 * OASIS trademark, IPR and other policies apply.    
 *   
 */
package org.oasisopen.sca.test;

import org.oasisopen.sca.annotation.*;
import org.oasisopen.sca.test.Service1;


/**
 * Java component implementation with
 * 1 service with interface Service1
 * 1 reference (1..1) with interface Service1, set via a constructor parameter
 * reference gets called when service1 operation1 is invoked
 *
 */
@Service(Service1.class)
public class Service1ReferenceConstructorImpl implements Service1 {
	
	@Property
	public String serviceName = "service1";
	// Reference with an implied multiplicity of (1..1) since required=true is the default
	private Service1 reference1 = null;
	
	/**
	 * Constructor with a parameter which is a Reference...
	 * @param aReference
	 */
	public Service1ReferenceConstructorImpl( @Reference(name="reference1") Service1 aReference ) {
		reference1 = aReference;
	}

	public String operation1(String input) {
		String result = reference1.operation1(input);
		return serviceName + " operation1 invoked" + " " + result;
	}

} 
