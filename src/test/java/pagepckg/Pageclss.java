package pagepckg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Pageclss {
	WebDriver driver;
//	@FindBy(xpath="/html/body/header/div[1]/div/a[1]")
//	WebElement logintab;
	@FindBy(id="ulogin")
	WebElement userName;
	@FindBy(id="upass")
	WebElement password ;
	@FindBy(id="sub_logbtn")
	WebElement loginBtn ;
	public Pageclss(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver,this);
		}
	public void setValues(String username,String passwords)
	{
//	logintab.click();
	userName.sendKeys(username);
	password.sendKeys(passwords);
	}
	public void loginClick()
	{
		loginBtn.click();	
	}
	
	
	

}
