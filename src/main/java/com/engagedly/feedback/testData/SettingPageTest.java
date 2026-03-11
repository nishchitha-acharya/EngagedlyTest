package com.engagedly.feedback.testData;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.engagedly.feedback.base.TestBase;
import com.engagedly.feedback.pages.HomePage;
import com.engagedly.feedback.pages.LoginPage;

public class SettingPageTest extends TestBase {
	
	LoginPage loginpage;
	HomePage homepage;
	SettingPageTest()
	{
		super();
	}

	@BeforeMethod
	public void setup() throws InterruptedException
	
	{
		initialization();
		loginpage = new LoginPage();
		homepage=loginpage.login(prop.getProperty("Email"),prop.getProperty("password"));
		Thread.sleep(4000);
		driver.findElement(By.xpath("//div[@class='_eng-sidebarIcon-left bubble-icon-settings-1']")).click();
        driver.findElement(By.xpath("//a[contains(text(),\"User Management\")]")).click();
        driver.findElement(By.xpath("//button[contains(text(),\"Add\")]")).click();
        driver.findElement(By.id("continue")).click();
        
	}
	//@Test()
	//public void isPresent()
	//{
	//	WebElement elm =driver.findElement(By.xpath("//button[contains(text(),\"Add\")]"));
	//	elm.isDisplayed();
	//}
	
    @Test(dataProvider="formDta")
    public void formTest(String FirstName , String LastName, String Email) throws InterruptedException
    {
      // System.out.println(FirstName+LastName+Email);
     WebElement firstname = driver.findElement(By.id("first-name"));
     firstname.sendKeys(FirstName);
     WebElement lastname = driver.findElement(By.id("last-name"));
     lastname.sendKeys(LastName);
     WebElement email = driver.findElement(By.id("email"));
     email.sendKeys(Email);
     Thread.sleep(2000);
     driver.findElement(By.xpath("//div[@class=\"mt-20\"]//button[@id=\"add-user\"]")).click();;
    }
    
    @DataProvider(name ="formDta")
    public Object[][] getData()
    {
    	String getData1[][]= { {"nish","s","nish@teamyogi.com"},
    			{"nish1","s","nish1@teamyogi.com"}
    	};
		return getData1;
    }
}
