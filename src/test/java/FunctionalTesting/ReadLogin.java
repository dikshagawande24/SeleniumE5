package FunctionalTesting;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertTrue;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.SkipException;
import org.testng.annotations.Test;

import com.crm.Baseclass.BaseClass1;
import com.crm.Baseclass.LoginBase;
import com.crm.FileUtitlity.ReadFromExcel;
import com.crm.POM.*;

public class ReadLogin extends LoginBase{
@Test(priority = 0)
public void tc_001() {
	assertEquals(driver.getCurrentUrl(), "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login", "Not in login page");
	Login log = new Login(driver);
	log.getLogin_header();
	log.getOrangeHrm_logo();
}

@Test(priority = 2, dataProvider = "loginData", dataProviderClass = ReadFromExcel.class)
public void tc_002(String username, String password, String expectedResult) {	
	 Login log = new Login(driver);
	 log.getUsername(username);
	 log.getPassword(password);
	 log.getLogin_button();
	 
	 if (expectedResult.equalsIgnoreCase("valid")) {
	     Assert.assertTrue(driver.getCurrentUrl().contains("dashboard"), "Valid login failed"); 
	 } else {
	     Assert.assertTrue(driver.getCurrentUrl().contains("login"), "Invalid login validation failed");
	 }
}

@Test(priority = 1, dataProvider = "loginData", dataProviderClass = ReadFromExcel.class)
public void tc_003(String username, String password, String expectedResult) throws Exception {
	  if (!expectedResult.equalsIgnoreCase("invalid")) {
	        throw new SkipException("Skipping error message check for valid login");
	    }
	    Login log = new Login(driver);
	    log.getUsername(username);
	    log.getPassword(password);
	    log.getLogin_button();
	    Assert.assertTrue(driver.getPageSource().contains("Invalid credentials"),"Error message not displayed for invalid login");
}

@Test
public void tc_004()
}
