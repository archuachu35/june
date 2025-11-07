package JUNIT;

import java.util.List;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class linkcount {
	ChromeDriver driver;

	@Before
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
	}
@Test
public void Linkcount()
{
	List<WebElement> links=driver.findElements(By.tagName("a"));
	System.out.println("Total no of links="+links.size());
	for (WebElement element:links)
	{
		System.out.println(element.getAttribute("href"));
	}
}
}
