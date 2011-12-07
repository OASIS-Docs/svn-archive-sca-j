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
 * 1 service with interface Service1
 * 0 references
 *
 * Has a constructor with all parameters annotated with @Property or with @Reference
 *
 */
@Service(Service1.class)
public class service1AnnotatedParameterConstructorImpl implements Service1 {
	
	String constructorMessage = null;
	
	/**
	 * No-arg constructor, unannotated
	 */
	public service1AnnotatedParameterConstructorImpl() {
		constructorMessage = " no-arg constructor was invoked";
	}
	
	/**
	 * Unannotated constructor with random arguments
	 * @param string1
	 * @param string2
	 */
	public service1AnnotatedParameterConstructorImpl( String string1, String string2 ) {
		constructorMessage = " unannotated constructor was invoked";
	}
	
	/**
	 * Constructor with no @Constructor annotation, but with all parameters annotated with
	 * either @Property or with @Reference
	 * @param serviceName
	 */
	public service1AnnotatedParameterConstructorImpl( @Property(name="serviceName") String serviceName ) {
		this.serviceName = serviceName;
		constructorMessage = " fullAnnotated constructor was invoked";
	}

	public String serviceName = "service1";
	
	public String operation1(String input) {
		return serviceName + " operation1 invoked" + constructorMessage;
	}

}
