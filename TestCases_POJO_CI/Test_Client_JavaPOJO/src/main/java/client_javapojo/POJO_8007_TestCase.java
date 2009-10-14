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
 * Client for POJO_8007_TestCase
 * Tests that intent annotations are correctly merged when they appear at different
 * levels in a Java interface class. PolicySet1 satisfies testIntent3 which is the
 * only intent that should be applicable to the service after the intents in
 * Service5Intents are normalized.
 *
 * This testcase is expected to succeed
 */
public class POJO_8007_TestCase extends BaseJAXWSTestCase {

    protected TestConfiguration getTestConfiguration() {
    	TestConfiguration config = new TestConfiguration();
    	config.testName 		 = this.getClass().getSimpleName().substring(0, 8);
    	config.input 		 	 = "request";
    	config.output[0] 		 = "POJO_8007 request service1 operation1 invoked service2 operation1 invoked";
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
    
} // end class Test_POJO_8007
