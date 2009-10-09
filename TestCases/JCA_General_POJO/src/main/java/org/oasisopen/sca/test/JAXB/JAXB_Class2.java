/*
 *
 * Copyright(C) OASIS(R) 2005,2009. All Rights Reserved.
 * OASIS trademark, IPR and other policies apply.    
 *   
 */
package org.oasisopen.sca.test.JAXB;

import java.math.BigDecimal;
import java.util.Date;

import javax.xml.bind.annotation.XmlType;

/**
 * A JAXB annotated complex class that is used in a service interface
 */
@XmlType(name="Class2Type")
public class JAXB_Class2 {
	
	Date		dateData;
	BigDecimal	decimalData;
	String		stringData;
	
	public String getStringData() {
		return stringData;
	}
	public void setStringData(String stringData) {
		this.stringData = stringData;
	}
	public Date getDateData() {
		return dateData;
	}
	public void setDateData(Date dateData) {
		this.dateData = dateData;
	}
	public BigDecimal getDecimalData() {
		return decimalData;
	}
	public void setDecimalData(BigDecimal decimalData) {
		this.decimalData = decimalData;
	}
	
}
