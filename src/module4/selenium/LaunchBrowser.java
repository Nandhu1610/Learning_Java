package module4.selenium;

import java.util.Set;

import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.edge.EdgeDriver;
//import org.openqa.selenium.firefox.FirefoxDriver;

public class LaunchBrowser 
{
	public static void main(String[] args) throws InterruptedException 
	{
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.amazon.in/");
		String title=driver.getTitle();
		System.out.println(title);
		String id=driver.getWindowHandle();
		System.out.println(id);
		Set<String> id1=driver.getWindowHandles();
		System.out.println(id1);
		Thread.sleep(3000);
		driver.close();
		//FirefoxDriver driver1=new FirefoxDriver();
		//driver1.close();
		//EdgeDriver driver2=new EdgeDriver();
		//driver2.close();
	}

}
