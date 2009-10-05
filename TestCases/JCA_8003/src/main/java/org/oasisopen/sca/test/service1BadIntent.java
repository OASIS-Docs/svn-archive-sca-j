/*
 *
 * Copyright(C) OASIS(R) 2005,2009. All Rights Reserved.
 * OASIS trademark, IPR and other policies apply.    
 *   
 */
package org.oasisopen.sca.test;

import org.oasisopen.sca.annotation.*;
import org.oasisopen.sca.test.Service1;
import org.oasisopen.sca.test.TestIntent2;


/**
 * Java component implementation
 * 1 service with interface Service1
 * 0 references
 *
 * @author MikeEdwards
 *
 */
@Service(Service1.class)
public class service1BadIntent implements Service1 {
	
	@TestIntent2
	public String someField = null;
	
	@Property(required=true)
	public String serviceName = "service1";
	
	public String operation1(String input) {
		return serviceName + " operation1 invoked";
	}

}
