package JUNIT;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class practicetestautomation {
ChromeDriver driver;

@Before
public void SetUp()
{
	driver=new ChromeDriver();
	driver.get("http://practicetestautomation.com/practice-test-login/");
}
@Test
public void login ()
{
	driver.findElement(By.name("username")).sendKeys("student");
	driver.findElement(By.id("password")).sendKeys("password123");
	driver.findElement(By.id("submit")).click();
}

}
