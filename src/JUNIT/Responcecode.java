package JUNIT;

import java.net.HttpURLConnection;
import java.net.URI;

import org.junit.Test;

public class Responcecode {

	String link="https://www.facebook.com/";
	
	@Test
	public void test() throws Exception
	{
		URI ob=new URI(link);
		HttpURLConnection con=(HttpURLConnection)ob.toURL().openConnection();
		con.connect();
		int code=con.getResponseCode();
		System.out.println(code);
		if (code==200)
		{
			System.out.println("succesful"+link);
			
		}
	}
}
