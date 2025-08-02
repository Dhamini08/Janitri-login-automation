package tests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;

public class LoginTest extends BaseTest {
	
	@Test
	public void testLoginButtonDisabledWhenFieldsAreEmpty() {
		LoginPage loginPage = new LoginPage(driver);
		Assert.assertTrue(loginPage.isLoginButtonEnabled(), "Login Button should be disabled when fields are empty");
	}
	
	@Test
	public void testPasswordMaskedButton() {
		LoginPage loginPage = new LoginPage(driver);
		Assert.assertTrue(loginPage.isPasswordMasked(), "Password should be masked");
		loginPage.togglePasswordVisibility();
		Assert.assertFalse(loginPage.isPasswordMasked(), "Password should be visible after toggle ");
	}
	
	@Test
	public void testInvalidLoginShowErrorMessage() throws InterruptedException {
		LoginPage loginPage = new LoginPage(driver);
		loginPage.enterUserId("invalidusername");
		loginPage.enterPassword("invalidpassword");
		loginPage.clickLogin();
		Thread.sleep(2000);
		String errorMsg = loginPage.getErrorMessage();
		System.out.println("Captured Error: " +errorMsg);
		Assert.assertTrue(errorMsg.length() > 0, "Error Message should be displayed");
	}
	
	@Test
	public void testElementsPresence() {
		LoginPage loginPage = new LoginPage(driver);
	    Assert.assertTrue(loginPage.isElementPresent(By.name("email")), "USERID field should be present");
	    Assert.assertTrue(loginPage.isElementPresent(By.name("password")), "Password field should be present");
	    Assert.assertTrue(loginPage.isElementPresent(By.xpath("//button[normalize-space()='Log In']")), "Login Button should be present");
	    Assert.assertTrue(loginPage.isElementPresent(By.className("passowrd-visible")), "EyeIcon should be present");
	    
	}
	

}
