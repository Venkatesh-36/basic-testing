package selenium.Assignment;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Testing3 {
	public static void main(String[] args) throws InterruptedException{
		WebDriver driver = new ChromeDriver();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		String oldstr = driver.getCurrentUrl();
		System.out.println("Title : "+driver.getTitle());
		String[] name = {"hello","123456erdctvf","xertfyu","CFVGYB","dfgh1","2dxcfvgb","xf@#$","!#drfvt","","admin123","123admin","!@#admin","admin!@#","ADMIN","AdMiN","Admin","Admin","Admin","Admin","Admin"};
		String[] password = {"world2378","123456rdh","xertfyu","CFVGYB","dfgjoh001","2dxcfvgb","xf@#$","345CFVGBH","!#drfvt","YUFG213","@#$CRBH","XCVY>?#$<>","123ad","admin","Admin456","ADMIN123","123admin","123ADMIN","ad123min","admin123"};
		Thread.sleep(5000);
		for(int i=0;i<20;i++) {
			driver.findElement(By.name("username")).sendKeys(name[i]);   
			driver.findElement(By.name("password")).sendKeys(password[i]);
			driver.findElement(By.cssSelector("button[type='submit']")).click();
			Thread.sleep(2000);
			String newStr = driver.getCurrentUrl();
			if(!oldstr.equals(newStr)) {
				System.out.println("Login Successful.");
			}else {
				System.out.println("Login Failed.");
			}
		}
		driver.findElement(By.cssSelector(".oxd-userdropdown-tab")).click();
		Thread.sleep(1000);
		driver.findElement(By.cssSelector(".oxd-dropdown-menu > li:nth-child(4) > a:nth-child(1)")).click();
		Thread.sleep(1000);
		System.out.println("Logout successful.");
		System.out.println("Test cases are finished.");
        driver.close();		
	}
}