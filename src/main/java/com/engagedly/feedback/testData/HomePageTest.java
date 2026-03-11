package com.engagedly.feedback.testData;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import com.engagedly.feedback.base.TestBase;
import com.engagedly.feedback.pages.FeedbackPage;
import com.engagedly.feedback.pages.HomePage;
import com.engagedly.feedback.pages.LoginPage;

public class HomePageTest extends TestBase {
	
	LoginPage loginpage;
	HomePage homepage;
	FeedbackPage feedbackpage;
	HomePageTest()
	{
		super();
	}
	
	@BeforeMethod
	public void setup()
	
	{
		initialization();
		loginpage = new LoginPage();
		homepage=loginpage.login(prop.getProperty("Email"),prop.getProperty("password"));
		
	}
	
	@Test(priority=1)
	public void Verifyfeedbacklinkvisibility() throws InterruptedException {
		 Thread.sleep(5000);
		Assert.assertTrue(homepage.FeedbackLink());
	}
	@Test(priority=2)
	public void Verifyfeebcklinktest() throws InterruptedException
	{
		 Thread.sleep(6000);
		 feedbackpage= homepage.feedbacklinkClick();
	}
	
}
