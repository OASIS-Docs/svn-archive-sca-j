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
 * Client for POJO_9005_TestCase
 * Tests that for an <implementation.java/> element in a composite file that specifies the name of a Java POJO 
 * class in its @class attribute, where a Java class of that fully qualified name exists a) in the same 
 * contribution (A) as the composite file b) in two other contributions in the Domain (B & C), both of which 
 * export the namespace of the Java class and where contribution A has a classpath declaration in the archive 
 * manifest of Contribution A which references the class in Contribution A, that the Java class is loaded from 
 * Contribution A.
 */
public class POJO_9005_TestCase extends BaseJAXWSTestCase {

    protected TestConfiguration getTestConfiguration() {
    	TestConfiguration config = new TestConfiguration();
    	config.testName 		 = this.getClass().getSimpleName().substring(0, 8);
    	config.testName 		 = "POJO_9005";
    	config.input 		 	 = "request";
    	config.output[0] 		 = "POJO_9005 request service1 operation1 invoked" +
    	                           " ContributionA";
    	config.composite 		 = "Test_" + config.testName + ".composite";
    	config.testServiceName 	 = "TestClient";
    	config.contributionNames = new String[] { "POJO_9005", "POJO_ContributionB", "POJO_ContributionC", "POJO_General" };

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
    
} // end class Test_POJO_9005
