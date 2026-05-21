package web.service;

import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

/**
 * Selenium functional tests for the /reg registration endpoint.
 *
 * PRE-REQUISITES:
 *   1. MyServer must be running on port 8082.
 *   2. chromedriver must exist at CHROMEDRIVER_PATH below.
 *   3. register.html (the NEW 8-field version) must exist at REGISTER_PAGE_URL.
 *
 * @author Student
 */
public class RegistrationSeleniumTest {

	// === UPDATE THESE TWO PATHS FOR YOUR MACHINE ============================
	private static final String CHROMEDRIVER_PATH =
			"/Users/vansh/chromedriver-mac-x64/chromedriver";
	private static final String REGISTER_PAGE_URL =
			"file:/Users/vansh/sit333/7.2D/7.1P-resources/pages/register.html";
	// =======================================================================

	private WebDriver driver;

	private void sleep(long sec) {
		try {
			Thread.sleep(sec * 1000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}

	@Before
	public void setUp() {
		System.setProperty("webdriver.chrome.driver", CHROMEDRIVER_PATH);
		driver = new ChromeDriver();
		driver.navigate().to(REGISTER_PAGE_URL);
		sleep(2);

		// Sanity-check: confirm the NEW 8-field register.html is loaded.
		try {
			driver.findElement(By.id("username"));
		} catch (NoSuchElementException e) {
			System.err.println("ERROR: register.html at " + REGISTER_PAGE_URL
					+ " does NOT contain the 'username' field. "
					+ "Update REGISTER_PAGE_URL or replace the file.");
			throw e;
		}
	}

	@After
	public void tearDown() {
		if (driver != null) {
			driver.quit();
		}
	}

	/** Type into a regular text/password input. */
	private void setField(String id, String value) {
		WebElement ele = driver.findElement(By.id(id));
		ele.clear();
		ele.sendKeys(value);
	}

	/**
	 * Set <input type="date"> reliably.
	 *
	 * Setting .value via JS alone is not enough on Chrome - the date is held
	 * internally but does NOT get submitted with the form unless a 'change'
	 * event fires. We set the value AND dispatch the events that Chrome
	 * expects from a real user interaction.
	 */
	private void setDateField(String id, String isoDate) {
		WebElement ele = driver.findElement(By.id(id));
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript(
				"arguments[0].value = arguments[1];"
				+ "arguments[0].dispatchEvent(new Event('input', { bubbles: true }));"
				+ "arguments[0].dispatchEvent(new Event('change', { bubbles: true }));",
				ele, isoDate);
	}

	private void fillForm(String fname, String lname, String username,
			String passwd, String email, String phone,
			String address, String dob) {
		setField("fname", fname);
		setField("lname", lname);
		setField("username", username);
		setField("passwd", passwd);
		setField("email", email);
		setField("phone", phone);
		setField("address", address);
		setDateField("dob", dob);
	}

	private void submitForm() {
		WebElement submit = driver.findElement(By.cssSelector("[type=submit]"));
		submit.submit();
		sleep(3);
	}

	/** FT-01: Valid registration -> page title becomes "success". */
	@Test
	public void testRegistrationSuccess() {
		fillForm("Jane", "Doe", "janedoe", "Secret123",
				"jane.doe@example.com", "0412345678",
				"1 Main St, Melbourne", "1995-04-12");
		submitForm();

		String title = driver.getTitle();
		System.out.println("FT-01 page title: " + title);
		Assert.assertEquals("success", title);
	}

	/** FT-02: Invalid email -> page title becomes "fail". */
	@Test
	public void testRegistrationFailsOnInvalidEmail() {
		fillForm("Jane", "Doe", "janedoe", "Secret123",
				"not-an-email", "0412345678",
				"1 Main St, Melbourne", "1995-04-12");
		submitForm();

		String title = driver.getTitle();
		System.out.println("FT-02 page title: " + title);
		Assert.assertEquals("fail", title);
	}

	/** FT-03: Password too short -> page title becomes "fail". */
	@Test
	public void testRegistrationFailsOnShortPassword() {
		fillForm("Jane", "Doe", "janedoe", "abc",
				"jane.doe@example.com", "0412345678",
				"1 Main St, Melbourne", "1995-04-12");
		submitForm();

		String title = driver.getTitle();
		System.out.println("FT-03 page title: " + title);
		Assert.assertEquals("fail", title);
	}

	/** FT-04: Missing first name -> page title becomes "fail". */
	@Test
	public void testRegistrationFailsOnMissingFirstName() {
		fillForm("", "Doe", "janedoe", "Secret123",
				"jane.doe@example.com", "0412345678",
				"1 Main St, Melbourne", "1995-04-12");
		submitForm();

		String title = driver.getTitle();
		System.out.println("FT-04 page title: " + title);
		Assert.assertEquals("fail", title);
	}
}