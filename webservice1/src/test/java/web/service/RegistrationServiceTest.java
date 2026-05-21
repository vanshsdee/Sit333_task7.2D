package web.service;

import org.junit.Assert;
import org.junit.Test;

/**
 * Unit tests for RegistrationService.
 *
 * These tests are written from a developer point-of-view: they exercise
 * the business logic directly, without involving the HTTP layer or browser.
 *
 * @author Student
 */
public class RegistrationServiceTest {

	// --- Valid baseline used to construct each test case ------------------
	private static final String F_NAME   = "Jane";
	private static final String L_NAME   = "Doe";
	private static final String USERNAME = "janedoe";
	private static final String PASSWORD = "Secret123";
	private static final String EMAIL    = "jane.doe@example.com";
	private static final String PHONE    = "0412345678";
	private static final String ADDRESS  = "1 Main St, Melbourne";
	private static final String DOB      = "1995-04-12";

	/**
	 * Test 1: Happy path — all fields valid, registration must succeed.
	 */
	@Test
	public void testRegisterSuccess() {
		boolean result = RegistrationService.register(
				F_NAME, L_NAME, USERNAME, PASSWORD,
				EMAIL, PHONE, ADDRESS, DOB);
		Assert.assertTrue("Valid input should register successfully", result);
	}

	/**
	 * Test 2: Missing first name — must be rejected.
	 */
	@Test
	public void testRegisterFailsWhenFirstNameBlank() {
		boolean result = RegistrationService.register(
				"", L_NAME, USERNAME, PASSWORD,
				EMAIL, PHONE, ADDRESS, DOB);
		Assert.assertFalse("Blank first name should be rejected", result);
	}

	/**
	 * Test 3: Null username — must be rejected.
	 */
	@Test
	public void testRegisterFailsWhenUsernameNull() {
		boolean result = RegistrationService.register(
				F_NAME, L_NAME, null, PASSWORD,
				EMAIL, PHONE, ADDRESS, DOB);
		Assert.assertFalse("Null username should be rejected", result);
	}

	/**
	 * Test 4: Password shorter than 6 chars — must be rejected.
	 */
	@Test
	public void testRegisterFailsWhenPasswordTooShort() {
		boolean result = RegistrationService.register(
				F_NAME, L_NAME, USERNAME, "abc",
				EMAIL, PHONE, ADDRESS, DOB);
		Assert.assertFalse("Short password should be rejected", result);
	}

	/**
	 * Test 5: Malformed email (no '@') — must be rejected.
	 */
	@Test
	public void testRegisterFailsWhenEmailInvalid() {
		boolean result = RegistrationService.register(
				F_NAME, L_NAME, USERNAME, PASSWORD,
				"not-an-email", PHONE, ADDRESS, DOB);
		Assert.assertFalse("Invalid email should be rejected", result);
	}

	/**
	 * Test 6: Phone contains letters — must be rejected.
	 */
	@Test
	public void testRegisterFailsWhenPhoneInvalid() {
		boolean result = RegistrationService.register(
				F_NAME, L_NAME, USERNAME, PASSWORD,
				EMAIL, "phone123", ADDRESS, DOB);
		Assert.assertFalse("Non-numeric phone should be rejected", result);
	}

	/**
	 * Test 7: DoB in wrong format (dd/mm/yyyy instead of yyyy-mm-dd).
	 */
	@Test
	public void testRegisterFailsWhenDobFormatWrong() {
		boolean result = RegistrationService.register(
				F_NAME, L_NAME, USERNAME, PASSWORD,
				EMAIL, PHONE, ADDRESS, "12/04/1995");
		Assert.assertFalse("Wrong DoB format should be rejected", result);
	}
}