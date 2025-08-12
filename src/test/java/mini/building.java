package mini;

import java.io.File;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class building {
 
        WebDriver driver; 
        WebDriverWait wait; 

        @BeforeClass
        public void openBrowser()
        {
//        	ChromeOptions option=new ChromeOptions();
//        	option.addArguments("--headless=new");
        try { 
        	driver = new ChromeDriver();
        	wait = new WebDriverWait(driver, Duration.ofSeconds(20));
            driver.manage().window().maximize();
            driver.get("https://ishahomes.com/");  
            } catch (Exception e) {
            e.printStackTrace(); 
             }
        }
        
        @Test(priority=1)
        public void handlePopup()
        {
        	try {
        		//Popup
        	WebElement closeChat = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id='livchat_close']/b")));
        	closeChat.click();
        	}catch(Exception e) {}

        }
        
        @Test(priority=2)
        public void openCompletedProjectsAndWait()
        {
            WebElement completedProjects = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//a[text()='Completed Projects'])[2]")));
            completedProjects.click();

            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@data-id='3599bff']//a[contains(text(),'Isha ')]")));
         }
        
        @Test(priority=3)
         public void getProjectTitles() throws Exception
         {
            List<WebElement> list = driver.findElements(By.xpath("//div[@data-id='3599bff']//a[contains(text(),'Isha ')]"));
            System.out.println("Total Projects Found: " + list.size());

//            FileOutputStream fos=new FileOutputStream("C:\\Users\\2419272\\eclipse-workspace\\mini\\ApachePOI\\data.xlsx");
//            XSSFWorkbook workbook=new XSSFWorkbook();
//            XSSFSheet sheet=workbook.createSheet("Sheet1");
            
            for (int i=0;i<5;i++)
            {
               System.out.print(list.get(i).getText());
            }
         }
        @Test(priority=4)
         public void scrollAndEnquire()
         {
            JavascriptExecutor js=(JavascriptExecutor)driver;
            js.executeScript("window.scrollBy(0,3000)", "");
            
            driver.findElement(By.xpath("/html/body/div[20]/div[2]/a")).click();
         }
         
        @Test(priority=5)
         public void callOptionVisibility()
         {
                boolean isDisplayed = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div[20]/div[1]/a"))).isDisplayed();
                System.out.println("Popup closed: " + isDisplayed);
         }
         
        @Test(priority=6)
         public void searchMailAndPrint()
         {
                WebElement more=driver.findElement(By.xpath("//*[@id=\"menu-item-24516\"]/a"));
                WebElement contactus=driver.findElement(By.xpath("//*[@id=\"menu-item-24517\"]/a"));
                Actions act=new Actions(driver);
                act.moveToElement(more).moveToElement(contactus).click().build().perform();
                String email="marketing@ishahomes.com";
                String nemail=driver.findElement(By.xpath("//*[@id=\"main-wrap\"]/div/section[3]/div/div[1]/div/div[1]/div/div/div/div/p[5]/a")).getText();
               //Asserts
                SoftAssert as=new SoftAssert();
               as.assertEquals(email,nemail);
               System.out.println(driver.findElement(By.xpath("//*[@id=\"main-wrap\"]/div/section[3]/div/div[1]/div/div[1]/div/div/div/div/p[5]/a")).getText());
         }
         
        @Test(priority=7)
         public void takeScreenshotAndQuit()
         {
               TakesScreenshot ts=(TakesScreenshot) driver;
               File source= ts.getScreenshotAs(OutputType.FILE);
               File target=new File(System.getProperty("user.dir")+"\\Screenshots\\new.png"); //creating path where we want to store
               source.renameTo(target);//copy source to target;
               
              
         }
        
     
        
        @AfterClass
        public void quit()
        {
        	 driver.quit(); // Always close the browser
        }
    }

