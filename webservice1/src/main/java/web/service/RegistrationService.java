package web.service;

import java.util.regex.Pattern;

/**
 * Business logic to handle registration functions.
 *
 * Validates incoming user details and reports success/failure with a reason.
 *
 * @author Student
 */
public class RegistrationService {

	// Simple email regex - good enough for unit/functional testing.
	private static final Pattern EMAIL_PATTERN =
			Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");

	// DoB expected as yyyy-mm-dd (matches HTML input type="date").
	private static final Pattern DOB_PATTERN =
			Pattern.compile("^\\d{4}-\\d{2}-\\d{2}$");

	// Phone: digits only, 8-15 digits (covers most international formats).
	private static final Pattern PHONE_PATTERN =
			Pattern.compile("^\\d{8,15}$");

	/**
	 * Validates and registers a new user.
	 *
	 * @return true if all fields pass validation; false otherwise.
	 */
	public static boolean register(
			String fName, String lName, String username, String password,
			String email, String phone, String address, String dob) {

		System.out.println("[RegistrationService] Attempting to register: " + username);

		// Rule 1: required fields must not be null or blank.
		if (isBlank(fName) || isBlank(lName) || isBlank(username)
				|| isBlank(password) || isBlank(email) || isBlank(phone)
				|| isBlank(address) || isBlank(dob)) {
			System.out.println("Registration failed: missing required field");
			return false;
		}

		// Rule 2: password must be at least 6 characters.
		if (password.length() < 6) {
			System.out.println("Registration failed: password too short");
			return false;
		}

		// Rule 3: email must match a valid pattern.
		if (!EMAIL_PATTERN.matcher(email).matches()) {
			System.out.println("Registration failed: invalid email format");
			return false;
		}

		// Rule 4: phone must be 8-15 digits.
		if (!PHONE_PATTERN.matcher(phone).matches()) {
			System.out.println("Registration failed: invalid phone number");
			return false;
		}

		// Rule 5: DoB must be yyyy-mm-dd.
		if (!DOB_PATTERN.matcher(dob).matches()) {
			System.out.println("Registration failed: invalid DoB format");
			return false;
		}

		// All checks passed - print confirmation (in a real system this
		// is where we'd persist the user to a database).
		System.out.println("Registration succeeded for: " + username);
		System.out.println("  First name : " + fName);
		System.out.println("  Last name  : " + lName);
		System.out.println("  Email      : " + email);
		System.out.println("  Phone      : " + phone);
		System.out.println("  Address    : " + address);
		System.out.println("  DoB        : " + dob);
		return true;
	}

	private static boolean isBlank(String s) {
		return s == null || s.trim().isEmpty();
	}
}