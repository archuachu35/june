package JUNIT;

import org.junit.Before;
import org.openqa.selenium.chrome.ChromeDriver;

public class Radiobotton {
	ChromeDriver driver;

	@Before
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
	}
}
