package testng;

import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;

public class choosefile {
ChromeDriver driver;
@BeforeTest
public void login()
{
	driver=new ChromeDriver();
	driver.get("https://demo.guru99.com/test/upload/");
	
	
}
@Test
public void test()
{
	WebElement checkbox=driver.findElement(By.xpath("//*[@id=\"terms\"]"));
		if(checkbox.isSelected())
		{
			System.out.println("checked");
		}
		else
		{
			System.out.println("unchecked");
		}
		}
		@Test
		public void buttonTest()
		{
			WebElement button=driver.findElement(By.xpath("//*[@id=\"submitbutton\"]"));
			boolean enable=button.isEnabled();
			Assert.assertTrue(enable);

					
		}
		@Test
		public void uploadtest()
		{
			driver.findElement(By.xpath("//*[@id=\"uploadfile_0\"]")).sendKeys("C:\\Users\\Archana A\\OneDrive\\Pictures\\Screenshots\\Screenshot 2025-04-10 012745");
			driver.findElement(By.xpath("//*[@id=\"submitbutton\\")).click();
		}

}
					
					
					
					
					
					
					
					
					
					
					
					
					
					
					
					
					
					
					
					
					
			
			
		


