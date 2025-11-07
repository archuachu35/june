package JUNIT;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.chrome.ChromeDriver;

public class DOB {

	ChromeDriver driver;

	@Before
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
@Test
public void dropdown()
{
	
	List<WebElement> day=driver.findElements(By.xpath("//select[contains(@name,'DOB_Day')]"));
	
}
	}
