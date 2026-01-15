package Base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.BeforeTest;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Base {

	WebDriver driver;
	@BeforeTest
	public void start() {
		WebDriverManager.chromedriver() .setup();
		driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
	}
	

}
