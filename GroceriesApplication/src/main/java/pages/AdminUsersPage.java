package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class AdminUsersPage 
{
	
   public WebDriver driver;
	
	
   public AdminUsersPage(WebDriver driver)
	{
		this.driver=driver;
		
		PageFactory.initElements(driver, this);
		
	}
   
   
   @FindBy(xpath="//a[@class='btn btn-rounded btn-danger' and @href='javascript:void(0)']")private WebElement newbutton;
   @FindBy(xpath="//input[@id='username']")private WebElement adminpageusername;
   @FindBy(xpath="//input[@id=\"password\"]")private WebElement adminpagepassword;
   @FindBy(xpath="//select[@id='user_type']")private WebElement adminpageusertype;
   @FindBy(xpath="//button[@type='submit' and @name='Create']")private WebElement adminpagesavebutton;
   @FindBy(xpath="//a[@class='btn btn-rounded btn-primary' and @href='javascript:void(0)']")private WebElement adminpagesearchbutton;
   @FindBy(xpath="//input[@id='un']")private WebElement searchbuttonusername;
   @FindBy(xpath="//select[@id='ut']")private WebElement searchbuttonusertype;
   @FindBy(xpath="//button[@class='btn btn-block-sm btn-danger' and @name='Search']")private WebElement adminpagesearchclick;
   @FindBy(xpath="//div[@class='alert alert-success alert-dismissible']")private WebElement newuseraddedalert;
   @FindBy(xpath="//h4[text()='Admin Users']")private WebElement searchadminusersalert;
   
   
   public String isUserIsAbleToSearchAdminUsers()
   {
	   return searchadminusersalert.getText();
   }
   
   public Boolean isNewUserAddedAlertMessageIsDisplayed()
   {
	   return newuseraddedalert.isDisplayed();
   }
   
   
   public AdminUsersPage clicknewbutton()
   {
	   newbutton.click();
	   return this;
	   
   }
   
   public AdminUsersPage enterUserNameInUsernameField(String username)
   {
	   adminpageusername.sendKeys(username);
	   return this;
	   
   }
   
   public AdminUsersPage enterPasswordInPasswordField(String password)
   {
	   adminpagepassword.sendKeys(password);
	   return this;
   }
   
   public AdminUsersPage enterUsertypeInUserTypeField()
   {
	   Select select=new Select(adminpageusertype);
	   
	   select.selectByIndex(2);
	   return this;
	   
	   
   }
   
   public AdminUsersPage clicksavebutton()
   {
	   adminpagesavebutton.click();
	   return this;
   }
   
  
   public AdminUsersPage clickSearchmainbutton()
   {
	   adminpagesearchbutton.click();
	   return this;
   }
   
   public AdminUsersPage typeUsernameInUsernameField(String usernamevaluesearch)
   {
	   searchbuttonusername.sendKeys(usernamevaluesearch);
	   return this;
	   
   }
   
   public AdminUsersPage selectUsertypeInUserTypeField()
   
   {
	   Select select=new Select(searchbuttonusertype);
	   select.selectByIndex(2);
	   return this;
	   
			   
   }
   
   public AdminUsersPage clickSearchButton()
   {
	   adminpagesearchclick.click();
	   return this;
   }
   
   
   
   
   

}
