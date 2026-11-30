package base;

import org.openqa.selenium.WebDriver;

import driverFactory.DriverFactory;
import utils.ConfigReader;

public class Base {
   public static  WebDriver driver;
   
  
   public static void setUp() {
	   String browser=ConfigReader.get("browser");
	   String url=(ConfigReader.get("url"));
	   driver=DriverFactory.getDriver(browser);
	   driver.manage().window().maximize();
	   driver.get(url);
   }
   

   public static void tearDown()
   {
	  DriverFactory.quitDriver();
   }
}
