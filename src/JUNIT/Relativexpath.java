package JUNIT;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Relativexpath {
	ChromeDriver driver;

	@Before
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://keralaproperty.in/member/login/");
	}
	@Test
	public void login()
	{
		driver.findElement(By.xpath("//input[@name='ulogin']")).sendKeys("archana");
		driver.findElement(By.xpath("//input[@id='upass']")).sendKeys("archana123");
		driver.findElement(By.xpath("//input[@value='Login']")).click();
	}
}

