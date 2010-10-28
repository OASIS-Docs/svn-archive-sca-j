/*
 *
 * Copyright(C) OASIS(R) 2009,2010. All Rights Reserved.
 * OASIS trademark, IPR and other policies apply.    
 *   
 */
package org.oasisopen.sca.test.JAXB;

import javax.xml.bind.annotation.XmlType;

/**
 * A JAXB annotated complex class that is used in a service interface
 */
@XmlType(name="Class1Type")
public class JAXB_Class1 {
	
	String	textData;
	Float	numericData;
	int[]	arrayData;
	
	public String getTextData() {
		return textData;
	}
	public void setTextData(String textData) {
		this.textData = textData;
	}
	public Float getNumericData() {
		return numericData;
	}
	public void setNumericData(Float numericData) {
		this.numericData = numericData;
	}
	public int[] getArrayData() {
		return arrayData;
	}
	public void setArrayData(int[] arrayData) {
		this.arrayData = arrayData;
	}

} // end class JAXB_Class1
