package pageObjects;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import io.appium.java_client.android.AndroidDriver;

public class FinalPurchasePage extends BasePage
{
	
	//Constructor
       public FinalPurchasePage(AndroidDriver driver)
       
     {
		super(driver);
	}
       
      //Locators
       
      @FindBy(name = "q")
      WebElement searchbar;
      
      //Actions
      
      public void enterText()
      {
    	  searchbar.sendKeys("Cloudberry QA Automation Bootcamp");
    	  searchbar.sendKeys(Keys.ENTER);
    	  
      }
}


