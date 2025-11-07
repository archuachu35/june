package JUNIT;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class amazon {
	ChromeDriver driver;

	@Before
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://www.amazon.in/events/greatindianfestival/?_encoding=UTF8&pd_rd_w=18tJf&content-id=amzn1.sym.b3fc2443-9418-4b7f-a57a-48dcf645cc4b&pf_rd_p=b3fc2443-9418-4b7f-a57a-48dcf645cc4b&pf_rd_r=GDFN5P1DF8ES11F7V12A&pd_rd_wg=cCaow&pd_rd_r=9d09f857-5011-48c9-aa68-a781423b7773&ref_=pd_hp_d_hero_unk");
	}
	@Test
	public void createaccount()
	
	{
		driver.findElement(By.xpath("//form[@id='nav-search-bar-form']/div[2]/div/input")).sendKeys("phone");
		driver.findElement(By.xpath("//form[@id='nav-search-bar-form'/div[3]/div/span/input")).click();
		
	
	}
}