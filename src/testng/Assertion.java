package testng;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;


public class Assertion {
ChromeDriver driver;
@BeforeTest
public void setUp()
{
	driver=new ChromeDriver();
	driver.get("https://www.ebay.com/");
			
}
@Test
public void test()
{
String actualtitle=driver.getTitle();
String exp="Ebay";

Assert.assertEquals(actualtitle,exp,"title verification failed");
}


@Test
public void logo()
{
	boolean b=driver.findElement(By.xpath("//*[@id=\"gh-logo\"]")).isDisplayed();
	  Assert.assertTrue(b,"logo is displayed");
}
}