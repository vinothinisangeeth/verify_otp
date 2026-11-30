package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Page {
	WebDriver driver;
	WebDriverWait wait;
	
	//Constructor
	public Page(WebDriver driver)
	{
		this.driver=driver;
		this.wait=new WebDriverWait(driver,Duration.ofSeconds(15));
	}
	
	//Loctors
	By email=By.id("email");
	By sendotpbtn=By.id("btn-send-otp");
	By otpField=By.id("otp");
	By verifyotpBtn=By.id("btn-send-verify");
	
	private void jsClick(By locator) {
		WebElement btn=wait.until(ExpectedConditions.presenceOfElementLocated(locator));
		JavascriptExecutor js=(JavascriptExecutor) driver;
		js.executeScript("arguments[0].scrollIntoView({block:'center'});", btn);
		js.executeScript("arguments[0].click();",btn);

		
	}
	
	//Actions
	public void enteremail(String userEmail) {
		wait.until(ExpectedConditions.visibilityOfElementLocated(email)).sendKeys(userEmail);
	}
	
	public void clickSendOtp() {
		jsClick(sendotpbtn);
	}
	public void enterOtp(String otp) {
		wait.until(ExpectedConditions.visibilityOfElementLocated(otpField)).sendKeys(otp);
	}
	public void clickVerify() {
		jsClick(verifyotpBtn);
		
			}
}
