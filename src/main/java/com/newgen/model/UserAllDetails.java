package com.newgen.model;

import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "Ng_AccountOpening")
public class UserAllDetails {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;

	// Basic Details
	@JsonProperty("fullName")
	private String fullName;
	@JsonProperty("emailId")
	private String emailId;
	@JsonProperty("mobileNumber")
	private String mobileNumber;

	// Authentication & Documents
	@JsonProperty("authType")
	private String authType;
	@JsonProperty("uaeResident")
	private String uaeResident;
	@JsonProperty("emiratesIdFront")
	private String emiratesIdFront;
	@JsonProperty("emiratesIdBack")
	private String emiratesIdBack;
	@JsonProperty("passport")
	private String passport;
	@JsonProperty("signature")
	private String signature;

	// Account Info
	@JsonProperty("selectedAccountType")
	private String selectedAccountType;
	@JsonProperty("selectedAccountProduct")
	private String selectedAccountProduct;

	// Address
	@JsonProperty("emirate")
	private String emirate;
	@JsonProperty("street")
	private String street;
	@JsonProperty("building")
	private String building;
	@JsonProperty("buildingNumber")
	private String buildingNumber;
	@JsonProperty("officeNumber")
	private String officeNumber;
	@JsonProperty("poBox")
	private String poBox;
	@JsonProperty("addressName")
	private String addressName;

	// FACTA & CRS
	@JsonProperty("isUSPerson")
	private String isUSPerson;
	@JsonProperty("taxResidency")
	@Column(length = 2048)
	private String taxResidency;
	@JsonProperty("passportName")
	private String passportName;
	@JsonProperty("otherNationality")
	private String otherNationality;
	@JsonProperty("uaeResidency")
	private String uaeResidency;

	// Employment Info
	@JsonProperty("employmentType")
	private String employmentType;
	@JsonProperty("monthlySalary")
	private String monthlySalary;
	@JsonProperty("politicallyExposed")
	private String politicallyExposed;

	// Financial
	@JsonProperty("overseasTransfer")
	private String overseasTransfer;
	@JsonProperty("userProfile")
	private String userProfile;
	@JsonProperty("incomingTransactions")
	private String incomingTransactions;
	@JsonProperty("incomingAmount")
	private String incomingAmount;
	@JsonProperty("outgoingTransactions")
	private String outgoingTransactions;
	@JsonProperty("outgoingAmount")
	private String outgoingAmount;
	@JsonProperty("incomingStatement")
	private String incomingStatement;
	@JsonProperty("outgoingStatement")
	private String outgoingStatement;
}