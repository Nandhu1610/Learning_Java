package module4.selenium;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;

public class JavaScriptExecutorSendKeys 
{
	public static void main(String[] args) 
	{
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.google.com");
		driver.manage().window().maximize();
        WebElement e1=driver.findElement(By.name("q"));//search text box
        JavascriptExecutor js=driver;
        js.executeScript("arguments[0].value='India'", e1);  
	}

}
