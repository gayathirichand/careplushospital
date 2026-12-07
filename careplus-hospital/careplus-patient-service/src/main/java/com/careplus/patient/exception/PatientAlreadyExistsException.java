package com.careplus.patient.exception;

public class PatientAlreadyExistsException extends RuntimeException
{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public PatientAlreadyExistsException() {
		super();
	}

	public PatientAlreadyExistsException(String message) {
		super(message);
	}

}
