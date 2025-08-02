package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
	WebDriver driver;
	
	private By userIdField = By.name("email");
	private By passwordField = By.name("password");
	private By loginButton = By.xpath("//button[normalize-space()='Log In']");
	private By eyeIcon = By.className("passowrd-visible");
	private By errorMessage = By.xpath("//div[@class='invalid-credential-div']");
	
	public LoginPage(WebDriver driver) {
		this.driver = driver;
	}
	
	public void enterUserId(String userId) {
		driver.findElement(userIdField).sendKeys(userId);
	}
	
	public void enterPassword(String passWord) {
		driver.findElement(passwordField).sendKeys(passWord);
	}
	
	public void clickLogin() {
		driver.findElement(loginButton).click();
	}
	
	public boolean isLoginButtonEnabled() {
		return driver.findElement(loginButton).isEnabled();
	}
	
	public boolean isPasswordMasked() {
		return driver.findElement(passwordField).getAttribute("type").equals("password");
	}
	
	public void togglePasswordVisibility() {
		driver.findElement(eyeIcon).click();
	}
	
	public String getErrorMessage() {
		return driver.findElement(errorMessage).getText();
	}
	
	public boolean isElementPresent(By Locator) {
		return driver.findElements(Locator).size() > 0;
	}
	
}
