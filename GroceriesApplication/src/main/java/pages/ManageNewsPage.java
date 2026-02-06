package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ManageNewsPage 
{
	
   public WebDriver driver;
		
		
	   public ManageNewsPage(WebDriver driver)
		{
			this.driver=driver;
			
			PageFactory.initElements(driver, this);

         }
	   
	     @FindBy(xpath="//a[@class='btn btn-rounded btn-danger' and @href='https://groceryapp.uniqassosiates.com/admin/news/add']")
	     private WebElement managenewsnew;
	     @FindBy(xpath="//textarea[@id='news']")
	     private WebElement news;
	     @FindBy(xpath="//button[@type='submit' and @name='create']")
	     private WebElement newssave;
	     @FindBy(xpath="//a[@class='btn btn-rounded btn-primary' and @onclick='click_button(2)']")
	     private WebElement managenewsmainsearch;
	     @FindBy(xpath="//input[@class='form-control' and @name='un']")
	     private WebElement managenewssearchcontent;
	     @FindBy(xpath="//button[@name='Search']")
	     private WebElement managenewssearch;
	     @FindBy(xpath="//div[@class='alert alert-success alert-dismissible']")
	     private WebElement newsaddalertmessage;
	     @FindBy(xpath="//div[@class='alert alert-success alert-dismissible']")
	     private WebElement newscreatedsuccess;
	     @FindBy(xpath="//a[@class='btn btn-rounded btn-warning']")
	     private WebElement managenewsreset;
	     @FindBy(xpath="//th[normalize-space()='Action']")
	     private WebElement managenewssearchactionassert;
	     @FindBy(xpath="//h1[normalize-space()='Manage News']")
	     private WebElement resetassert;
	     
	     public Boolean isManageNewsPageDisplayed()
	     {
			return resetassert.isDisplayed();
	    	 
	     }
	     
	     
	     public String isActionTextIsDisplayedForManageNewsSearch()
	     {
	    	 return managenewssearchactionassert.getText();
	    	 
	     }
	     
	     
	     
	     public Boolean isNewsCreatedPopDisplayed()
	     {
	    	   return newscreatedsuccess.isDisplayed() ;
	     }
	     
	    
	     
	     public ManageNewsPage clickmanageNewNews()
	     {
	    	   managenewsnew.click();
	    	    return this;
	    	 
	     }
	     
	     public Boolean newsCreationAlertMessage()
	     {
			return newsaddalertmessage.isDisplayed();
	    	 
	     }
	     
	     public ManageNewsPage enterTheNews(String newscontent)
	     {
	    	   news.sendKeys(newscontent);
	    	   return this;
	     }
	     
	     public ManageNewsPage clickManageNewsSave()
	     {
	    	 newssave.click();
	    	 return this;
	     }
	     
	     public ManageNewsPage clickManagenewsMainSearch()
	     {
	    	 managenewsmainsearch.click();
	    	 return this;
	     }
	     
	     public ManageNewsPage enterNewsContent(String newscontent)
	     {
	    	 managenewssearchcontent.sendKeys(newscontent);
	    	 return this;
	     }
	     
	     public ManageNewsPage clickManageNewsSearch()
	     {
	    	 managenewssearch.click();
	    	 return this;
	     }
	     
	     public ManageNewsPage manageNewsReset()
	     {
	    	 managenewsreset.click();
	    	 return this;
	    	 
	     }






}
