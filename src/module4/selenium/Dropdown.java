package module4.selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Dropdown 
{
	public static void main(String[] args) throws InterruptedException 
	{
		ChromeDriver driver=new ChromeDriver();
		driver.get("file:///C:/Automation%20Course%20-%20GroTechMinds/JSAMHTML1.html");
	    driver.manage().window().maximize();
	    WebElement e1=driver.findElement(By.xpath("//select"));
	    //Using Keys function
	    e1.sendKeys(Keys.ARROW_DOWN);
	    Thread.sleep(1000);
	    e1.sendKeys(Keys.ARROW_DOWN);
	    
	    //Using Select Class
	    Select s1=new Select(e1);
	    s1.selectByVisibleText("Religion 4");
	    //s1.selectByValue("2");
	    //s1.selectByIndex(2);
	        
		driver.get("https://www.amazon.in/ref=nav_logo");
		driver.manage().window().maximize();
	    WebElement e2=driver.findElement(By.xpath("//select[@id='searchDropdownBox']"));
	    Select s2=new Select(e2);
	    s2.selectByVisibleText("Audible Audiobooks");
	    //s2.selectByValue("search-alias=jewelry");
        //s2.selectByIndex(4);
	}

}
