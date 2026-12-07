
package com.careplus.patient.exception;

import java.time.LocalDateTime;

public record ApiErrors(

		LocalDateTime timestamp,

		int statusCode,

		String message,

		String error) {
}
