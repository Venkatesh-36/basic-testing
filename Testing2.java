package selenium.Assignment;

import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Testing2 {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://demoqa.com/automation-practice-form\n");
		System.out.println("Title : "+driver.getTitle());
		String[] name = {"","hello","12345","!@#$","!@#123","1234$%^","hello!@","!@dfvg","erftg123","34fvg","hello buddy","hellowol","!#,.;'","hgsyuyu","venkat","admin","ragi","helloeverybuddy","admin123","123admin"};
		String[] lname = {"hello","123456erdctvf","xertfyu","CFVGYB","dfgh1","2dxcfvgb","xf@#$","!#drfvt","","admin123","123admin","!@#admin","admin!@#","ADMIN","AdMiN","Admin","Admin","Admin","Admin","Admin"};
		String[] email = {"hello@example.com", "123456erdctvf@example.com", "xertfyu@example.com", "CFVGYB@example.com", "dfgh1@example.com", "2dxcfvgb@example.com", "xf@#$@example.com", "!#drfvt@example.com", "", "admin123@example.com", "123admin@example.com", "!@#admin@example.com", "admin!@#@example.com", "ADMIN@example.com", "AdMiN@example.com", "Admin@example.com", "admin@domain.com", "admin123@sub.domain.com", "admin@domain#example.com", "admin@domain.com@", "admin@.com"};
		String[] number = {"9876543210", "1234567890", "555-123-4567", "98765abc90", "1", "98765432101", "123456", "+1-9876543210", "(987) 654-3210", "+44 7911 123456", "080-1234567", "12345", "01234567890", "98765432100", "abc1234567", "98765!@#$", "555-555-5555", "123@567890", "9000000000", "+91 9876543210"};
		String[] subject = {"1234567890", "!!!SpecialCharsSubject", "FakeSubject123", "Subject With Long Name That Exceeds Limit And Should Fail Validation", "!!!", "@@Subject", "123@Subject", "SubjectWithMoreThan256CharactersWhichShouldFailValidationBecauseItIsWayTooLongAndDoesNotMeetTheExpectedLengthRequirement", "Subject#WithSpecialChars!", "Subject@With@Multiple@AtSigns", "Subject_With_Underscore", "$$$$", "    ", "!!", "@#$%^&*()", "1", "    Subject", "Subject%", "Subject^&*(", "Subject With A Very, Very, Very Long Name That Definitely Should Fail Validation", "Subject With Space Between Words    ", "Subject..WithDots", "SubjectWith1234", "Special@Chars!Subject", "!@#Subject", "Long Subject With Spaces And Characters That Should Not Be Valid"};
		String[] address = {"123 Main St, Springfield, IL", "456 Elm St, Apt 5, New York, NY 10001", "789 Oak Avenue, Los Angeles, CA", "10 Downing St, London, SW1A 2AA", "PO Box 1234, Chicago, IL 60605", "1234 Maple Rd., Miami, FL", "12B Baker Street, London, NW1 6XE", "5678 Park Ave., Apt 301, Boston, MA 02110", "Street 1, City 2, Country 3", "", "42nd St, NYC, NY", "Unit 101, Building 7, 5th Avenue, New York, NY", "123@abc Street, City, Country", "Flat 6, Tower 4, Landmark Mall, Dubai", "P.O. Box 987, Los Angeles, CA", "Broadway St., New York, NY", "Main Street, New York, NY 10001", "St. Patrick's Road, Dublin, Ireland", "12345 Long Avenue, Small Town, USA", "Sea View Road, San Francisco, CA", "12345 Invalid Road, @@City, Unknown", "4567 Invalid St, $$$Country", "No street name, City", "!! No Number, Unknown Place, XX"};
		for(int i=0;i<20;i++) {
			String num = String.valueOf(i+1);
			String num1 = String.valueOf((i%12)+1);
			driver.findElement(By.id("firstName")).sendKeys(name[i]);
			driver.findElement(By.id("lastName")).sendKeys(lname[i]);
			driver.findElement(By.id("userEmail")).clear();
			driver.findElement(By.id("userEmail")).sendKeys(email[i]);
			driver.findElement(By.cssSelector("label[for='gender-radio-1']")).click();
			driver.findElement(By.id("userNumber")).sendKeys(number[i]);
			driver.findElement(By.id("dateOfBirthInput")).click();
			driver.findElement(By.cssSelector(".react-datepicker__year-select option:nth-child("+num+")")).click();
		    driver.findElement(By.cssSelector(".react-datepicker__month-select option:nth-child("+num1+")")).click();
		    List<WebElement> element = driver.findElements(By.cssSelector(".react-datepicker__week .react-datepicker__day"));
		    element.get(4).click();
			((JavascriptExecutor) driver).executeScript("window.scrollTo(0, document.body.scrollHeight);");
			driver.findElement(By.id("userNumber")).click();
			driver.findElement(By.id("subjectsInput")).sendKeys(subject[i]);
			driver.findElement(By.cssSelector("label[for='hobbies-checkbox-1']")).click();
			driver.findElement(By.id("currentAddress")).sendKeys(address[i]);
			driver.findElement(By.id("uploadPicture")).sendKeys("/home/venkat-zstk413/Desktop/hello.csv");
			driver.findElement(By.id("submit")).click();
			System.out.println("Submission is successful.");
			driver.navigate().refresh();
		}
		System.out.println("Test cases are finished.");
		driver.close();
	}
}