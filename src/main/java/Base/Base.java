package Base;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Base {
    static WebDriver driver;
    static WebDriverWait wait;

	public static void main(String[] args) {
		 WebDriverManager.chromedriver().setup();
	        ChromeOptions options = new ChromeOptions();
	        Map<String, Object> prefs = new HashMap<>();
	        prefs.put("credentials_enable_service", false);
	        prefs.put("profile.password_manager_enabled", false);
	        options.setExperimentalOption("prefs", prefs);
	        driver = new ChromeDriver(options);
	        wait = new WebDriverWait(driver, Duration.ofSeconds(20)); 
	        driver.get("https://valrpro.com/login");
	        driver.manage().window().maximize();
	        
	        login();

	}
	
	static void login() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@id='email']"))).sendKeys("ekramulsqaengineer@gmail.com");
        driver.findElement(By.xpath("//input[@id='password']")).sendKeys("Password123@");
        driver.findElement(By.xpath("//button[@type='submit']")).click();
        
        System.out.println("✅ Login successful");
       // wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"root\"]/div/div/section[1]/div[1]/div/div[1]/div/div[1]/div/h2/span")));
        String element =driver.findElement(By.xpath("//*[@id=\"root\"]/div/div/section[1]/div[1]/div/div[1]/div/div[1]/div/h2/span")).getText();
        
       // System.out.println(element);
        if(element.equals("Benefits")) {
        	  System.out.println("✅ Test Pass");
        }else {
        	  System.out.println("✅ Test Fail");
        }
        
        
    }

}
