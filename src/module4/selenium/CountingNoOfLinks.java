package module4.selenium;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CountingNoOfLinks 
{
	public static void main(String[] args) 
	{
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.google.com/");
		driver.manage().window().maximize();
		List<WebElement> e1=driver.findElements(By.tagName("a"));
		int count=e1.size();
		System.out.println(count);
		for(int i=0;i<count;i++)
		{
		WebElement e2=e1.get(i);
		String url=e2.getAttribute("href"); //getting the links
		String text=e2.getText(); //getting the Linktext
		System.out.println(url);
		System.out.println(text);
		}
	}

}
