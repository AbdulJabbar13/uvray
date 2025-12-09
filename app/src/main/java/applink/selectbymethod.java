package applink;

import org.openqa.selenium.By;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

public class selectbymethod {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriverManager.chromedriver().setup();
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.amazon.in/?&tag=googhydrabk1-21&ref=pd_sl_5szpgfto9i_e&adgrpid=155259813593&hvpone=&hvptwo=&hvadid=674893540034&hvpos=&hvnetw=g&hvrand=13755159274248056813&hvqmt=e&hvdev=c&hvdvcmdl=&hvlocint=&hvlocphy=9148884&hvtargid=kwd-64107830&hydadcr=14452_2316413&gad_source=1");
		Thread.sleep(2000);

        WebElement things=driver.findElement(By.id("searchDropdownBox"));
		things.click();
		Thread.sleep(2000);
		
		Select oselect=new Select(things);
		Thread.sleep(2000);
		
	//oselect.selectByVisibleText("Deals");
		oselect.selectByIndex(15);
		things.click();
		Thread.sleep(2000);
		
		
		things.submit();
	}

}

