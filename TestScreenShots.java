package com.ScreenShotsDemo;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import com.Library.Reusability;

public class TestScreenShots {
	@Test
	public void Browser() throws Exception {
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://auth.hollandandbarrett.com/u/login");
		driver.manage().window().maximize();
		
		Reusability.captureScreenShot(driver, "A. launch Application - TakeScreenShot");
		
		driver.findElement(By.id("username")).sendKeys("utkarshanandrnc@gmail.com");
		driver.findElement(By.name("password")).sendKeys("utkarsh@123");
		
		Thread.sleep(5000);
		driver.findElement(By.xpath(""))
	}

}
