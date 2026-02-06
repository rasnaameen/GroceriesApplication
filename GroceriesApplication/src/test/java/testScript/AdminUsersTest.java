package testScript;

import static org.testng.Assert.assertTrue;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import constants.Constant;
import mainProject.Base;
import pages.AdminUsersPage;
import pages.HomePageTest;
import pages.LoginPage;
import utility.ExcelUtility;
import utility.RandomDataUtility;

public class AdminUsersTest extends Base
{
	HomePageTest home;
	AdminUsersPage adminusers;
	
	
	
	@Test(description="User is trying to add a new user")
	public void verifyUserIsAbleToAddNewUser() throws IOException
	{
		LoginPage loginpage=new LoginPage(driver);
		
		String usernamevalue=ExcelUtility.getStringData(0, 0, "LoginSheet");
		String passwordvalue=ExcelUtility.getStringData(0, 1, "LoginSheet");
		
		
	    loginpage.enterUserNameInUserNameField(usernamevalue).enterPasswordInPasswordField(passwordvalue);
		
	    home=loginpage.clickSigninInSigninField();
		
		
	    adminusers=home.clickmoreinfo();
		
		
		
		
		
		//String username=ExcelUtility.getStringData(0, 0, "AdminUsersSheet");
		//String password=ExcelUtility.getStringData(0, 1, "AdminUsersSheet");
		
		
		RandomDataUtility randomdatautility=new RandomDataUtility();
		
		String username=randomdatautility.gettingRandomUsername();
		String password=randomdatautility.gettingRandomPassword();
	    
		
		
		
		adminusers.clicknewbutton().enterUserNameInUsernameField(username).enterPasswordInPasswordField(password).enterUsertypeInUserTypeField().clicksavebutton();
		
		Assert.assertTrue(adminusers.isNewUserAddedAlertMessageIsDisplayed(),Constant.ADDNEWUSER);
		
		}
	
	
	
	   @Test(description="User is trying to search the admin users")
	    public void verifyUserIsAbleToSearchAdminUsersSuccessfully() throws IOException
	  
	   {
		  
		    LoginPage loginpage=new LoginPage(driver);
			
			String usernamevalue=ExcelUtility.getStringData(0, 0, "LoginSheet");
			String passwordvalue=ExcelUtility.getStringData(0, 1, "LoginSheet");
			
			
			
			loginpage.enterUserNameInUserNameField(usernamevalue).enterPasswordInPasswordField(passwordvalue);
		   
			home=loginpage.clickSigninInSigninField();
			
			adminusers=home.clickmoreinfo();
			
			
			
			
			String usernamevaluesearch=ExcelUtility.getStringData(0, 0, "AdminUsersSheet");
			
			adminusers.clickSearchmainbutton().typeUsernameInUsernameField(usernamevaluesearch).selectUsertypeInUserTypeField().clickSearchButton();
			
			
			String expected="Admin Users";
		    String actual=adminusers.isUserIsAbleToSearchAdminUsers();
		    Assert.assertEquals(actual, expected,Constant.SEARCHUSER);
		    
			
		   }
	
	
              }
