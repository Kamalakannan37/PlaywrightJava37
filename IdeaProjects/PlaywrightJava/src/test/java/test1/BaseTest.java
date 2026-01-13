package test1;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.WaitUntilState;
import factory.PlaywrightFactory;
import org.testng.annotations.*;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import static utils.AllureResult.generateReport;

public class BaseTest  {

    protected Page page;


    @BeforeSuite
    public static void cleanAllureReults() throws IOException {
        Path resultsPath = Paths.get("allure-results");
        if (Files.exists(resultsPath)){
            Files.walk(resultsPath).map(Path::toFile).forEach(File::delete);
        }
    }

    @Parameters("browser")
    @BeforeMethod
    public void setup(String browser) throws IOException {

        page = PlaywrightFactory.initBrowser(browser);
        //page.navigate("https://www.abhibus.com/");
       // page.navigate("https://rahulshettyacademy.com/seleniumPractise/#/");
        page.navigate(
                "https://rahulshettyacademy.com/seleniumPractise/#/",
                new Page.NavigateOptions().setWaitUntil(WaitUntilState.COMMIT)
        );

    }

    @AfterMethod
    public void tearDown() {
        PlaywrightFactory.closeBrowser();

    }

    @AfterSuite
    public static void generateReport(){
        try{

            ProcessBuilder builder = new ProcessBuilder("cmd.exe","/c", "start","C:\\Users\\Yoga\\IdeaProjects\\PlaywrightJava\\target\\allure.bat","exit /b");
            //builder.redirectErrorStream(true);
            Process process = builder.start();
            process.waitFor();
            process.destroyForcibly();

        } catch (IOException | InterruptedException e) {
            e.printStackTrace();
        }
    }



}
