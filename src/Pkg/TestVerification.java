package Pkg;

import org.openqa.selenium.chrome.ChromeDriver;

public class TestVerification {

	public static void main(String[] args) {
		ChromeDriver driver=new ChromeDriver();
		driver.get("http://www.google.com");
		String source=driver.getPageSource();
		if(source.contains("Gmail"))
		{
			System.out.println("not present");
		}
	}

}
