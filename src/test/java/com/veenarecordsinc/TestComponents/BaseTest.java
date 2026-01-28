	package com.veenarecordsinc.TestComponents;
	
	import java.io.File;
	import java.io.FileInputStream;
	import java.io.IOException;
	import java.nio.charset.StandardCharsets;
	import java.time.Duration;
	import java.util.HashMap;
	import java.util.List;
	import java.util.Properties;
	
	import org.apache.commons.io.FileUtils;
	import org.openqa.selenium.By;
	import org.openqa.selenium.OutputType;
	import org.openqa.selenium.TakesScreenshot;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.chrome.ChromeDriver;
	import org.openqa.selenium.chrome.ChromeOptions;
	import org.openqa.selenium.edge.EdgeDriver;
	import org.openqa.selenium.edge.EdgeOptions;
	import org.openqa.selenium.firefox.FirefoxDriver;
	import org.openqa.selenium.firefox.FirefoxOptions;
	import org.openqa.selenium.support.ui.ExpectedConditions;
	import org.openqa.selenium.support.ui.WebDriverWait;
	import org.testng.annotations.AfterMethod;
	import org.testng.annotations.BeforeMethod;
	
	import com.fasterxml.jackson.core.type.TypeReference;
	import com.fasterxml.jackson.databind.ObjectMapper;
	import com.veenarecordsinc.pageobjects.LandingPage;
	
	
	public class BaseTest {
		public static ThreadLocal<WebDriver> driver = new ThreadLocal<>();
		public LandingPage landingPage;
		
		// getter method (IMPORTANT) if using ::: private static ThreadLocal<WebDriver> driver = new ThreadLocal<>();
		 public WebDriver getDriver() 
		 {
		    return driver.get();
		 }
		
		 
		 
		 public void waitForSpinnerToDisappear() {
		        WebDriverWait wait = new WebDriverWait(getDriver(), Duration.ofSeconds(10));
		        wait.until(ExpectedConditions.invisibilityOfElementLocated(
		                By.cssSelector(".ngx-spinner-overlay")));
		    }
		 
		/*
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--start-maximized","-disable-notifications","--incognito");
		options.setAcceptInsecureCerts(true);
		*/
		
		public WebDriver initializeDriver() throws IOException
		{
			
			// properties class : this decides on which browser test needs to run
			Properties props = new Properties();
			String filepath = System.getProperty("user.dir") + "/src/main/java/com/veenarecordsinc/resources/GlobalData.properties";
			FileInputStream fis = new FileInputStream(filepath);
			props.load(fis);
			
			//getting the browser value from cmd
			String browserName = System.getProperty("browser")!=null ? System.getProperty("browser"): props.getProperty("browser");
			//Now getting the browser property from GlobalData.properties using getProperty()
			//String browserName = props.getProperty("browser");
			
			if(browserName.contains("chrome"))
			{
				//integrating headless mode
				ChromeOptions options = new ChromeOptions();
				if(browserName.contains("headless")) {
				options.addArguments("headless");
				options.addArguments("window-size=1440,900");
				options.addArguments("--disable-gpu");
				}
				//options.addArguments("--start-maximized");
				//options.setAcceptInsecureCerts(true);
				// driver variable jo upar declare kiya tha, usme Chrome set kar diya
				driver.set(new ChromeDriver(options));
				
			}
			else if(browserName.equalsIgnoreCase("firefox"))
			{
				FirefoxOptions options = new FirefoxOptions();
				options.addArguments("-private");
				options.setAcceptInsecureCerts(true);
				driver.set(new FirefoxDriver(options));
				
			}
			else if(browserName.equalsIgnoreCase("edge"))
			{
				EdgeOptions options = new EdgeOptions();
				options.addArguments("--start-maximized","-inprivate","--disable-notifications");
				options.setAcceptInsecureCerts(true);
				driver.set(new EdgeDriver(options));
			}
			getDriver().manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
			return getDriver();
		}
			/* Ek helper method taki bar-bar same lines na likhni pade
			private void setupCommonOptions(Object options, String privateMode) {
			    if (options instanceof ChromeOptions opt) {
			        opt.addArguments("--start-maximized", privateMode, "--disable-notifications");
			        opt.setAcceptInsecureCerts(true);
			    } else if (options instanceof EdgeOptions opt) {
			        opt.addArguments("--start-maximized", privateMode, "--disable-notifications");
			        opt.setAcceptInsecureCerts(true);
			    }
			
		}*/
		
		public String getScreenshot(String testCaseName, WebDriver driver) throws IOException
		{
			// Agar driver null aa raha hai, toh ThreadLocal se uthao
		    if (driver == null) {
		        driver = getDriver(); 
		    }
			
			TakesScreenshot ts = (TakesScreenshot)driver;
			File source = ts.getScreenshotAs(OutputType.FILE);
			File file = new File(System.getProperty("user.dir") + "//reports//" + testCaseName + ".png");
			FileUtils.copyFile(source, file);
			return System.getProperty("user.dir") + "//reports//" + testCaseName + ".png";
			
		}
		
		
		@BeforeMethod(alwaysRun=true)
		public LandingPage launchApplication() throws IOException
		{
			initializeDriver();
			landingPage = new LandingPage(getDriver());	
			landingPage.goTO();
			return landingPage;
			
		}
		
		@AfterMethod(alwaysRun=true)
		public void tearDown()
		{
			getDriver().quit();
			driver.remove();
		}
		
		public List<HashMap<String, String>> getJsonDataToMap(String filePath) throws IOException
		{
			//read jason to string
			String jSonContent = FileUtils.readFileToString(new File(filePath),
					StandardCharsets.UTF_8);
			
			// String to HashMap- Jakson Databind
			ObjectMapper mapper = new ObjectMapper();
			List<HashMap<String,String>> data = mapper.readValue(jSonContent, new TypeReference<List<HashMap<String,String>>>(){});
			return data;
		}	
	
	}
