import com.kms.katalon.core.annotation.AfterTestCase
import com.kms.katalon.core.context.TestCaseContext
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import java.nio.file.Files
import java.nio.file.Paths

class FailureListener {

    @AfterTestCase
    def takeScreenshotIfFailed(TestCaseContext testCaseContext) {
        println("🔍 [DEBUG] Listener executed for test case: ${testCaseContext.getTestCaseId()}")
        
        if (testCaseContext.getTestCaseStatus() == 'FAILED') {
            println("❌ [DEBUG] Test case failed. Preparing to capture screenshot...")

            String folderPath = "Screenshots"
            String timestamp = new Date().format('yyyyMMdd_HHmmss')
            String screenshotPath = "${folderPath}/Failure_${timestamp}.png"

            try {
                if (!Files.exists(Paths.get(folderPath))) {
                    Files.createDirectories(Paths.get(folderPath))
                    println("📁 [DEBUG] Screenshots folder created at: ${folderPath}")
                }

                WebUI.takeScreenshot(screenshotPath)
                WebUI.comment("❌ Screenshot taken at ${screenshotPath}")
            } catch (Exception e) {
                println("🚨 [ERROR] Failed to take screenshot: " + e.message)
            }
        } else {
            println("✅ [DEBUG] Test case passed, no screenshot taken.")
        }
    }
}
