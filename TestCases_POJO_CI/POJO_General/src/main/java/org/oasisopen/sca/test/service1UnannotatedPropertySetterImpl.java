/*
 *
 * Copyright(C) OASIS(R) 2005,2009. All Rights Reserved.
 * OASIS trademark, IPR and other policies apply.    
 *   
 */
package org.oasisopen.sca.test;

import java.text.SimpleDateFormat;
import java.util.Date;

import org.oasisopen.sca.annotation.*;
import org.oasisopen.sca.test.Service1;


/**
 * Java component implementation with
 * 1 service with interface Service1,
 * 0 references
 * 1 property with the name "dateProperty"
 * The class has no @Property annotations and no @Reference annotations but it has a setter method
 * which has a parameter which is not typed by an interface which has a @Remotable annotation
 */
@Service(Service1.class)
public class service1UnannotatedPropertySetterImpl implements Service1 {
	
	private String serviceName = "service1";
	private Date theDate = null;

	public String operation1(String input) {
		SimpleDateFormat formatter = new SimpleDateFormat("yyyy.MM.dd HH:mm:ss");

		return serviceName + " operation1 invoked " + formatter.format(theDate);
	}
	
	/**
	 * Setter for a property with the name "serviceName"
	 * @param aServiceName - the service name
	 */
	public void setServiceName( String aServiceName ) {
		serviceName = aServiceName;
	}
	
	/**
	 * Setter for a property with the name "dateProperty"
	 * @param aDate - a date
	 */
	public void setDateProperty( Date aDate ) {
		theDate = aDate;
	}

}
