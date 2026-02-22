package com.vinothqa.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HomePage {

	WebDriver driver;
	WebDriverWait wait;

	By demoMenu = By.xpath("//div[@class='collapse navbar-collapse pull-right']//a[contains(text(),'Demo Sites')]");
	By practiceMenu = By.xpath("//div[@class='collapse navbar-collapse pull-right']//a[contains(text(),'Practice Automation')]");
	By iframeLink = By.xpath("//div[@class='collapse navbar-collapse pull-right']//a[normalize-space()='iFrames']");

	public HomePage(WebDriver driver) {
		this.driver = driver;
		wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	}

	public void navigateToFormPage() {

		Actions actions = new Actions(driver);

		WebElement demo = wait.until(ExpectedConditions.elementToBeClickable(demoMenu));
		actions.moveToElement(demo).perform();

		WebElement practice = wait.until(ExpectedConditions.elementToBeClickable(practiceMenu));
		actions.moveToElement(practice).perform();

		wait.until(ExpectedConditions.elementToBeClickable(iframeLink)).click();

		wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(2));
	}

}
