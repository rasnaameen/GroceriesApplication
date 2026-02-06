package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import utility.WaitUtility;

public class LoginPage 
{
	
	
	public WebDriver driver;
	
	public LoginPage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
		
	}
	
	@FindBy(xpath="//input[@placeholder='Username']")private WebElement username;
	@FindBy(xpath="//input[@placeholder='Password']")private WebElement password;
	@FindBy(xpath="//button[@type='submit']")private WebElement signin;
	@FindBy(xpath="//p[text()='Dashboard']")private WebElement Dashboard;
	@FindBy(xpath="//b[text()='7rmart supermarket']")private WebElement rmartsupermarket;
	
	@FindBy(xpath="//div[@class='alert alert-danger alert-dismissible']") private WebElement invalidLoginAlertMessage;
	
	
	WaitUtility waitutility=new WaitUtility();//wait utility application..object creation and called in signin field
	
	
	
	
	
	public LoginPage enterUserNameInUserNameField(String usernamevalue)
	{
		username.sendKeys(usernamevalue);
		return this;
	}
	
	public LoginPage enterPasswordInPasswordField(String passwordvalue)
	{
		password.sendKeys(passwordvalue);
		return this;
		
	}
	
	public HomePageTest clickSigninInSigninField()
	{
		waitutility.waitUntilElementToBeClickable(driver, signin);
		signin.click();
		return new HomePageTest(driver);
		
	}
	
    public Boolean isLoginAlertDisplayed() {
		
		return invalidLoginAlertMessage.isDisplayed();
	}
	
	public Boolean isDashBoardDisplayed()
	{
		return Dashboard.isDisplayed();
		
	}
	
	public String rmartSupermarket()
	{
		return rmartsupermarket.getText();
		
	}
	
	

}
