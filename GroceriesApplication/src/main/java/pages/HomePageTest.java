package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePageTest 
{
	public WebDriver driver;
	
	public HomePageTest(WebDriver driver)
	{
		this.driver=driver;
		
		PageFactory.initElements(driver, this);
		
	}
	
	@FindBy(xpath="//a[@data-toggle='dropdown']")
	private WebElement admin;
	@FindBy(xpath="//a[@href='https://groceryapp.uniqassosiates.com/admin/logout'and@class='dropdown-item']")
	private WebElement logout;
	@FindBy(xpath="//a[@href='https://groceryapp.uniqassosiates.com/admin/list-admin' and @class='small-box-footer']")
	private WebElement adminmoreinfo;
	@FindBy(xpath="//a[@href='https://groceryapp.uniqassosiates.com/admin/list-news' and @class='small-box-footer']")
	private WebElement managenewsmoreinfo;
	
	
	public HomePageTest clickAdminButton()
	{
		admin.click();
		return this;
	}
	
	
	public AdminUsersPage clickmoreinfo()
	{
		adminmoreinfo.click();
		return new AdminUsersPage(driver);
	}
	
	public ManageNewsPage clickManageNewsMoreInfo()
	{
		managenewsmoreinfo.click();
		return new ManageNewsPage(driver);
		
	}
	
	public LoginPage clickLogoutButton()
	{
		logout.click();
		return new LoginPage(driver);
	}

}
