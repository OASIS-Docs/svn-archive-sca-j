/*
 *
 * Copyright(C) OASIS(R) 2005,2009. All Rights Reserved.
 * OASIS trademark, IPR and other policies apply.    
 *   
 */
package org.oasisopen.sca.test;

import org.oasisopen.sca.annotation.*;

/**
 * Java component implementation
 * 1 service with interface org.oasisopen.sca.test.Service1
 * 1 service with interface org.oasisopen.sca.test2.Service1
 * 0 references
 *
 * The two interfaces are distinct but have the same simple name, which is not valid
 * according to the SCA Java CAA specification
 */
@Service({org.oasisopen.sca.test.Service1.class, org.oasisopen.sca.test2.Service1.class})
public class duplicateSimpleNamesImpl implements org.oasisopen.sca.test.Service1, org.oasisopen.sca.test2.Service1 {

	@Property
	public String serviceName = "service1";
	
	public String operation1(String input) {
		return serviceName + " operation1 invoked";
	}

	public String operation2(String input) {
		return serviceName + " operation1 of org.oasisopen.sca.test2.Service1 invoked";
	}

}
