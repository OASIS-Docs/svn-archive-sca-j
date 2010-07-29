/*
 * Copyright(C) OASIS(R) 2009,2010. All Rights Reserved.
 * OASIS trademark, IPR and other policies apply.    
 */
package client_javapojo;

import org.junit.Test;
import org.junit.Ignore;

import client.BaseJAXWSTestRunner;
import client.TestConfiguration;
import testClient.TestInvocation;

/**
 * Client for POJO_8029_TestCase
 * Tests that an implementation class with a javax.jws.WebService annotation and no @Service annotation, where the 
 * @EndpointInterface annotation property is set to the name of a Java interface class, has a component type with a 
 * <service/> element with @name set to the name property on the @WebService annotation and an <interface.java/> 
 * subelement with the @interface attribute set to the value of the EndpointInterface property
 */
public class POJO_8029_TestCase extends BaseJAXWSTestRunner {

    protected TestConfiguration getTestConfiguration() {
    	TestConfiguration config = new TestConfiguration();
    	config.testName 		 = "POJO_8029";
    	config.input 		 	 = "request";
    	config.output[0] 		 = "POJO_8029 request service1 operation1 invoked";
    	config.composite 		 = "Test_" + config.testName + ".composite";
    	config.testServiceName 	 = "TestClient";
    	config.contributionNames = new String[] { "POJO_General" };
    	config.serviceInterface  = TestInvocation.class;
    	return config;
    }
    
    /**
     * Dummy method to ensure that things work with JUnit 3 eg within Eclipse Ganymede
     */
    @Ignore
    @Test
    public void testFoo() throws Exception {  	
    }
    
} // end class Test_POJO_8029
