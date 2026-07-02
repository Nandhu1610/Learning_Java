package module4.selenium;

import java.util.Iterator;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class OneWindowToAnother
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
	public static void main(String[] args) throws InterruptedException 
	{
		//selectingProduct();
	    ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.amazon.in/");
	    driver.navigate().refresh();
	    WebElement e1=driver.findElement(By.id("twotabsearchtextbox"));
        e1.sendKeys("shoe"+Keys.ENTER);
        List<WebElement> e2=driver.findElements(By.xpath("//a[@class='a-link-normal s-no-outline']"));
        e2.get(0).click();
        Set<String> ids=driver.getWindowHandles();
        System.out.println(ids);
        Iterator<String> id=ids.iterator();
        String parentid=id.next();
        String childid=id.next();
        System.out.println(parentid);
        System.out.println(childid);
        driver.switchTo().window(childid);
        Thread.sleep(3000);
        driver.close();
	}
}
