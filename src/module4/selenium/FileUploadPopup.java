package module4.selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FileUploadPopup 
{
	public static void main(String[] args) 
	{
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://grotechminds.com/registration/");
		WebElement e1=driver.findElement(By.name("file"));
        e1.sendKeys("C:\\Automation Course - GroTechMinds\\JSAMHTML1.html");
	}

}
