package com.crm.Baseclass;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

import com.crm.FileUtitlity.ReadFile;
import com.crm.POM.Dashboard;

public class LoginBase {

public static WebDriver driver = null;
	
	@BeforeClass
	public void precondition() throws IOException {
		String browser = ReadFile.propertiesFile("browser");
        String url = ReadFile.propertiesFile("url");

        if (browser.equalsIgnoreCase("chrome")) {
            driver = new ChromeDriver();
        } else if (browser.equalsIgnoreCase("edge")) {
            driver = new EdgeDriver();
        } else if (browser.equalsIgnoreCase("firefox")) {
            driver = new FirefoxDriver();
        }else if(browser.equalsIgnoreCase("safari")) {
			driver = new SafariDriver();
		}
		else {
			driver = new ChromeDriver();
		}

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
        driver.get(url);
    }
	
	@AfterMethod
	public void returnBackToLogin() {
		Dashboard dash = new Dashboard(driver);
		if(driver.getCurrentUrl().contains("dashboard")) {
			dash.getProfile_icon();
			dash.getLogout_option();
		}
	}
	
	@AfterClass
	public void postcondition() {
		driver.quit();
	}
}