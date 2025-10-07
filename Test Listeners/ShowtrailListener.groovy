import com.kms.katalon.core.annotation.*
import com.kms.katalon.core.context.TestCaseContext
import com.kms.katalon.core.context.TestSuiteContext

class ShowtrailListener {

	@BeforeTestCase
	def beforeTestCase(TestCaseContext testCaseContext) {
		println "===== STARTING TEST CASE ====="
		println "Test Case ID: " + testCaseContext.getTestCaseId()
	}

	@AfterTestCase
	def afterTestCase(TestCaseContext testCaseContext) {
		println "===== FINISHED TEST CASE ====="
		println "Test Case ID: " + testCaseContext.getTestCaseId()
		println "Status: " + testCaseContext.getTestCaseStatus()
	}

	@AfterTestSuite
	def afterTestSuite(TestSuiteContext testSuiteContext) {
		println "===== FINISHED TEST SUITE ====="
		println "Test Suite ID: " + testSuiteContext.getTestSuiteId()
	}
}
