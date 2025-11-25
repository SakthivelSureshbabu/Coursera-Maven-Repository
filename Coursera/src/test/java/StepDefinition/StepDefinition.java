package StepDefinition;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class StepDefinition {
	WebDriver driver;
	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
	String text;
		@Given("the user is present in {string} main page")
		public void the_user_is_present_in_main_page(String url) {
			ChromeOptions opt = new ChromeOptions();
			opt.addArguments("--incognito");
			driver = new ChromeDriver(opt);
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(7));
			driver.get(url);
		}

		@When("User navigates and clicks on the explore dropdown")
		public void user_navigates_and_clicks_on_the_explore_dropdown() throws InterruptedException {
			driver.findElement(By.xpath("//span[text()='Explore']")).click();Thread.sleep(2000);
		    
		}

		@And("user clicks on the healthcare button")
		public void user_clicks_on_the_healthcare_button() {
			WebElement ele = driver.findElement(By.linkText("Healthcare"));
			wait.until(ExpectedConditions.elementToBeClickable(ele)).click();
		   
		}

		@Then("user should be able to navigate to the Health page")
		public void user_should_be_able_to_navigate_to_the_health_page() {
			String actTitle = driver.getTitle();
			Assert.assertEquals(actTitle, "Health Online Courses | Coursera");
		    
		}

		@When("the user clicks on the english checkbox on language button and clicks on the psychological first aid")
		public void the_user_clicks_on_the_english_checkbox_on_language_button_and_clicks_on_the_psychological_first_aid() throws InterruptedException {
			driver.findElement(By.xpath("//div[contains(@data-testid,'group-Language')]/div/div[2]/div/div[1]/label/span")).click();
			WebElement aid = driver.findElement(By.partialLinkText("Aid"));
			wait.until(ExpectedConditions.elementToBeClickable(aid)).click();
			Set<String> nextWin = driver.getWindowHandles();
			for (String newWin : nextWin) {
				driver.switchTo().window(newWin);Thread.sleep(2000);
			}
		}

		@Then("user should be able to navigate to the psychological first aid page")
		public void user_should_be_able_to_navigate_to_the_psychological_first_aid_page() {
		    String actTitle = driver.getTitle();
		    Assert.assertEquals(actTitle, "Psychological First Aid by Johns Hopkins University | Coursera");
		}

		@When("user navigates and clicks on view more reviews")
		public void user_navigates_and_clicks_on_view_more_reviews() throws InterruptedException {
			Actions a = new Actions(driver);
			WebElement allRev = driver.findElement(By.xpath("//span[text()='View more reviews']"));Thread.sleep(2000);
			a.scrollToElement(allRev).perform();
			allRev.click();
		}

		@Then("learner review and feedback page should be open")
		public void learner_review_and_feedback_page_should_be_open() {
			String actTitle = driver.getTitle();
			Assert.assertEquals(actTitle, "Learner Reviews & Feedback for Psychological First Aid Course | Coursera");
		   
		}

		@When("patient prints the top reviews")
		public void patient_prints_the_top_reviews() {
			text = driver.findElement(By.className("rc-TopRatings")).getText();
			System.out.println(text);
		}

		@Then("the reviews should be printed")
		public void the_reviews_should_be_printed() {
			Assert.assertTrue(text!=null, text);
			driver.quit();
		}
		
	}
