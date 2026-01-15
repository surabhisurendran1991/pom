package FACEBOOK;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import Base.BeforeTest;
import io.github.bonigarcia.wdm.WebDriverManager;

public class Facebooktest {
	WebDriver driver;
	@BeforeTest
	public void start() {
		WebDriverManager.chromedriver() .setup();
		driver=new ChromeDriver();
		driver.get("https://www.facebook.com/r.php/");
	}
	@Test
	public void test() {
		Signup page =new Signup(driver);
		page.username("abc");
		page.surname("efg");
		page.dday();
		page.mmonth();
		page.yyear();
		page.ggender();
		page.number("00000");
		page.Ppassword("123");
		page.button();
		String str=page.button();
		String expect="sign up";
		Assert.assertEquals(str, expect);
		
	}
	@Test
	public void test2() {
		Facebooklogin page2 =new  Facebooklogin(driver); 
		page2.username("abc");
		page2.ppassword("456");
		page2.text();
		String a=page2.text();
		String expect="login";
		Assert.assertEquals(a, expect);
		
	}
	


}
