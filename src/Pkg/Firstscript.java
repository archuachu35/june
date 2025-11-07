package Pkg;

import org.openqa.selenium.chrome.ChromeDriver;

public class Firstscript {

	public static void main(String[] args) {
		ChromeDriver driver=new ChromeDriver();
		driver.get("http://www.google.com");
				String actualtitle=driver.getTitle();
				String exptitle="Google";
				if(actualtitle.equals(exptitle))
				{
					System.out.println("pass");
				}
				else
				{
					System.out.println("fail");
				}
				

	}

}
