package com.auto.test;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.auto.base.BaseTest;
import com.auto.pages.LoginPage;

public class LoginTaste extends BaseTest{

	@Test
	public void testValidLogin() {
		
		LoginPage loginPage = new LoginPage(driver);
		loginPage.enterUsername("admin@yourstore.com");
		loginPage.enterPassword("admin");
		loginPage.clickLogin();
		
		System.out.println("Title of the page is : " +driver.getTitle());
        Assert.assertEquals(driver.getTitle(),"Dashboard / nopCommerce administration");
	}
}