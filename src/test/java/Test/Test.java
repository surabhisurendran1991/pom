package Test;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.BeforeTest;

import Base.Base;
import Page.Loginpage;
import io.github.bonigarcia.wdm.WebDriverManager;

public class Test extends Base{
	WebDriver driver;
	

	@org.testng.annotations.Test
	public void test() {
		Loginpage page=new Loginpage(driver);
		page.username("abc");
		page.password("123");
		page.click();
	}
	
}
