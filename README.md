# 🧪 Selenium Web Automation – DemoQA Login Page Testing

This project automates testing of the [DemoQA Login Page](https://demoqa.com/login) using **Selenium WebDriver**, written in **Java**, and built with **IntelliJ IDEA**. It covers various login scenarios to validate the functionality and behavior of the web application's login feature.

---

## 📁 Project Structure

```

Testing1/
├── Main.java
├── ValidLoginTest.java
├── InvalidPasswordTest.java
├── EmptyFieldsTest.java
└── RegisterButtonTest.java

````

### 🔍 File Descriptions
- `Main.java`: Entry point to launch the browser
- `ValidLoginTest.java`: Tests login with correct username and password
- `InvalidPasswordTest.java`: Tests login with valid username and invalid password
- `EmptyFieldsTest.java`: Tests login behavior with empty input fields
- `RegisterButtonTest.java`: Verifies redirection when the register button is clicked

---

## 🛠 Technologies Used

- **Java**
- **Selenium WebDriver**
- **Chrome WebDriver**
- **IntelliJ IDEA**
- **Maven for dependency management**

---

## 🚀 Getting Started

### 1. Clone the Repository
```bash
git clone https://github.com/your-username/Testing1.git
cd Testing1
````

### 2. Set Up Environment

* Install **Java JDK** (version 8 or above)
* Install **Chrome** browser
* Download and configure **ChromeDriver** (add to system PATH)
* Open the project in **IntelliJ IDEA**

### 3. Add Selenium Dependencies

If you're using Maven, add the following to your `pom.xml`:

```xml
<dependency>
  <groupId>org.seleniumhq.selenium</groupId>
  <artifactId>selenium-java</artifactId>
  <version>4.21.0</version>
</dependency>
```

### 4. Run Tests

Open each test class in IntelliJ and click **Run** or right-click → **Run 'ClassName'**.

---

## 📚 What I Learned

* Automating web applications using **Selenium**
* Interacting with web elements (fields, buttons, links)
* Using **XPath**, **ID**, and **CSS selectors**
* Handling multiple test scenarios and edge cases
* Building readable and maintainable test scripts
* Managing test execution through IntelliJ
* Understanding the structure of a simple test automation suite

---

## 🚧 Future Enhancements

* Add test result assertions and logging
* Use **TestNG** to manage multiple test suites
* Generate test reports
* Integrate data-driven testing (CSV/JSON)
* Add multi-browser support (Firefox, Edge, etc.)

---

## 👩‍💻 Author

**Jasmi Pavithra**
Software Engineering Undergraduate
Passionate about test automation and quality assurance
[LinkedIn](https://www.linkedin.com/in/alankarage-jasmi-pavithra-b11099251/)

---

## 📄 License

This project is open source under the [MIT License](LICENSE).

```
