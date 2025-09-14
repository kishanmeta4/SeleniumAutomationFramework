package pages;

import config.Config;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class BasePage {
	protected WebDriver driver;
	protected WebDriverWait wait;

	public BasePage(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(Config.TIMEOUT));
	}

	protected WebElement waitVisible(By locator) {
		return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
	}

	protected WebElement waitClickable(By locator) {
		return wait.until(ExpectedConditions.elementToBeClickable(locator));
	}

	protected void click(By locator) {
		waitClickable(locator).click();
	}

	protected void type(By locator, String text) {
		WebElement el = waitVisible(locator);
		el.clear();
		el.sendKeys(text);
	}

	protected void open(String path) {
		String url = Config.BASE_URL;
		if (path != null && !path.isEmpty())
			url = url + path;
		driver.get(url);
	}

	protected void selectByVisibleText(By locator, String visibleText) {
		WebElement el = waitVisible(locator);
		Select sel = new Select(el);
		sel.selectByVisibleText(visibleText);
	}
}