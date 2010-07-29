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
 * Client for POJO_8028_TestCase
 * Tests that an implementation class with a javax.jws.WebService annotation and no @Service annotation has a component type 
 * with a <service/> element with @name set to the name property on the @WebService annotation and an <interface.java/> 
 * subelement with the @interface attribute set ot the fully qualified name of the implementation class
 */
public class POJO_8028_TestCase extends BaseJAXWSTestRunner {

    protected TestConfiguration getTestConfiguration() {
    	TestConfiguration config = new TestConfiguration();
    	config.testName 		 = "POJO_8028";
    	config.input 		 	 = "request";
    	config.output[0] 		 = "POJO_8028 request service1 operation1 invoked 2002.09.13 09:00:00 2010.10.28 23:05:13";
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
    
} // end class Test_POJO_8028
