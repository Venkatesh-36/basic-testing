package selenium.Assignment;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
public class Testing4 {
	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		
		//case 1
		//empty input
		System.out.println("-----*****-----");
		System.out.println("Case : 1 - input valoidation.");
		System.out.println("-----*****-----");
		driver.get("https://www.carandbike.com/");
		System.out.println(driver.getTitle());
		Thread.sleep(1000);
		driver.findElement(By.cssSelector("button.text-black")).click();
		System.out.println(driver.getTitle());
		Thread.sleep(1000);
		driver.findElement(By.cssSelector("button.bg-\\[\\#FFF101\\]:nth-child(4)")).click();
		System.out.println(driver.getTitle());
		String output = driver.findElement(By.cssSelector("h1.text-zinc-900")).getText();
		System.out.println(output);
		System.out.println("Empty input is tested.");
		
		//invalid input
        driver.get("https://www.carandbike.com/");
		System.out.println(driver.getTitle());
		Thread.sleep(1000);
		driver.findElement(By.id("brand-input")).sendKeys("hello");
		driver.findElement(By.cssSelector("button.text-black")).click();
		System.out.println(driver.getTitle());
		Thread.sleep(1000);
		driver.findElement(By.cssSelector("button.bg-\\[\\#FFF101\\]:nth-child(4)")).click();
		System.out.println(driver.getTitle());
		String output1 = driver.findElement(By.cssSelector("h1.text-zinc-900")).getText();
		System.out.println(output1);
		System.out.println("Invalid input is tested.");
		
		//Correct input
		driver.get("https://www.carandbike.com/");
		System.out.println(driver.getTitle());
		Thread.sleep(1000);
		driver.findElement(By.id("brand-input")).sendKeys("Tata");
		driver.findElement(By.cssSelector("button.text-black")).click();
		System.out.println(driver.getTitle());
		Thread.sleep(1000);
		driver.findElement(By.cssSelector("button.bg-\\[\\#FFF101\\]:nth-child(4)")).click();
		System.out.println(driver.getTitle());
		String output2 = driver.findElement(By.cssSelector("h1.text-zinc-900")).getText();
		System.out.println(output2);
		System.out.println("valid input is tested.");
		
		//dropdown
		driver.get("https://www.carandbike.com/");
		System.out.println(driver.getTitle());
		Thread.sleep(1000);
		driver.findElement(By.id("brand-input")).click();
		driver.findElement(By.cssSelector("li.text-sm:nth-child(2)")).click();
		driver.findElement(By.cssSelector("button.text-black")).click();
		System.out.println(driver.getTitle());
		Thread.sleep(1000);
		String output3 = driver.findElement(By.cssSelector("h1.text-base")).getText();
		System.out.println(output3);
		System.out.println("Dropdown input is tested.");
		System.out.println("-----*****-----\n");
		
		//case2
		//filter by price
		System.out.println("-----*****-----");
		System.out.println("Case : 2 - Filter.");
		System.out.println("-----*****-----");
		driver.get("https://www.carandbike.com/new-cars/models");
		System.out.println(driver.getTitle());
		Thread.sleep(1000);
		WebElement filterPrice = driver.findElement(By.cssSelector("input[value='1000000-1500000']"));
		filterPrice.click();
		String filterAmount = filterPrice.getAttribute("value");
		System.out.println(filterAmount);
		String[] originalPrice = filterAmount.split("-");
		int carprice = Integer.parseInt(originalPrice[0]);
		Thread.sleep(1000);
		String amount = driver.findElement(By.cssSelector("ul.grid > li:nth-child(1) > div:nth-child(1) > div:nth-child(1) > div:nth-child(2) > div:nth-child(4) > div:nth-child(1) > div:nth-child(2)")).getText();
		System.out.println(amount);
		int price = convertMoney(amount);
		if(carprice<price) {
			System.out.println("Yes, it is sorted successful.");
		}
		else {
			System.out.println("No, it is not sorted.");
		}
		
		//filter by body type
		driver.get("https://www.carandbike.com/new-cars/models");
		driver.manage().window().maximize();
		System.out.println(driver.getTitle());
		WebElement bodyType = driver.findElement(By.cssSelector("input[value='SUV']"));
		bodyType.click();
		String suv = bodyType.getAttribute("value");
		System.out.println(suv);
		Thread.sleep(1000);
		driver.findElement(By.cssSelector("ul.grid > li:nth-child(1) > div:nth-child(1)")).click();
		Thread.sleep(1000);
		String type = driver.findElement(By.cssSelector("div.grid-cols-2:nth-child(3) > div:nth-child(1) > div:nth-child(1) > div:nth-child(2) > div:nth-child(2)")).getText();
		System.out.println(type);
		if(suv.equals(type)) {
			System.out.println("Yes, it is sorted successful.");
		}
		else {
			System.out.println("No, it is not sorted.");
		}
		driver.manage().window().minimize();
		
		//Multiple filters
		driver.get("https://www.carandbike.com/new-cars/models");
		Thread.sleep(1000);
		WebElement count = driver.findElement(By.cssSelector("input[value='4']"));
		count.click();
		int totalSeats = Integer.parseInt(count.getAttribute("value"));
		Thread.sleep(1000);
		WebElement car = driver.findElement(By.cssSelector("input[value='Maruti Suzuki']"));
		car.click();
		String brand = car.getAttribute("value");
		Thread.sleep(1000);
		driver.findElement(By.cssSelector("ul.grid > li:nth-child(1) > div:nth-child(1)")).click();
		Thread.sleep(1000);
		System.out.println(driver.getTitle());
		if(driver.getTitle().contains(brand)) {
			System.out.println("It is sorted by brand.");
		}
		else {
			System.out.println("it is not sorted by brand.");
		}
		String seat = driver.findElement(By.cssSelector("div.bg-whitesmoke:nth-child(7) > div:nth-child(3)")).getText();
		System.out.println(seat);
		int num = Integer.parseInt(seat.replace("Seater", "").trim());
		if(totalSeats == num) {
			System.out.println("Yes, it is sorted by seats also.");
		}
		else {
			System.out.println("No, it is not sorted by seats.");
		}
		
		//remove all filters
		driver.navigate().back();
		String current = driver.getCurrentUrl();
		System.out.println(current);
		Thread.sleep(1000);
		driver.findElement(By.cssSelector("input[value='4']")).click();
		Thread.sleep(1000);
		driver.findElement(By.cssSelector("input[value='Maruti Suzuki']")).click();
		Thread.sleep(1000);
		System.out.println(driver.getTitle());
		String now = driver.getCurrentUrl();
		if(now != current) {
			System.out.println("It remove all the filters.");
		}
		else {
			System.out.println("It is not remove the filters.");
		}
		System.out.println("-----*****-----\n");
		
		//case3
		//car Details
		System.out.println("-----*****-----");
		System.out.println("Case : 3 - Details view.");
		System.out.println("-----*****-----");
		driver.get("https://www.carandbike.com/new-cars/models");
		String list = driver.getTitle();
		Thread.sleep(1000);
		driver.findElement(By.cssSelector("ul.grid > li:nth-child(1) > div:nth-child(1)")).click();
		Thread.sleep(1000);
		String page = driver.getTitle();
		System.out.println(page);
		boolean image = driver.findElement(By.cssSelector("img[title='New Hyundai Venue']")).isDisplayed();
		if(image) {
			System.out.println("yes, the image is displayed.");
		}
		else {
			System.out.println("No, the image is not displayed.");
		}
		String name = driver.findElement(By.cssSelector("h1.text-\\[\\#1C1C1C\\]")).getText();
		if(name.equals("New Hyundai Venue")) {
			System.out.println("Yes, it display name.");
		}
		else {
			System.out.println("No, it is not display name.");
		}
		boolean keyspace = driver.findElement(By.cssSelector(".md\\:grid-cols-\\[4\\.5fr_3fr\\] > div:nth-child(2)")).isDisplayed();
		if(keyspace) {
			System.out.println("Key spaces are shown.");
		}
		else {
			System.out.println("Key spaces are not shown.");
		}
		driver.navigate().back();
		Thread.sleep(1000);
		String curr = driver.getTitle();
		if((!curr.equals(page)) && (curr.equals(list))) {
			System.out.println("it is loaded.");
		}
		else {
			System.out.println("it is not loaded.");
		}
		System.out.println("-----*****-----\n");
		
		//case4
		//Navigation
		System.out.println("-----*****-----");
		System.out.println("Case : 4 - Navigation.");
		System.out.println("-----*****-----");
		driver.get("https://www.carandbike.com/");
		System.out.println(driver.getTitle());
		driver.manage().window().maximize();
		Thread.sleep(1000);
		driver.findElement(By.linkText("NEW CARS")).click();
		Thread.sleep(1000);
		System.out.println(driver.getTitle());
		driver.findElement(By.linkText("NEW BIKES")).click();
		Thread.sleep(1000);
		System.out.println(driver.getTitle());
		driver.findElement(By.linkText("USED CARS")).click();
		Thread.sleep(1000);
		System.out.println(driver.getTitle());
		System.out.println("-----*****-----\n");
		driver.quit();
		
	}
	public static int convertMoney(String amount) {
		String money = amount.replace("₹", "").replace("Lakh", "").trim();
		String[] price = money.split("-");
		double low = Double.parseDouble(price[0]);
		int low1 = (int) (low*100000);
		return low1;
	}
}