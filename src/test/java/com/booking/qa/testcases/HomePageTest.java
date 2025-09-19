package com.booking.qa.testcases;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.booking.qa.base.TestBase;
import com.booking.qa.pages.HomePage;
import com.booking.qa.pages.SingleRoomPage;

public class HomePageTest extends TestBase{
	HomePage homePage; 
	SingleRoomPage singleRoomPage;
	
	public HomePageTest() {
		super();
	}
	
	@BeforeMethod
	public void setup() {
		initialization();
		homePage = new HomePage();
	}

	@Test(priority=1)
	public void TC_homePageTitlecheck() {
		String title = homePage.validatePageTitle();
		Assert.assertEquals(title, "Restful-booker-platform demo");
	}

//TC2 (User clicks on `Book Now` button placed on a hero)	
	@Test(priority=2)
	public void TC_clicksBookNowbtn() {
		singleRoomPage = homePage.ClickSingleRBookNowBtn();
	}

	
	

	
	@AfterMethod
	public void tearDown() {
		driver.quit();
	}
		
		
		
		
		
		
	}
	
	
	
