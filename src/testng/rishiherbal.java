package testng;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class rishiherbal {
	ChromeDriver driver;
	@BeforeTest   
	public void SetUp() {
		driver=new chromeDriver();
		driver.get("https://rishiherbalindia.linker.store/");
	
		
	}
	@Test(priority=1)
	public void test1()
	{
		boolean b=driver.findElement(By.xpath("//img[@title='Rishi Herbal India-logo']")).isDisplayed();
		
	}
}
