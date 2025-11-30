package class1;


import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.edge.EdgeDriver;
//import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
public class Webdriver {

	public static void main(String[] args) throws InterruptedException {
		
	
		WebDriver driver=new ChromeDriver();
		driver.get("https://lms-solutions.greythr.com/");
	
        WebElement employeeNoField = driver.findElement(By.id("username"));
		//employeeNoField.sendKeys("YourEmployeeNumber");
		employeeNoField.clear();
		employeeNoField.sendKeys("YourUserName");
		Thread.sleep(2000);
       
		 // Find the element for password input field
        WebElement password = driver.findElement(By.id("password"));
       password.clear();
        password.sendKeys("password");
	//	Thread.sleep(2000);

        
        // Find the element for login button and click on it
       // WebElement loginButton = driver.findElement(By.id("loginButton"));
       // loginButton.click();
        

		//driver.navigate().to("https://www.google.com");
		//WebDriver driver1 =new  FirefoxDriver();
		//driver1.get("https://google.com/");
		
		//WebDriver driver2=new EdgeDriver();
		//driver2.get("https://google.com/");
	}
}