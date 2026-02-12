📱 Mobile Appium Automation Framework

Automation framework for mobile application testing using Appium, Java, and TestNG.
This project demonstrates scalable, maintainable, and structured mobile test automation for Android applications.

🚀 Project Overview

This repository contains an end-to-end mobile test automation framework built using:

✅ Appium

✅ Java

✅ TestNG

✅ Maven

✅ Page Object Model (POM)

✅ Android Emulator / Real Device

The framework is designed for:

UI automation testing

Regression testing

Smoke testing

Cross-device execution

CI/CD integration

🛠️ Tech Stack
Tool / Technology	Purpose
Java	Programming Language
Appium	Mobile Automation
TestNG	Test Framework
Maven	Build Management
Android Studio	Emulator & SDK
GitHub	Version Control
📂 Project Structure
Mobile-Appium-Automation/
│
├── src/main/java
│   ├── base/               # Driver setup & base classes
│   ├── pages/              # Page Object classes
│   ├── utils/              # Utility classes
│
├── src/test/java
│   ├── tests/              # Test classes
│
├── testng.xml              # TestNG configuration
├── pom.xml                 # Maven dependencies
└── README.md               # Project documentation

⚙️ Framework Design

This framework follows Page Object Model (POM) design pattern:

🔹 Separation of test logic and page elements

🔹 Reusable methods

🔹 Clean and maintainable code

🔹 Easy to scale

📋 Prerequisites

Make sure the following are installed:

Java JDK 8 or higher

Maven

Node.js

Appium Server

Android Studio

Android SDK

Real Device or Android Emulator

🔧 Setup Instructions
1️⃣ Clone the Repository
git clone https://github.com/testing-qualityLogicLab/Mobile-Appium-Automation.git
cd Mobile-Appium-Automation

2️⃣ Install Dependencies
mvn clean install

3️⃣ Start Appium Server
appium

4️⃣ Start Emulator or Connect Device

Make sure:

USB Debugging is enabled (for real device)

Device is visible using:

adb devices

5️⃣ Run Tests
mvn test


Or run using:

testng.xml

🧪 Test Execution

Run all tests:

mvn clean test


Run specific test:

mvn -Dtest=TestClassName test

📊 Reporting

Test results are generated in:

/test-output/


You can integrate:

Extent Reports

Allure Reports

Jenkins reports

🔄 CI/CD Integration

This framework can be integrated with:

Jenkins

GitHub Actions

Azure DevOps

Example Jenkins command:

mvn clean test

📱 Supported Platform

Android (Real Device & Emulator)

Can be extended for iOS

📌 Key Features

✔ Page Object Model
✔ Reusable utilities
✔ Configurable capabilities
✔ Easy environment setup
✔ Maven build management
✔ CI/CD ready

👨‍💻 Author

Santosh Chandrawanshi
QA Automation Engineer
Passionate about Test Automation & Quality Engineering

🤝 Contribution

Feel free to fork this repository and raise a pull request for improvements.

⭐ If You Like This Project

Please give it a ⭐ on GitHub!
