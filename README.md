# Selenium Automation Framework

![Java](https://img.shields.io/badge/Java-17-orange)
![Selenium](https://img.shields.io/badge/Selenium-4.18-green)
![TestNG](https://img.shields.io/badge/TestNG-7.8-blue)
![Maven](https://img.shields.io/badge/Maven-3.x-red)
![CI](https://github.com/thrilokyabankuru/selenium-automation-framework/actions/workflows/test-run.yml/badge.svg)

## 🎯 About
A production-ready Selenium automation framework built with Java, 
following Page Object Model design pattern with CI/CD integration.

## 🛠️ Tech Stack
- **Java 17** | **Selenium 4** | **TestNG** | **Maven**
- **Page Object Model (POM)** — maintainable test architecture
- **ExtentReports** — HTML reporting with screenshots
- **GitHub Actions** — CI/CD pipeline (runs on every push)
- **WebDriverManager** — automatic driver management

## 📁 Project Structure
src/
├── main/java/
│   ├── pages/          # Page Object classes
│   └── utils/          # ExtentReportManager
└── test/java/
├── tests/          # Test classes
└── utils/          # BaseTest setup

## ✅ Test Cases Covered
| Test Case | Description | Status |
|---|---|---|
| validLoginTest | Login with valid credentials | ✅ Pass |
| invalidLoginTest | Login with wrong credentials | ✅ Pass |
| emptyUsernameTest | Login with empty username | ✅ Pass |
| emptyPasswordTest | Login with empty password | ✅ Pass |
| emptyBothFieldsTest | Login with both fields empty | ✅ Pass |

## 📊 Reporting — Two Strategies
**Level 2 (master branch)** — Screenshot on failure only. Ideal for fast CI/CD feedback.

**Level 3 (feature/level3-reports branch)** — Screenshot after every step. Ideal for compliance/audit projects.

Reports saved with timestamp:

reports/TestReport_2026-07-10_13-15-01.html
## 🚀 How to Run
```bash
mvn test
```

## ⚙️ Configuration
All test config in `src/test/resources/config.properties`:

baseUrl=https://opensource-demo.orangehrmlive.com/web/index.php/auth/login
username=Admin
password=admin123

## 🔄 CI/CD
Tests run automatically on every GitHub push via GitHub Actions.

## 👨‍💻 Author
**Thrilokya Bankuru** — SDET | QA Automation Engineer
- GitHub: https://github.com/thrilokyabankuru
