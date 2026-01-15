package Page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Loginpage {
	WebDriver driver;
	@FindBy(name="email")WebElement email;
	@FindBy(name="pass")WebElement password;
	@FindBy(name="login")WebElement login;
	public Loginpage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	public void username(String name) {
		email.sendKeys(name);
	}
	public void password(String pass) {
		password.sendKeys(pass);
	}
	public void click(){
	login.click();
	}
	
	

}
