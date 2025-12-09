package BASE;

import org.openqa.selenium.By;
import org.openqa.selenium.By.ByLinkText;
import org.openqa.selenium.By.ByXPath;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;

public class operation_to_find_and_click {
   WebDriver driver;
   public operation_to_find_and_click (WebDriver driver) throws InterruptedException {
	   this.driver=driver;
	   Thread.sleep(2000);
   }
   
  By search=By.id("global-search-input");
  By text=By.linkText("News");
  By store=By.xpath("//div[@class='logo__img']/img[1]");
  public void selection() {
	 driver.findElement(search).click();
  }
  public void typing() {
	  driver.findElement(search).sendKeys("genshin"+Keys.ENTER);  
  }
  public void clicking() {
	  driver.findElement(text).click();
  }
 
  public void store_click() {
	  driver.findElement(store).click();
  }
  }