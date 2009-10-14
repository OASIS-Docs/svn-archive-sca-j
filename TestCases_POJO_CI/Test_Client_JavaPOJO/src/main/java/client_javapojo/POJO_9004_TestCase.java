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
 * Client for POJO_9004_TestCase
 * Tests that if an invocation of the getServiceReference() method of the RequestContext API 
 * is made during the execution of a Java business method of a callback, then the method 
 * returns a ServiceReference object that represents the callback that was invoked
 */
public class POJO_9004_TestCase extends BaseJAXWSTestCase {

    protected TestConfiguration getTestConfiguration() {
    	TestConfiguration config = new TestConfiguration();
    	config.testName 		 = this.getClass().getSimpleName().substring(0, 8);
    	config.input 		 	 = "request";
    	config.output[0] 		 = "POJO_9004 request serviceComposite1 operation1 invoked" +
    	                           " callbackService operation1 invoked" + 
    	                           " serviceComposite1 callback1 invoked" + 
    	                           " ServiceReference obtained:" + 
    	                           " serviceComposite1 check callback1 invoked";
    	config.composite 		 = "Test_" + config.testName + ".composite";
    	config.testServiceName 	 = "TestClient";
    	config.contributionNames = new String[] { "POJO_General" + _Lang };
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
    
} // end class Test_POJO_9004
