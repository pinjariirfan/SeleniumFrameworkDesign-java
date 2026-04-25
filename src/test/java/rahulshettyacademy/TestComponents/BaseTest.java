package rahulshettyacademy.TestComponents;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import io.github.bonigarcia.wdm.WebDriverManager;
import rahulshettyacademy.pageobjects.LandingPage;

public class BaseTest {
	
	public WebDriver driver;
	public LandingPage landingPage;
	
	public WebDriver initializeDriver() throws IOException {
		
		
		Properties prop = new Properties();
		FileInputStream fis = new FileInputStream(System.getProperty("user.dir")+"//src//main//java//rahulshettyacademy//resources//GlobalData.properties");
		prop.load(fis);
		String browserName = System.getProperty("browser") != null 
		        ? System.getProperty("browser") 
		        : prop.getProperty("browser");

		browserName = browserName.trim();
		System.out.println("Final Browser = [" + browserName + "]");

		if(browserName.contains("chrome")){
			ChromeOptions options = new ChromeOptions();
		    WebDriverManager.chromedriver().setup();
		    if(browserName.contains("headless")) {
		    	options.addArguments("headless");
		    	options.addArguments("--headless=new");
		    	options.addArguments("--window-size=1920,1080");
		    	options.addArguments("--disable-gpu");
		    	options.addArguments("--no-sandbox");
		    	options.addArguments("--disable-dev-shm-usage");
	    }    
		    driver = new ChromeDriver(options);
		    driver.manage().window().maximize();
		    
		}
		else if(browserName.equalsIgnoreCase("firefox")) {
		    WebDriverManager.firefoxdriver().setup();
		    driver = new FirefoxDriver();
		}
		else if(browserName.equalsIgnoreCase("edge")) {
		    try {
		        WebDriverManager.edgedriver().setup();
		        driver = new EdgeDriver();
		    } catch (Exception e) {
		        System.out.println("WDM failed, using fallback EdgeDriver");
		        driver = new EdgeDriver(); 
		    }
		}
		else {
		    throw new RuntimeException("Invalid browser: " + browserName);
		}
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		return driver;
				
		}
	
	public String getScreenshot(String testCaseName, WebDriver driver) throws IOException {
		TakesScreenshot ts = (TakesScreenshot)driver;
		File source = ts.getScreenshotAs(OutputType.FILE);
		File file = new File(System.getProperty("user.dir")+ "//reports//" + testCaseName + ".png");
		FileUtils.copyFile(source, file);
		return System.getProperty("user.dir")+ "//reports//" + testCaseName + ".png";
	}
	
	@BeforeMethod(alwaysRun=true)
	public LandingPage launchApplication() throws IOException {
		driver = initializeDriver();
	 	landingPage = new LandingPage(driver);
		landingPage.goTo();
		return landingPage;
	}
	
	@AfterMethod(alwaysRun=true)
	public void tearDown() {
	    if(driver != null){
	        driver.quit();
	    }
	}
	
	public List<HashMap<String,String>> getJsonDataToMap(String filePath) throws IOException {
		String jsonContent = FileUtils.readFileToString(new File(System.getProperty("user.dir")+"//src//test//java//rahulshettyacademy//data//PurchaseOrder.json"), StandardCharsets.UTF_8);
		ObjectMapper mapper = new ObjectMapper();
		List<HashMap<String, String>> data = mapper.readValue(jsonContent, new TypeReference<List<HashMap<String, String>>>(){});
		return data;
	}

}
