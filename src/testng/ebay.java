package testng;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class ebay {
ChromeDriver driver;
@BeforeTest
public void login()
{
	driver=new ChromeDriver();
	driver.get("https://www.ebay.com/");
    driver.manage().window().maximize();
    
}

@Test
public void test()
{
	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(20));
	WebElement element=driver.findElement(By.xpath("//*[@id=\"vl-flyout-nav\"]/ul/li[3]/a\""));
			Actions act=new Actions(driver);
            act.moveToElement(element).perform();
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"v1-flyout-nav\"]/u1/li[3]/div[2]/div[1]/nav[1]/ul/li[1]/a"))).click();
            
}
@AfterTest
public void after()
{
	driver.close();
}
}