package selenium.Assignment;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Testing1 {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://the-internet.herokuapp.com/login");
		System.out.println("Title : "+driver.getTitle());
		String[] name = {"","!@#","123456789","serdtyn","XDCFKM","hello123","56jhv","hello!@#>?","@#$%vgb","CTVYBU!@#","!,./CVGHBJ","tuiinn5@#","TOmsmiTH","TOMSMITH","tomsmith","tomsmith","tomsmith","","tomsmith","tomsmith","tomsmith"};
		String[] password = {"","!@#$","!@#$%^&*","1234567","dfyugij","wetbjg@#$%","JOHN","","$%^frgt","errty789","45854bh","tuiinn5@#","TOmsmiTH","&*AGFHCY#%%","hello123","rtyu34","56jhv","SUPERSECRETPASSWORD!","SuperSecretPassword","supersecretpassword!","SuperSecretPassword!"};
		for(int i=0;i<=20;i++) {
			driver.findElement(By.id("username")).sendKeys(name[i]);
			Thread.sleep(1000);
			driver.findElement(By.id("password")).sendKeys(password[i]);
			Thread.sleep(1000);
			driver.findElement(By.className("radius")).click();
			String text = driver.findElement(By.id("flash")).getText();
			if(text.equals("Your password is invalid!×")) {
				System.out.println("Login Successfull.");
			}else {
				System.out.println("Login failed.");
			}
		}
		System.out.println("Test cases are finish.");
		driver.close();
	}
}