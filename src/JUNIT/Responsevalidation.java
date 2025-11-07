package JUNIT;

public class Responsevalidation {
ChromeDriver driver;
	
	@Before
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
	}
	@Test
	public void test()
	{
		List<WebElement>li=driver.findElements(By.tagName("a"));
		System.out.println("total no of links="+li.size());
		for(WebElement ele:li)
		{
			String link=ele.getAttribute("href");
			verfylink(link);
		}
	}
	private void verfylink(String link) 

}
