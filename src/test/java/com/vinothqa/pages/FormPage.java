package com.vinothqa.pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;

public class FormPage {

	WebDriver driver;
	WebDriverWait wait;
	JavascriptExecutor js;

	public FormPage(WebDriver driver) {
		this.driver = driver;
		wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		js = (JavascriptExecutor) driver;
	}

	public void fillForm() {

		driver.findElement(By.id("vfb-5")).sendKeys("Yogi");
		driver.findElement(By.id("vfb-7")).sendKeys("R");

		js.executeScript("arguments[0].click()", driver.findElement(By.id("vfb-31-2")));

		List<WebElement> checkboxes = driver.findElements(By.xpath("//input[@type='checkbox']"));

		for (WebElement box : checkboxes) {
			String value = box.getAttribute("value");

			if (value.equalsIgnoreCase("Selenium Webdriver") || value.equalsIgnoreCase("TestNG")
					|| value.equalsIgnoreCase("Functional Testing")) {
				js.executeScript("arguments[0].click()", box);
			}
		}

		driver.findElement(By.id("vfb-13-address")).sendKeys("5th A Cross");
		driver.findElement(By.id("vfb-13-address-2")).sendKeys("33");
		driver.findElement(By.id("vfb-13-city")).sendKeys("Bengaluru");
		driver.findElement(By.id("vfb-13-state")).sendKeys("Karnataka");
		driver.findElement(By.id("vfb-13-zip")).sendKeys("560079");
		driver.findElement(By.id("vfb-14")).sendKeys("abc@gmail.com");
		driver.findElement(By.id("vfb-18")).sendKeys("05/20/2003");
		driver.findElement(By.id("vfb-19")).sendKeys("3399999999");
		driver.findElement(By.id("vfb-23")).sendKeys("nothing");
		driver.findElement(By.id("vfb-3")).sendKeys("33");

		WebElement submit = driver.findElement(By.id("vfb-4"));
		js.executeScript("arguments[0].scrollIntoView(true)", submit);
		js.executeScript("arguments[0].click()", submit);
	}
}
