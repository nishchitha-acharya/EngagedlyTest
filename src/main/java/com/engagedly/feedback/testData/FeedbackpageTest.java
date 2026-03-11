package com.engagedly.feedback.testData;

import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.engagedly.feedback.base.TestBase;
import com.engagedly.feedback.pages.FeedbackPage;

import com.engagedly.feedback.pages.HomePage;
import com.engagedly.feedback.pages.LoginPage;
import com.engagedly.feedback.pages.ReuestFeedbackPopup;

public class FeedbackpageTest extends TestBase{
	
	ExtentReports extent = new ExtentReports();
	ExtentSparkReporter spark = new ExtentSparkReporter("ExtentReport.html");
	
	LoginPage loginpage;;
	HomePage homepage;
	FeedbackPage feedbackpage;
	ReuestFeedbackPopup requestfeedbackpopup;
	FeedbackpageTest()
	{
		super();
	}
	
	@BeforeMethod
	public void setup()
	
	{
		
		initialization();
		loginpage = new LoginPage();
		homepage=loginpage.login(prop.getProperty("Email"),prop.getProperty("password"));
		feedbackpage =homepage.feedbacklinkClick();
	
		
	}
	@BeforeTest()
	public void beforetest()
	
	{
		extent.attachReporter(spark);
	}
	@Test()
	
	public void VerifyfeedbackpageTest() throws InterruptedException
	{
		ExtentTest test= extent.createTest("launch browser and check feedbackpage");
		test.log(Status.PASS, "login successful and verifies feedbackpage");
		test.log(Status.FAIL, "Not succes");
		//test.pass("succesful");
		//test.fail("Not suces");
		 Thread.sleep(5000);
		 requestfeedbackpopup= feedbackpage.verifyRequestButtonClick();
	}
	@AfterTest()
	public void aftertest()
	{
		extent.flush();
	}

}
