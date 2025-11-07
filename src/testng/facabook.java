package testng;

import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;

public class facabook {
ChromeDriver driver;
@BeforeTest
public void Setup()
{
	driver=new ChromeDriver();
	driver.get("https://www.facebook.com/");
}
@Parameters({"email","pswrd"})
@Test

	public void test(String email,String pswrd)
	{
		driver.findElement(By.name("email")).sendKeys(email);
		driver.findElement(By.name("pass")).sendKeys(pswrd);
		driver.findElement(By.name("login")).click();

	}
}



	 

