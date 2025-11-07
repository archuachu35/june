package testng;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class windowhandle {
WebDriver driver;
@BeforeTest
public void beforeTest() {
	driver=new ChromeDriver();
	driver.get("https://demo.guru99.com/popup.php");
	
}
@Test 
	
public void test() {
	String parentwindow=driver.getWindowHandle();
	driver.findElement(By.xpath("/html/body/p[1]/a")).click();
	 Set<String> tabbdetails=driver.getWindowHandles();
	 for(String handle:tabbdetails)
		
	 {
		 driver.switchTo().window(handle);
		 driver.findElement(By.xpath("/html/body/form/table/tbody/tr[5]/td[2]/input")).sendKeys("avccc@gmail.com");
		 driver.close();
}
}
}

