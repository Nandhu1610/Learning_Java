package module4.selenium;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AutoSuggestion 
{
	public static void main(String[] args) throws InterruptedException 
	{
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.google.com/");
		driver.manage().window().maximize();
		WebElement e1=driver.findElement(By.name("q"));
        e1.sendKeys("India");
        Thread.sleep(3000);
        List<WebElement> e2=driver.findElements(By.xpath("//div[@class='OBMEnb']/ul/li"));
        int count=e2.size();
        System.out.println(count);
        e2.get(1).click();
        
        driver.get("https://www.amazon.in/");
        driver.navigate().refresh();
        driver.manage().window().maximize();
        WebElement e3=driver.findElement(By.id("twotabsearchtextbox"));
        e3.sendKeys("Wireless Mouse");
        Thread.sleep(4000);
        List<WebElement> e4=driver.findElements(By.xpath("//div[@class='two-pane-results-container']/div/div"));
        int count1=e4.size(); 
        System.out.println(count1);
        e4.get(9).click();
        
        driver.get("https://www.flipkart.com/");
        WebElement e5=driver.findElement(By.xpath("//input[@name='q']"));
        e5.sendKeys("Wireless mouse");
        Thread.sleep(4000);
        List<WebElement> e6=driver.findElements(By.xpath("//form[@class='_2rslOn header-form-search OpXDaO']/ul/li"));
        int count2=e6.size();
        System.out.println(count2);
        e6.get(2).click();
	}

}
