package utility;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

public class PageUtility 
{
	 WebDriver driver = null;

	public void selectDragDropWithValue(WebElement element, String value) {
		Select object = new Select(element);
		object.selectByValue(value);
	}
	
	
	public void selectDragDropWithVisibleText(WebElement element, String value)
	{
		Select object = new Select(element);
		object.selectByVisibleText(value);

    }
	
	public void javascriptclick(WebElement element, String value) 
	{
	
	JavascriptExecutor js = (JavascriptExecutor)driver;//(casting interface name in bracket)
	js.executeScript("arguments[0].click();", value);
	
	 }
	
	public void verifyRightClick()
	
	{
		Actions actions=new Actions(driver);
		actions.contextClick(null).build().perform();
	}
	

	public void verifyRadioButton()
	{
		WebElement radiobutton = null;
		radiobutton.click();
		
	}



}

