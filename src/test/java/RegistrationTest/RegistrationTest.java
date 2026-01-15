package RegistrationTest;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import RegistrationPage.RegistrationPage;
import io.github.bonigarcia.wdm.WebDriverManager;

public class RegistrationTest {
	@BeforeTest

WebDriver driver;

public void start() {
	WebDriverManager.chromedriver() .setup();
	driver=new ChromeDriver();
	driver.get("https://demo.automationtesting.in/Register.html");
	driver.manage().window().maximize();
}


	

	@Test(priority = 0)
	public void test() {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		RegistrationPage page=new RegistrationPage(driver);
		page.Name("abc");
		page.lastname("xy");
		page.Address("street12");
		page.Phone("1233445");
		page.Gender();
		page.Hobby();
		page.Language("english");
		page.Skills(5);
		page.Country(2);
		page.scountry(2);
		page.Year(5);
		page.Month(2);
		page.Day(1);
		page.Password("123");
		page.spassword("890");
		page.button();
	}


}
