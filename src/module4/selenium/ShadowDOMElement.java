package module4.selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.JavascriptExecutor;


public class ShadowDOMElement
{
	public static void main(String[] args) throws InterruptedException 
	{
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.airindia.com/");
		driver.manage().window().maximize();  
        WebElement cookies=driver.findElement(By.xpath("(//button[text()='Accept All'])[1]"));
        cookies.click(); //what is the another way? keys.enter
        Thread.sleep(3000);
//      WebElement oneway=driver.findElement(By.name("one"));
//      oneway.click(); //what is the another way?
        String jspath="return document.querySelector('#ai-booking-widget > ai-tab-group > ai-tab:nth-child(1) > ai-search-flight > slot-fb > div.ai-search-flight-wrapper > div.ai-search-trip > div > div.ai-search-trip-type > ai-radio-group').shadowRoot.querySelector('#radio0')";  
        /*
         WebElement e1=(WebElement) driver.executeScript(jspath); //Explicit upcasting
         e1.click();
        */
        JavascriptExecutor js=driver;
        WebElement e2=(WebElement) js.executeScript(jspath); //Explicit upcasting
        e2.click();      
	}

}
