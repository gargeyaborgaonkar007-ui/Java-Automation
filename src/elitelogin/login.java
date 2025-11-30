
 package elitelogin;
 

import java.time.Duration; 
import org.openqa.selenium.By; 
import org.openqa.selenium.JavascriptExecutor; 
import org.openqa.selenium.WebDriver; 
import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.WebElement;

public class login {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub


		
		
WebDriver driver=new ChromeDriver(); 
driver.get("https://wccqa.on24.com/webcast/login");
driver.manage().window().maximize(); 
Thread.sleep(1000);
driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10)); 
driver.manage().window().maximize();
JavascriptExecutor js = (JavascriptExecutor) driver;

//driver.switchTo().frame("iframe_id_or_name");
//Your JavaScript code here
//driver.switchTo().defaultContent();

js.executeScript("document.getElementById('username').value='';");
js.executeScript("document.getElementById('username').value='qatest2023';"); 
Thread.sleep(3000);
js.executeScript("document.getElementById('password').value='Password25';"); 
Thread.sleep(3000);
js.executeScript("document.getElementsByTagName('button')[0].click();"); 
//Thread.sleep(3000);
//WebElement register_button = driver.findElement(By.id("submitRegister"));
//js.executeScript("arguments[0].scrollIntoview();",register_button);
//js.executeScript("window.scrollBy(0,500)");

//Thread.sleep(3000);
//driver.quit();//closed entire browser
/*
"var usernameField = document.getElementById('username');" +
"usernameField = 'qatest2023';" +
"usernameField.dispatchEvent(new Event('input', { bubbles: true }));");
*/
	}
}

/*
package elitelogin;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class login {

    public static void main(String[] args) {
        // Set the path to the ChromeDriver executable
        System.setProperty("webdriver.chrome.driver", "C:/path/to/chromedriver.exe");

        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        try {
            driver.get("https://wccqa.on24.com/webcast/login");
            driver.manage().window().maximize();

            // Wait for the username field to be visible
            WebElement usernameField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("username")));
            
            // Use JavaScript to set the value and dispatch the input event
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript(
                "var usernameField = document.getElementById('username');" +
                "usernameField.value = 'qatest2023';" +
                "usernameField.dispatchEvent(new Event('input', { bubbles: true }));"
            );

            // Wait for and interact with the password field and login button
            WebElement passwordField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("password")));
            WebElement loginButton = wait.until(ExpectedConditions.elementToBeClickable(By.tagName("button")));

            // Use JavaScript to set the value of the password field
            js.executeScript(
                "var passwordField = document.getElementById('password');" +
                "passwordField.value = 'Password25';" +
                "passwordField.dispatchEvent(new Event('input', { bubbles: true }));"
            );

            // Click the login button
            loginButton.click();

        } finally {
            // Close the browser after use
            driver.quit();
        }
    }
}

*/

