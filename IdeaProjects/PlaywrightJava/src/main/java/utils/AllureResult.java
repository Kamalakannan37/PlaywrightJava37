package utils;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class AllureResult {
    public static void cleanAllureReults() throws IOException {
        Path resultsPath = Paths.get("allure-results");
        if (Files.exists(resultsPath)){
            Files.walk(resultsPath).map(Path::toFile).forEach(File::delete);
        }
    }
    @SuppressWarnings("CatchAndPrintStackTrace")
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
