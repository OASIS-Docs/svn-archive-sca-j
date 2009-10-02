/*
 *
 * Copyright(C) OASIS(R) 2005,2009. All Rights Reserved.
 * OASIS trademark, IPR and other policies apply.    
 *   
 */
package org.oasisopen.sca.test;

import org.oasisopen.sca.annotation.Callback;
import org.oasisopen.sca.annotation.Property;
import org.oasisopen.sca.annotation.Service;

/**
 * Java component implementation
 * 1 service with interface service3WithCallbackImpl
 * 1 callback using interface Service3Callback
 * 0 references
 *
 * @author DaveBooz
 *
 */
@Service(serviceWithCallbackImpl.class)
@Callback(JCA3013Service3Callback.class)
public class serviceWithCallbackImpl {
	
	@Property
	public String serviceName = "service3";
	@Callback
	public JCA3013Service3Callback callback;

	/**
	 * Service operation which also invokes an operation on the callback
	 */
	public String operation1(String input) {
		String callbackResult = callback.callback1("callback");
		return serviceName + " operation1 invoked" + " " + callbackResult;
	}

} // end class
