package com.example.UntitledTestSuite;

import org.testng.annotations.*;
import static org.testng.Assert.*;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import java.time.Duration;

public class CricketBazaarTest {
  private WebDriver driver;
  private String baseUrl;
  private boolean acceptNextAlert = true;
  private StringBuffer verificationErrors = new StringBuffer();
  private JavascriptExecutor js;

  @BeforeClass(alwaysRun = true)
  public void setUp() throws Exception {
    System.setProperty("webdriver.chrome.driver", "/Users/manjeet/Downloads/chromedriver-mac-arm64/chromedriver");
driver = new ChromeDriver();
    baseUrl = "https://www.google.com/";
    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
    js = (JavascriptExecutor) driver;
  }

  @Test
  public void testCricketBazaar() throws Exception {
    driver.get("https://www.cricketbazaar.com/");
    driver.findElement(By.xpath("(.//*[normalize-space(text()) and normalize-space(.)='All'])[1]/following::button[1]")).click();
    driver.findElement(By.xpath("(.//*[normalize-space(text()) and normalize-space(.)='Batter'])[1]/following::button[1]")).click();
    driver.findElement(By.xpath("(.//*[normalize-space(text()) and normalize-space(.)='Bowler'])[1]/following::button[1]")).click();
    driver.findElement(By.xpath("(.//*[normalize-space(text()) and normalize-space(.)='News'])[1]/following::button[1]")).click();
    driver.findElement(By.linkText("Players")).click();
    driver.findElement(By.linkText("Teams")).click();
    driver.findElement(By.xpath("(.//*[normalize-space(text()) and normalize-space(.)='Teams'])[1]/following::a[1]")).click();
    driver.findElement(By.linkText("Venues")).click();
    driver.findElement(By.linkText("link")).click();
    driver.findElement(By.xpath("(.//*[normalize-space(text()) and normalize-space(.)='All'])[2]/following::button[1]")).click();
    driver.findElement(By.xpath("(.//*[normalize-space(text()) and normalize-space(.)='Live'])[1]/following::button[1]")).click();
    driver.findElement(By.xpath("(.//*[normalize-space(text()) and normalize-space(.)='Finished'])[1]/following::button[1]")).click();
    driver.findElement(By.linkText("View All")).click();
    driver.findElement(By.xpath("(.//*[normalize-space(text()) and normalize-space(.)='Ranking'])[1]/following::a[1]")).click();
    driver.findElement(By.id("/icc-rankings?gender=W")).click();
    driver.findElement(By.id("/icc-rankings")).click();
    driver.findElement(By.id("/icc-rankings?rank=Batsmen")).click();
    driver.findElement(By.id("/icc-rankings?rank=Bowlers")).click();
    driver.findElement(By.id("/icc-rankings?rank=AllRounders")).click();
    driver.findElement(By.id("/icc-rankings")).click();
    driver.findElement(By.xpath("(.//*[normalize-space(text()) and normalize-space(.)='Trending Teams'])[1]/following::a[1]")).click();
    driver.findElement(By.linkText("Live Score")).click();
    driver.findElement(By.linkText("Latest News")).click();
    driver.findElement(By.linkText("Hindi News")).click();
    driver.findElement(By.linkText("Series")).click();
    driver.findElement(By.xpath("(.//*[normalize-space(text()) and normalize-space(.)='International'])[1]/following::button[1]")).click();
    driver.findElement(By.xpath("(.//*[normalize-space(text()) and normalize-space(.)='League'])[1]/following::button[1]")).click();
    driver.findElement(By.xpath("(.//*[normalize-space(text()) and normalize-space(.)='Domestic'])[1]/following::button[1]")).click();
    driver.findElement(By.linkText("Latest News")).click();
    driver.findElement(By.xpath("//a[@id='68ac568d5a47d15430a08829']/div[2]/div")).click();
    driver.findElement(By.linkText("Home")).click();
    driver.findElement(By.xpath("//img[@alt='Facebook']")).click();
    //ERROR: Caught exception [ERROR: Unsupported command [selectWindow | win_ser_1 | ]]
    driver.get("https://www.facebook.com/people/Cricket-bazaar/61558466016828/");
    //ERROR: Caught exception [ERROR: Unsupported command [selectWindow | win_ser_local | ]]
    driver.get("https://www.cricketbazaar.com/");
    driver.findElement(By.xpath("//img[@alt='Instagram']")).click();
    //ERROR: Caught exception [ERROR: Unsupported command [selectWindow | win_ser_2 | ]]
    driver.get("https://www.instagram.com/cricket.bazaar/");
    //ERROR: Caught exception [ERROR: Unsupported command [selectWindow | win_ser_local | ]]
    driver.get("https://www.cricketbazaar.com/");
    driver.findElement(By.xpath("//img[@alt='twitter']")).click();
    driver.get("https://x.com/tweetsbycb");
    //ERROR: Caught exception [ERROR: Unsupported command [selectWindow | win_ser_3 | ]]
    //ERROR: Caught exception [ERROR: Unsupported command [selectWindow | win_ser_local | ]]
    driver.get("https://www.cricketbazaar.com/");
    driver.findElement(By.xpath("//img[@alt='Youtube']")).click();
    //ERROR: Caught exception [ERROR: Unsupported command [selectWindow | win_ser_4 | ]]
    driver.get("https://www.youtube.com/channel/UCPqYRjS23n4qc3Z0Bi6sVTQ");
    //ERROR: Caught exception [ERROR: Unsupported command [selectWindow | win_ser_local | ]]
  }

  @AfterClass(alwaysRun = true)
  public void tearDown() throws Exception {
    driver.quit();
    String verificationErrorString = verificationErrors.toString();
    if (!"".equals(verificationErrorString)) {
      fail(verificationErrorString);
    }
  }

  private boolean isElementPresent(By by) {
    try {
      driver.findElement(by);
      return true;
    } catch (NoSuchElementException e) {
      return false;
    }
  }

  private boolean isAlertPresent() {
    try {
      driver.switchTo().alert();
      return true;
    } catch (NoAlertPresentException e) {
      return false;
    }
  }

  private String closeAlertAndGetItsText() {
    try {
      Alert alert = driver.switchTo().alert();
      String alertText = alert.getText();
      if (acceptNextAlert) {
        alert.accept();
      } else {
        alert.dismiss();
      }
      return alertText;
    } finally {
      acceptNextAlert = true;
    }
  }
}
