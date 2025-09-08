package Evaluation2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Evaluation {
WebDriver driver;
 @BeforeMethod
 public void setup() {
	WebDriverManager.chromedriver().setup();
	driver = new ChromeDriver();driver.manage().window().maximize();
	driver.get("https://demoqa.com/");
 }
@AfterMethod
public void teardown() {
	if(driver!=null) {
	//	driver.quit();
	}
	
}
@Test
public void Task1() {
	driver.findElement(By.className("card mt-4 top-card")).click();
	driver.findElement(By.xpath("//span[text()='Text Box']")).click();
	
	driver.findElement(By.xpath("//input[@placeholder='Full Name']")).sendKeys("Diwakar");
	driver.findElement(By.xpath("//input[@placeholder='name@example.com']")).sendKeys("diwakarsingh88@gmail.com");
	driver.findElement(By.id("currentAddress")).sendKeys("New Area, Aurangabad, Bihar");
	driver.findElement(By.id("permanentAddress")).sendKeys("New Area, Aurangabad, Bihar");
	driver.findElement(By.id("submit")).click();
}	
	@Test
	public void Task2() {
		driver.findElement(By.className("card-body")).click();
		
	}
	

}
