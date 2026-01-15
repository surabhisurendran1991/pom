package Rediffpage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class Rediffpage {
	WebDriver driver;
	@FindBy(name="name6b95b84a")WebElement name ;
	@FindBy(name="login6b95b84a")WebElement  email;
	@FindBy(name="btnchkavail6b95b84a")WebElement availability;
	@FindBy(name="passwd6b95b84a")WebElement  password;
	@FindBy(name="confirm_passwd6b95b84a")WebElement confirmpassword ;
	@FindBy(name="DOB_Day6b95b84a")WebElement day ;
	@FindBy(name="DOB_Month6b95b84a")WebElement  month;
	@FindBy(name="DOB_Year6b95b84a")WebElement year ;
	@FindBy(name="gender6b95b84a")WebElement gender;
	@FindBy(name="country6b95b84a")WebElement  country;
	@FindBy(name="city6b95b84a")WebElement  city;
	@FindBy(name="altemail6b95b84a")WebElement  alternateemail;
	
	
	public Rediffpage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	public void fullname(String fname) {
	name.sendKeys(fname);
	}
	public void mailid(String mail) {
		email.sendKeys(mail);
		}

	public void check() {
		availability.click();;
		}

	public void pass(String psw) {
		password.sendKeys(psw);
		}

	public void cpass(String cpsw) {
		confirmpassword.sendKeys(cpsw);
		}

	public void dday() {
		Select drop=new Select(day);
		drop.selectByIndex(1);
		}

	public void mmonth() {
		Select drop =new Select(month);
		drop.selectByIndex(2);
		}

	public void yyear() {
		Select drop=new Select(year);
		 drop.selectByIndex(3);
		}

	public void ggender (){
		gender.click();;
		}

	public void ccountry (){
		Select drop=new Select(country);
		drop.selectByIndex(0);
		}

	public void ccity() {
		Select drop=new Select(city);
		drop.selectByIndex(10);
		
		}
	public void Aemail(String altemail) {
		alternateemail.sendKeys(altemail);
		}



}
