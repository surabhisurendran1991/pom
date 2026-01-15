package FACEBOOK;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class Signup {
	WebDriver driver;
	@FindBy(name="firstname")WebElement  Firstname;
	@FindBy(name="lastname")WebElement  lastname;
	@FindBy(name="birthday_day")WebElement  day;
	@FindBy(name="birthday_month")WebElement  month;
	@FindBy(name="birthday_year")WebElement year ;
	@FindBy(name="sex")WebElement gender ;
	@FindBy(name="reg_email__")WebElement  mobile;
	@FindBy(name="reg_passwd__")WebElement  password;
	@FindBy(xpath = "//button[text()='Sign Up']") WebElement sign;
	public  Signup(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	public void username(String name) {
		Firstname.sendKeys(name);
	}
	public void surname(String Lname) {
		lastname.sendKeys(Lname);
	}
	public void dday() {
		Select drop=new Select(day);
		drop.selectByIndex(1);
	}
	public void mmonth() {
		Select drop=new Select(month);
		drop.selectByIndex(2);
	}
	public void yyear() {
		Select drop=new Select(year);
		drop.selectByIndex(3);
	}
	public void ggender() {
		gender.click();
	}
	public void number(String Mnumber) {
		mobile.sendKeys(Mnumber);
	}
	public void Ppassword(String pass) {
		password.sendKeys(pass);
	}
	public String button() {
		return sign.getText();
		
	}
	
	
	
	}
	
	



