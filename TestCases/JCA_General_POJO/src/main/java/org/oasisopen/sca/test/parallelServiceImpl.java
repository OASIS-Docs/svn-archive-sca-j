/*
 *
 * Copyright(C) OASIS(R) 2005,2009. All Rights Reserved.
 * OASIS trademark, IPR and other policies apply.    
 *   
 */
package org.oasisopen.sca.test;

import org.oasisopen.sca.annotation.*;
import org.oasisopen.sca.test.ParallelService;


/**
 * Java component implementation used to check whether an individual stateless instance
 * ever gets invoked by more than one thread at a time
 * 1 service with interface ParallelService
 * 0 references
 *
 * @author MikeEdwards
 *
 */
@Service(ParallelService.class)
public class parallelServiceImpl implements ParallelService {
	
	@Property
	public String serviceName = "service1";

	public int operation1(String input) {
		int returnValue = 1;
		return returnValue;
	}

}
