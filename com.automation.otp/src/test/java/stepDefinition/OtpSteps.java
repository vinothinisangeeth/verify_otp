package stepDefinition;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import base.Base;
import driverFactory.DriverFactory;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import pages.Page;

public class OtpSteps {
	WebDriver driver;
	Page otpPage;
	
	@Before
	public void setUp() {
		Base.setUp();
		driver=Base.driver;
		otpPage=new Page(Base.driver);
	}
	
	@Given("User navigate to the portal")
	public void userNavigateToThePortal() {
		By otpCard=By.xpath("(//a[text()='Try it out'])[5]");
		WebDriverWait wait =new WebDriverWait(Base.driver,Duration.ofSeconds(15));
		WebElement tryItOutBtn=wait.until(ExpectedConditions.visibilityOfElementLocated(otpCard));
		JavascriptExecutor js = (JavascriptExecutor) Base.driver;
		js.executeScript("window.scrollBy(0,500);");
		
		try {
			Thread.sleep(500);
		}catch(InterruptedException e){
			e.printStackTrace();
			
		}
		WebElement btn=Base.driver.findElement(otpCard);
		JavascriptExecutor jsClick=(JavascriptExecutor) driver;
		jsClick.executeScript("arguments[0].click();",btn);
		otpPage=new Page(Base.driver);

	}	    
	    
	
	@Given("User enters the email as {string}")
	public void userEntersTheEmailAs(String email) {
		otpPage.enteremail(email);
	    
	    
	}
	@Given("User clicks on the sendotp button")
	public void userClicksOnTheSendotpButton() {
		otpPage.clickSendOtp();
	    
	    
	}
	@Given("User enters the otp as {string}")
	public void userEntersTheOtpAs(String otp) {
	    otpPage.enterOtp(otp);
	    
	}
	@When("User cliks on the verify otp button")
	public void userCliksOnTheVerifyOtpButton() {
	    otpPage.clickVerify();
	    
	}
	@Then("User logged into a secure area successfull")
	public void userLoggedIntoASecureAreaSuccessfull() {
		WebDriverWait wait=new WebDriverWait(Base.driver,Duration.ofSeconds(15));
		boolean isRedirected=wait.until(ExpectedConditions.urlContains("/secure"));
		Assert.assertTrue(isRedirected,"Failed to redirect to /secure. Current url:"+Base.driver.getCurrentUrl());

	      
	}
	
	@After
	public void closeBrowser() {
		Base.tearDown();
	}


}
