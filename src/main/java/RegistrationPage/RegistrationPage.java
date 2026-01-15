package RegistrationPage;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class RegistrationPage {
	WebDriver driver;
	@FindBy(xpath = "//input[@placeholder='First Name']") WebElement name;
	@FindBy(xpath="//input[@placeholder='Last Name']")WebElement Lname;
	@FindBy(xpath="//textarea[@ng-model='Adress']")WebElement address;
	@FindBy(xpath = "//input[@type='email']")WebElement email;
	@FindBy(xpath = "//input[@type='tel']")WebElement phone;
	@FindBy(xpath = "//input[@value='FeMale']")WebElement gender;
	@FindBy(xpath = "//input[@value='Cricket']")WebElement hobby;
    @FindBy(xpath = "//div[@id='msdd']")WebElement language;
    @FindBy(xpath="//select[@id='Skills']")WebElement skills;
    @FindBy(xpath="//select[@id='countries']") WebElement country;
    @FindBy(xpath="//span[@role='combobox']") WebElement Scountry;
    @FindBy(xpath="//select[@id='yearbox']") WebElement year;
    @FindBy(xpath="//select[@placeholder='Month']") WebElement month;
    @FindBy(xpath="//select[@id='daybox']") WebElement day;
    @FindBy(xpath="//input[@id='firstpassword']")WebElement password;
    @FindBy(xpath="//input[@id='secondpassword']")WebElement Spassword;
    @FindBy(xpath = "//button[text()=' Submit ']") WebElement submit;
	   public RegistrationPage(WebDriver driver) { 
	
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	 public void Name( String nam){
			name.sendKeys(nam);;
	 }
	public void lastname(String lnam) {
		Lname.sendKeys(lnam);
	}
	public void Address(String add) {
		address.sendKeys(add);
	}
	public void Phone(String ph) {
		phone.sendKeys(ph);
	}
	
	public void Gender() {
		gender.click();;
	}
	
	public void Hobby() {
		hobby.click();
	}
	
	public void Language(String lang) {
		language.sendKeys(lang);
	}
	
	public void Skills(int index) {
		Select a=new Select(skills);
				a.selectByIndex( index);
	}
	public void  Country(int index1) {
		Select b=new Select(country);
		b.selectByIndex( index1);
}
	public void  scountry(int index2) {
		Select c=new Select(Scountry);
		c.selectByIndex( index2);
}
	public void  Year(int index3) {
		Select d=new Select(year);
		d.selectByIndex( index3);
}
	public void  Month(int index4) {
		Select e=new Select(month);
		e.selectByIndex( index4);
}
	public void Day(int index5) {
		Select f=new Select(day);
		f.selectByIndex( index5);
}
	
	
	public void Password(String psw) {
		password.sendKeys(psw);
	}
	
	public void spassword(String spsw) {
		Spassword.sendKeys(spsw);
	}
	
	
	public void button(){
		WebDriverWait wait= new WebDriverWait(driver, Duration.ofSeconds(20));
		wait.until(ExpectedConditions.elementToBeClickable(submit));
	submit.click();
	}
	
	}
	



