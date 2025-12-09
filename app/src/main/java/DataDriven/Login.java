package DataDriven;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;


public class Login {
	 String[][] data = {
		        {"Admin", "admin123"},
		        {"Admin", "admin321"},
		        {"Admin1", "admin123"},
		        {"Admin1", "admin12"}
		    };

		    @DataProvider(name = "loginData")
		    public String[][] loginDataProvider() {
		        return data;
		    }

		    @Test(dataProvider = "loginData")
		    public void login4(String uName, String pword) throws InterruptedException {
		        WebDriver driver = new ChromeDriver();
		        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		        Thread.sleep(2000);

		        WebElement username = driver.findElement(By.name("username"));
		        username.sendKeys(uName); // Corrected here
		        Thread.sleep(2000);

		        WebElement password = driver.findElement(By.name("password"));
		        password.sendKeys(pword); // Corrected here
		        Thread.sleep(2000);

		        WebElement button = driver.findElement(By.xpath("//button[@type='submit']"));
		        button.click();
		        Thread.sleep(2000);

		        driver.quit();
		    }

}
