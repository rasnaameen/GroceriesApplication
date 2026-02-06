package testScript;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import constants.Constant;
import mainProject.Base;
import pages.HomePageTest;
import pages.LoginPage;
import utility.ExcelUtility;

public class HomeTest extends Base

{
	@Test(description="User is trying to logout")
	public void verifyUserIsAbleToSuccessfullyLogout() throws IOException
	
	{
		HomePageTest home;
		
		LoginPage loginpage=new LoginPage(driver);
		
		String usernamevalue=ExcelUtility.getStringData(0, 0, "LoginSheet");
		String passwordvalue=ExcelUtility.getStringData(0, 1, "LoginSheet");
		
		
		
		loginpage.enterUserNameInUserNameField(usernamevalue).enterPasswordInPasswordField(passwordvalue);
		
		home=loginpage.clickSigninInSigninField();
		
		home.clickAdminButton();
	    
		loginpage=home.clickLogoutButton();
		
		
		String actual="7rmart supermarket";
		String expected=loginpage.rmartSupermarket();
		Assert.assertEquals(actual, expected, Constant.LOGOUT);
		
		
		}
	

           }
