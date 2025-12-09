package google;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

public class site_selector_opening_and_closing_browser {
	public WebDriver driver;
	@BeforeClass
	public void browsing(){
    driver=new ChromeDriver();
    driver.get("https://store.epicgames.com/en-US");
    driver.manage().window().maximize();
    }
	@AfterClass
	public void closing() {
		driver.quit();
	}
}
	 //.<input class="x9_5g" type="radio" style="accent-color: rgb(255, 50, 105);">
