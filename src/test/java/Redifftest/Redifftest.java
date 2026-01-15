package Redifftest;

import org.openqa.selenium.WebDriver;

import Page.Loginpage;
import Rediffpage.Rediffpage;

public class Redifftest {
WebDriver driver;
	

	@org.testng.annotations.Test
	public void test() {
		Rediffpage page=new Rediffpage(driver);
		page.fullname("abc");
		page.mailid("abc@gmail");
		page.check();
		page.pass("123");
		page.cpass("123");
		page.dday();
		page.mmonth();
		page.yyear();
		page.ggender();
		page.ccountry();
		page.ccity();
		page.Aemail("12a@gmail.com");
	}


}
