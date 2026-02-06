package testScript;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import constants.Constant;
import mainProject.Base;
import pages.HomePageTest;
import pages.LoginPage;
import utility.ExcelUtility;

public class LoginTest extends Base 

{
	   HomePageTest home;

	   @Test(priority = 1, description = "User is trying to login with valid credentials", groups = { "Smoke" })
	   public void verifyUserLoginWithValidCredentials() throws IOException
	    
	   {
		
		LoginPage loginpage = new LoginPage(driver);

		String usernamevalue = ExcelUtility.getStringData(0, 0, "LoginSheet");
		String passwordvalue = ExcelUtility.getStringData(0, 1, "LoginSheet");

		loginpage.enterUserNameInUserNameField(usernamevalue).enterPasswordInPasswordField(passwordvalue);
		
		home=loginpage.clickSigninInSigninField();

		Boolean b = loginpage.isDashBoardDisplayed();
		Assert.assertTrue(b,Constant.VALUECREDENTIALERROR );
	
	}

	
	
	    @Test(priority = 2, description = "User is trying to login with invalid credentials",retryAnalyzer=retry.Retry.class)
	    public void verifyUserLoginWithInvalidCredentials() throws IOException 
	   
	    {
		
		LoginPage loginpage = new LoginPage(driver);

		String usernamevalue = ExcelUtility.getStringData(1, 0, "LoginSheet");
		String passwordvalue = ExcelUtility.getStringData(1, 1, "LoginSheet");

		loginpage.enterUserNameInUserNameField(usernamevalue).enterPasswordInPasswordField(passwordvalue).clickSigninInSigninField();

		//Boolean expected = true; //Alert window should show ; ie Display true
		//Boolean actual = loginpage.isLoginAlertDisplayed();

		//Assert.assertEquals(actual, expected, "user is able to login with invalid credentials");
		Assert.assertTrue( loginpage.isLoginAlertDisplayed(), Constant.INVALIDCREDENTIALERROR);


	}

	
	    @Test(priority = 4, groups = {"Smoke" }, description = "User is trying to login with valid UserId and Invalid Password")
	    public void verifyUserLoginWithValidUserIdAndInvalidPassword() throws IOException 
	
	 {

		LoginPage loginpage = new LoginPage(driver);

		String usernamevalue = ExcelUtility.getStringData(2, 0, "LoginSheet");
		String passwordvalue = ExcelUtility.getStringData(2, 1, "LoginSheet");

		loginpage.enterUserNameInUserNameField(usernamevalue).enterPasswordInPasswordField(passwordvalue).clickSigninInSigninField();

		String actual = loginpage.rmartSupermarket();
		String expected = "7rmart supermarket";
		Assert.assertEquals(actual, expected, Constant.INVALIDPASSWORD);

	}

	
	
	@Test(priority = 3, description = "User is trying to login with Invalid UserId and valid password",groups= {"Smoke"},dataProvider="loginProvider")
	public void verifyUserLoginWithInvalidUserIdAndValidPassword(String usernamevalue,String passwordvalue) throws IOException 
	
	{
		LoginPage loginpage = new LoginPage(driver);

		//String usernamevalue = ExcelUtility.getStringData(3, 0, "LoginSheet");
	   //String passwordvalue = ExcelUtility.getStringData(3, 1, "LoginSheet");

		loginpage.enterUserNameInUserNameField(usernamevalue).enterPasswordInPasswordField(passwordvalue).clickSigninInSigninField();

		String actual = loginpage.rmartSupermarket();
		String expected = "7rmart supermarket";
		Assert.assertEquals(actual, expected, Constant.INVALIDUSERID);

	}
	
	
	
	@DataProvider(name = "loginProvider")
	public Object[][] getDataFromDataProvider() throws IOException {

	return new Object[][] { new Object[] { "admin", "admin22" }, new Object[] { "admin123", "123" },
	// new Object[] {ExcelUtility.getStringData(3,
	// 0,"Login"),ExcelUtility.getStringData(3,1 ,"Login")}
	};
	
	}

}
