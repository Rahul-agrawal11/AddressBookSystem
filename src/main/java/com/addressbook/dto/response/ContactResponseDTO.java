package com.addressbook.dto.response;

public class ContactResponseDTO {

	private String firstName;
	private String lastName;
	private String phoneNumber;

	private String message;

	public ContactResponseDTO() {
	}

	public String getFirstName() {
		return firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public String getMessage() {
		return message;
	}

	public String getPhoneNumber() {
		return phoneNumber;
	}

	public void setPhoneNumber(String phoneNumber) {
		this.phoneNumber = phoneNumber;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public void setMessage(String message) {
		this.message = message;
	}

}
