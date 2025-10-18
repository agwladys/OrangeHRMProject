# OrangeHRM_AutoProject

Selenium + TestNG + Maven framework for OrangeHRM demo site with ExtentReports, Log4j2 logging, and automatic screenshots on failure. Ready for GitHub and Jenkins CI.

## Tech
- Java 17, Selenium 4, TestNG, WebDriverManager
- ExtentReports 5 (HTML report in `test-output/ExtentReport.html`)
- Log4j2
- Jenkinsfile included

## Run Locally
```bash
mvn clean test
```

## Configure
Edit `config.properties`:
```
baseUrl=https://opensource-demo.orangehrmlive.com/
username=Admin
password=admin123
browser=chrome
implicitWait=10
headless=false
```

## Jenkins
1. Push to GitHub.
2. In Jenkins, create a Pipeline job pointing to your repo.
3. Ensure **Maven tool** named `Maven3` is configured.
4. Run the pipeline. Extent report will appear under **Build > HTML Report**.

## Structure
- `src/main/java/base/BaseTest.java`: WebDriver setup/teardown + report init
- `src/main/java/pages/LoginPage.java`: POM for login
- `src/main/java/utilities/*`: Config, Report, Logger, Screenshots, Listener
- `src/test/java/testcases/LoginTest.java`: Valid & invalid login tests
