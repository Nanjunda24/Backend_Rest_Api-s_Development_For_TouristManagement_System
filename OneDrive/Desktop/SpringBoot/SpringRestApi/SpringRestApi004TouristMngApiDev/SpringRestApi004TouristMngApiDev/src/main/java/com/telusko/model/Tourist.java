package com.telusko.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Tourist {
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Integer tId;
	
	private String tName ; 
	
	private String tCity;
	
	private String tPackage;
	
	private Double tBudget;
	
	public Tourist() {
		
		
	}
	
	

	public Tourist(Integer tId, String tName, String tCity, String tPackage, Double tBudget) {
		super();
		this.tId = tId;
		this.tName = tName;
		this.tCity = tCity;
		this.tPackage = tPackage;
		this.tBudget = tBudget;
	}



	public Integer getTId() {
		return tId;
	}

	public void setTId(Integer tId) {
		this.tId = tId;
	}

	public String getTName() {
		return tName;
	}

	public void setTName(String tName) {
		this.tName = tName;
	}

	public String getTCity() {
		return tCity;
	}

	public void setTCity(String tCity) {
		this.tCity = tCity;
	}

	public String getTPackage() {
		return tPackage;
	}

	public void setTPackage(String tPackage) {
		this.tPackage = tPackage;
	}

	public Double getTBudget() {
		return tBudget;
	}

	public void setTBudget(Double tBudget) {
		this.tBudget = tBudget;
	}



	@Override
	public String toString() {
		return "Tourist [tId=" + tId + ", tName=" + tName + ", tCity=" + tCity + ", tPackage=" + tPackage + ", tBudget="
				+ tBudget + "]";
	}
	
	
	

}
