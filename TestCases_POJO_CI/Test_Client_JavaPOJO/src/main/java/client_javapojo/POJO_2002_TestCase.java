/*
 * Copyright(C) OASIS(R) 2005,2009. All Rights Reserved.
 * OASIS trademark, IPR and other policies apply.    
 */
package client_javapojo;

import org.junit.Test;
import org.junit.Ignore;

import client.BaseJAXWSTestCase;
import client.TestConfiguration;
import testClient.TestInvocation;

/**
 * Client for POJO_2002_TestCase
 * Tests that a Java POJO implementation can define a service interface using a Java class
 */
public class POJO_2002_TestCase extends BaseJAXWSTestCase {

    protected TestConfiguration getTestConfiguration() {
    	TestConfiguration config = new TestConfiguration();
    	config.testName 		 = "POJO_2002";
    	config.input 		 	 = "request";
    	config.output[0] 		 = "POJO_2002 request service1 parallel service invocation successful";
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
    
} // end class Test_POJO_2002
