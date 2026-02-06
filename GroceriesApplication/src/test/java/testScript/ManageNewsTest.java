package testScript;

import static org.testng.Assert.assertEquals;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import constants.Constant;
import mainProject.Base;
import pages.HomePageTest;
import pages.LoginPage;
import pages.ManageNewsPage;
import utility.ExcelUtility;

public class ManageNewsTest extends Base 

{
	HomePageTest home;
	ManageNewsPage managenewspage;

	
	@Test(description="User is trying to add news")
	public void verifyUserIsAbleToAddNewsSuccessfully() throws IOException 
	{
		
		
		LoginPage loginpage = new LoginPage(driver);

		String usernamevalue = ExcelUtility.getStringData(0, 0, "LoginSheet");
		String passwordvalue = ExcelUtility.getStringData(0, 1, "LoginSheet");

		loginpage.enterUserNameInUserNameField(usernamevalue).enterPasswordInPasswordField(passwordvalue);
	    
		home=loginpage.clickSigninInSigninField();

		managenewspage=home.clickManageNewsMoreInfo();

		
		String newscontent = ExcelUtility.getStringData(0, 0, "ManageNewsSheet");
		
		managenewspage.clickmanageNewNews().enterTheNews(newscontent).clickManageNewsSave();
		
		Assert.assertTrue(managenewspage.isNewsCreatedPopDisplayed(),Constant.ADDNEWS);
		
	
		}

	@Test(description="User is trying to search the news")
	public void verifyUserIsAbleToSearchTheNewsSuccessfully() throws IOException 
	{
		
		
		LoginPage loginpage = new LoginPage(driver);

		String usernamevalue = ExcelUtility.getStringData(0, 0, "LoginSheet");
		String passwordvalue = ExcelUtility.getStringData(0, 1, "LoginSheet");

		loginpage.enterUserNameInUserNameField(usernamevalue).enterPasswordInPasswordField(passwordvalue);
	    
		home=loginpage.clickSigninInSigninField();

		
	    managenewspage=home.clickManageNewsMoreInfo();

		
		String newscontent = ExcelUtility.getStringData(0, 0, "NewsSearch");
		
		managenewspage.clickManagenewsMainSearch().enterNewsContent(newscontent).clickManageNewsSearch();
		
		String actual=managenewspage.isActionTextIsDisplayedForManageNewsSearch();
		String expected="Action";
		Assert.assertEquals(actual, expected,Constant.SEARCHNEWS);
		

	}
	
	@Test
	public void verifyUserIsAbleToResetThePage() throws IOException
	{
		
		
		LoginPage loginpage = new LoginPage(driver);

		String usernamevalue = ExcelUtility.getStringData(0, 0, "LoginSheet");
		String passwordvalue = ExcelUtility.getStringData(0, 1, "LoginSheet");

		loginpage.enterUserNameInUserNameField(usernamevalue).enterPasswordInPasswordField(passwordvalue);
		
		home=loginpage.clickSigninInSigninField();
		
		
		managenewspage=home.clickManageNewsMoreInfo();
		
		
		managenewspage.manageNewsReset();
		
	   Assert.assertTrue(managenewspage.isManageNewsPageDisplayed(),Constant.RESET);
		
		
	}

}
