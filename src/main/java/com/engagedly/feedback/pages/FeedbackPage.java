package com.engagedly.feedback.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.engagedly.feedback.base.TestBase;

public class FeedbackPage extends TestBase{

	

	@FindBy(xpath="//button[@id=\"feedback-rf\"]")
	WebElement requestbtn;
	

	
	public FeedbackPage() {
		PageFactory.initElements(driver, this);
	}
	
	public ReuestFeedbackPopup verifyRequestButtonClick()
	{
	     requestbtn.click();
	     return new ReuestFeedbackPopup();
		
	}
	
}
