package applink;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import io.github.bonigarcia.wdm.WebDriverManager;

public class Select {



	


	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriverManager.chromedriver().setup();
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.amazon.in/");
		Thread.sleep(2000);
		
		WebElement Products=driver.findElement(By.id("searchDropdownBox"));
		Products.click();
		Select oselect=new Select(Products);
		Thread.sleep(2000);
		
		
		oselect.selectByVisibleText("Books");
		Products.click();
		Thread.sleep(2000);
		Products.submit();
		

	}

	

	

	


		
	}


