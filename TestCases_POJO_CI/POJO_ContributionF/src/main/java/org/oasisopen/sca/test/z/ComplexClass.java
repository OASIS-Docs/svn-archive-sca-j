/*
 *
 * Copyright(C) OASIS(R) 2009,2010. All Rights Reserved.
 * OASIS trademark, IPR and other policies apply.    
 *   
 */
package org.oasisopen.sca.test.z;

/**
 * A Java complex class for use in a service interface
 */
public class ComplexClass {
	
	private String   	value1;
	private int			value2;
	
	public void setValue2(int value2) {
		this.value2 = value2;
	}
	public int getValue2() {
		return value2;
	}
	public void setValue1(String value1) {
		this.value1 = value1;
	}
	public String getValue1() {
		return value1;
	}

}
