/*
 *
 * Copyright(C) OASIS(R) 2009,2010. All Rights Reserved.
 * OASIS trademark, IPR and other policies apply.    
 *   
 */
package org.oasisopen.sca.test;

import org.oasisopen.sca.annotation.*;
import org.oasisopen.sca.test.Service1;


/**
 * Java component implementation
 * 1 service with interface ServiceBadRemotableMethod
 * 0 references
 */
@Service(ServiceBadRemotableMethod.class)
public class serviceBadRemotableMethodImpl implements ServiceBadRemotableMethod {
	
	@Property(required=true)
	public String serviceName = "service1";
	
	public String operation1(String input) {
		return serviceName + " operation1 invoked";
	}

	public String operation2( String input) {
		return serviceName + " operation2 invoked";
	}

}
