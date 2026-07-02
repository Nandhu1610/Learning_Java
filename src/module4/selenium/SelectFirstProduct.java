package module4.selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class SelectFirstProduct 
{
	static void selectingProduct()
	{
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.amazon.in/");
	    driver.navigate().refresh();
	    WebElement e1=driver.findElement(By.id("twotabsearchtextbox"));
        e1.sendKeys("shoe"+Keys.ENTER);
        WebElement e2=driver.findElement(By.xpath("(//a[@class='a-link-normal s-no-outline'])[1]"));
        e2.click();
	}
	public static void main(String[] args) 
	{
		selectingProduct();
		/*
	    ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.amazon.in/");
	    driver.navigate().refresh();
	    WebElement e1=driver.findElement(By.id("twotabsearchtextbox"));
        e1.sendKeys("shoe"+Keys.ENTER);
        List<WebElement> e2=driver.findElements(By.xpath("//a[@class='a-link-normal s-no-outline']"));
        e2.get(0).click();
		*/
	}

}
