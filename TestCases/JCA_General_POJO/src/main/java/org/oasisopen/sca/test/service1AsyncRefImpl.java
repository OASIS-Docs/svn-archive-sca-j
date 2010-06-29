/*
 *
 * Copyright(C) OASIS(R) 2005,2009. All Rights Reserved.
 * OASIS trademark, IPR and other policies apply.    
 *   
 */
package org.oasisopen.sca.test;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

import javax.xml.ws.AsyncHandler;
import javax.xml.ws.Response;

import org.oasisopen.sca.annotation.*;
import org.oasisopen.sca.test.Service1;


/**
 * Java component implementation with
 * 1 service with interface Service1,
 * 1 reference (1..1) with interface Service1
 * reference gets called when service1 operation1 is invoked
 * 
 * The reference is declared with a Java interface that contains all the additional client side
 * asynchronous methods as defined by JAXWS
 */
@Service(Service1.class)
public class service1AsyncRefImpl implements Service1 {
	
	@Property
	public String serviceName = "service1";
	// controls how reference is invoked
	// "sync" = synchronous only
	// "asyncPoll" = asynchronous, polling
	// "asyncCallback" = asynchronous, callback
	@Property(required=false)
	public String invokeMethods = "sync";
	// Reference with an implied multiplicity of (1..1) since required=true is the default
	@Reference
	public Service1WithAsyncMethods reference1 = null;
	
	private CallbackHandler callback = new CallbackHandler();
	private volatile String asyncResponse = null;
	private CountDownLatch theLatch = new CountDownLatch(1);
	private class CallbackHandler implements AsyncHandler<String> {

		public void handleResponse(Response<String> arg0) {
			try {
				asyncResponse = arg0.get();
			} catch (Exception e) {
				// Do nothing (null returned string)
			} // end try
			theLatch.countDown();
		} // end handleResponse
		
	} // end class CallbackHandler

	public String operation1(String input) {
		String result = null;
		
		if( invokeMethods.equals("sync")) {
			result = reference1.operation1(input);
		} // end if
		
		if( invokeMethods.equals("asyncPoll")) {
			// Invoke an async polling method...
			Response<String> theResponse = reference1.operation1Async( input );
			try {
				result = theResponse.get();
			} catch (Exception e) {
				// Do nothing - the null response string deals with the occurrance of an exception
			} // end try
		} // end if
		
		if( invokeMethods.equals("asyncCallback")) {
			Future<?> theFuture = reference1.operation1Async(input, callback);
			if( theFuture == null ) {
				System.out.println("async Callback method returned a null Future");
				result = "No Future returned ";
			} else {
				System.out.println("async Callback method returned a Future: " + theFuture.isDone());
				result = "Future returned ";
			} // end if
			// Wait for the (asynchronous) return of the response data from the invoked service operation
			try {
				theLatch.await(10, TimeUnit.SECONDS);
			} catch (InterruptedException e) {
				// Do nothing
			} // end try
			result += asyncResponse;
		} // end if
		
		return serviceName + " operation1 invoked" + " " + result;
	}

}
