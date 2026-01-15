package Redifbase;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

import Base.BeforeTest;
import io.github.bonigarcia.wdm.WebDriverManager;

public class Rediffbase {
	WebDriver driver;
	@BeforeTest
	public void start() {
		WebDriverManager.chromedriver() .setup();
		driver=new ChromeDriver();
		driver.get("https://mypage.rediff.com/commonreg/rediffmail");
	}
	


}
