package testng;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;


import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;





public class fileuploadprgm {
ChromeDriver driver;
@BeforeTest
public void setUp()
{
	driver=new ChromeDriver();
}
@Test
public void test()
{
	driver.get("https://www.ilovepdf.com/split_pdf");
	driver.findElement(By.xpath("//*[@id=\"pickfiles\"]"));
	fileUpload("C:\\Users\\Archana A\\OneDrive\\Pictures\\Screenshots\\Screenshot 2025-04-10 012745");
	
}
public void fileUpload(String filepath) throws Exception 
{	
	StringSelection str=new StringSelection(filepath);
	Toolkit.getDefaultToolkit().getSystemClipboard().setContents(str, null);
	  Robot robot=new Robot();
	  robot.delay(3000);
	  robot.keyPress(KeyEvent.VK_CONTROL);
	  robot.keyPress(KeyEvent.VK_V);
	  robot.keyRelease(KeyEvent.VK_V);
	  robot.keyRelease(KeyEvent.VK_CONTROL);
	  robot.keyPress(KeyEvent.VK_ENTER);
	  robot.keyRelease(KeyEvent.VK_ENTER);
}
}
	

