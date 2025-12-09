package typing;

import org.testng.annotations.Test;
import org.testng.annotations.Test;

import BASE.operation_to_find_and_click;
import google.site_selector_opening_and_closing_browser;

public class run_here extends site_selector_opening_and_closing_browser {
	@Test (priority =  1)
	public void genshin() throws InterruptedException {
		operation_to_find_and_click page = new operation_to_find_and_click(driver);
		page.selection();
	}
   @Test (priority = 2)
	public void entering() throws InterruptedException {
		operation_to_find_and_click page = new operation_to_find_and_click(driver);
		page.typing();
		Thread.sleep(3000);
	}
//   @Test (priority = 3)
//	public void store_clk() throws InterruptedException {
//		operation_to_find_and_click page = new operation_to_find_and_click(driver);
//		page.store_click();
//		Thread.sleep(4000);
//	}
//   
//    @Test (priority = 4)
//    public void clik() throws InterruptedException {
//	operation_to_find_and_click page = new operation_to_find_and_click(driver);
//	page.clicking();
//	Thread.sleep(4000);
//	}
//	
}
