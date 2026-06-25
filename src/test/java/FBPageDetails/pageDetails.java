package FBPageDetails;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class pageDetails {
	
WebDriver driver;
	
	
	@FindBy(name="username")
	WebElement Name;
	
	@FindBy(name ="password")
	WebElement Password;
	
	@FindBy(id ="submit")
	WebElement Button;

	
	
	public pageDetails(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
		
	}
	public void loginvalidation(String nm , String psw) {
		Name.sendKeys(nm);
		Name.clear();
		Password.sendKeys(psw);
		Password.clear();
		
		
	}
	
	public void  buttonclick() {
		Button.click();
		
	}

}
