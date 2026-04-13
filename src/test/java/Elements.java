

import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;



import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import static org.testng.Assert.assertEquals;

import java.io.File;
import java.io.IOException;

import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class Elements {
	
	public static WebDriver driver;
	public static WebElement e;
	public static JavascriptExecutor js;
	public static WebDriverWait wait;
		
  @Test(priority=1)
  public void urlInvocation() {
	  driver = new ChromeDriver();
	  
	  driver.get("https://demoqa.com/");
	  String CurrentUrl = driver.getTitle();
	  System.out.println("current url is : " + CurrentUrl);
	  
	  Assert.assertEquals(CurrentUrl, "demosite");
	  
	  driver.manage().window().maximize();
	  
  }
  
  @Test(priority=2)
  public void ClickOnElementsTile() throws InterruptedException {
	  e= driver.findElement(By.xpath("//div[@class='category-cards']/a[1]"));
	  
	  js = (JavascriptExecutor)driver; 
	  
	  // scroll into view
	  js.executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", e);
	  
	  // element highlight
	  js.executeScript("arguments[0].style.backgroundColor='blue'; arguments[0].style.border='3px solid red';",e);
	  	  
	  // element highlight removal
	  js.executeScript("arguments[0].style.backgroundColor=''; arguments[0].style.border='';", e);
	  	  
	  e.click();
	  e = driver.findElement(By.xpath("//header/a"));
	  String value = e.getTagName();
	  System.out.println("tag name is : " + value);
	  
  }
  
  @Test(priority=3)
  public void ElementsTextBox() {
	  
	  //checking if elements title is enabled
	  e = driver.findElement(By.xpath("(//div[@class='header-text'])[1]"));
	  boolean status = e.isEnabled();
	  Assert.assertEquals(status,true,"element is not enabled");
	  Assert.assertTrue(status, "element is not enabled");
	  
  }
  
  @Test(priority=4)
  public void TextBox() throws InterruptedException, IOException {
	  WebElement textBox = driver.findElement(By.xpath("(//ul[@class='menu-list'])[1]/li[1]/a/span"));
	  
	  js = (JavascriptExecutor)driver;
	  
	  //Web Driver Wait
	  wait = new WebDriverWait(driver,Duration.ofSeconds(5));
	  wait.until(ExpectedConditions.visibilityOf(textBox));
	  // JSExecutor - scroll into view
	  js.executeScript("arguments[0].scrollIntoView();", textBox);

	  textBox.click();
	  e= driver.findElement(By.xpath("//div[@class='col-12 mt-4 col-md-6 col-xl-7']/h1"));
	  String text = e.getText();
	  System.out.println("text is : " + text);
	  
	  Assert.assertEquals(text, "Text Box");
	  
	  //
	  driver.findElement(By.id("userName")).sendKeys("testNitin");
	  driver.findElement(By.id("userEmail")).sendKeys("test@test.com");
	  driver.findElement(By.id("currentAddress")).sendKeys("testaddress");
	  driver.findElement(By.id("permanentAddress")).sendKeys("Permanentaddress");
	  driver.findElement(By.id("submit")).click();
	  
	  e = driver.findElement(By.id("output"));
	  js.executeScript("arguments[0].scrollIntoView();", e);
	  wait.until(ExpectedConditions.visibilityOf(e));
	  
	  
	  Assert.assertTrue(e.isDisplayed() , "output is not visible");
	  
	  File f1 = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
	  File f2 = new File("C:\\Users\\Nitin Saini\\OneDrive\\Desktop\\SeleniumScreenshots\\file1.png");
	  FileHandler.copy(f1, f2);
	  
	  
	 
	  // JSExecutor - scroll into view
	  WebElement textbox1 = driver.findElement(By.xpath("(//ul[@class='menu-list'])[1]/li[1]/a/span"));
	  js.executeScript("arguments[0].scrollIntoView({block:'center'});", textbox1);
	  Thread.sleep(1000);
	  wait.until(ExpectedConditions.elementToBeClickable(textbox1));
	  textbox1.click();
  }
  
  @Test(priority=5)
  public void CheckBox() throws InterruptedException {
	  WebElement checkBox = driver.findElement(By.xpath("(//ul[@class='menu-list'])[1]/li[2]/a/span"));
	  wait = new WebDriverWait(driver,Duration.ofSeconds(3));
	  wait.until(ExpectedConditions.elementToBeClickable(checkBox));
	  js.executeScript("arguments[0].scrollIntoView();", checkBox);
	  checkBox.click();
	  
	  e = driver.findElement(By.xpath("//div[@class='col-12 mt-4 col-md-6 col-xl-7']/h1"));
	  String text = e.getText();
	  System.out.println("text is : " + text);
	  Assert.assertEquals(text, "Check Box");
	  
	  e = driver.findElement(By.xpath("//div[@role='treeitem']/span[2]"));
	  try{
		  js.executeScript("arguments[0].click();", e);
	  }catch(Exception ex) {
		  System.out.println("Exception occurred : "+ ex.getMessage());
	  }
	  
	  File f1 = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
	  // create time stamp
	  String timestamp = new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss").format(new Date());
	  System.out.println("Current timestamp is : " + timestamp);
	  
	  // add testcase name
	  String testcasename = "CheckBox";	  
	  
	  File f2 = new File("C:\\Users\\Nitin Saini\\OneDrive\\Desktop\\SeleniumScreenshots\\" +testcasename+  "_" + timestamp + ".png");
	  try {
		FileHandler.copy(f1, f2);
	} catch (Exception copyerror) {
		// TODO Auto-generated catch block
		System.out.println("Error occured during copying screenshot : " + copyerror);
	}
	   
	  
	  WebElement checkBox1 = driver.findElement(By.xpath("(//ul[@class='menu-list'])[1]/li[2]/a/span"));
	  js.executeScript("arguments[0].scrollIntoView({block:'center'});", checkBox1);
	  js.executeScript("arguments[0].click();", checkBox1);
  }
  
  @Test(priority=6)
  public void RadioButton() {
	WebElement RadioButton = driver.findElement(By.xpath("(//ul[@class='menu-list'])[1]/li[3]/a/span"));
  }
  
  @Test(priority=100)
  public void browserClose() {
	  System.out.println("Closing the driver");
	  driver.quit();
  }
  
  
}
