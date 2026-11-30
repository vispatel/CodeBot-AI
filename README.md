<div align="center">🤖 CodeBot AI
Your Personal Programming Assistant
Think in code. Build with confidence. Learn by creating.
<p>
  <img src="https://img.shields.io/badge/Java-21-orange?style=for-the-badge&logo=openjdk&logoColor=white" alt="Java 21">
  <img src="https://img.shields.io/badge/Spring%20Boot-4.x-6DB33F?style=for-the-badge&logo=springboot&logoColor=white" alt="Spring Boot">
  <img src="https://img.shields.io/badge/Maven-Build%20Tool-C71A36?style=for-the-badge&logo=apachemaven&logoColor=white" alt="Maven">
  <img src="https://img.shields.io/badge/Status-Starter%20Project-blue?style=for-the-badge" alt="Starter project">
</p></div>


✨ About the Project
CodeBot AI is a Java-based project starter for building a personal AI programming assistant. The goal is to create a helpful coding companion that can support learners and developers with programming questions, code explanations, debugging guidance, and problem-solving practice.

This repository currently contains the Spring Boot application foundation. The AI engine, chat API, and user interface are not included in this ZIP yet; they can be added as the project develops.
---

## 📑 Table of Contents

- [✨ Overview](#-overview)
- [🧰 Tech Stack](#-tech-stack)
- [📁 Project Structure](#-project-structure)
- [⚙️ Prerequisites](#-prerequisites)
- [🛠️ Getting Started](#-getting-started)
- [🧪 Running Tests](#-running-tests)
- [🔧 Configuration](#-configuration)
- [🗺️ Roadmap](#-roadmap)
- [📚 Helpful Resources](#-helpful-resources)

---

## ✨ Overview

🌱 **Codebot** is a Java web project built on **Spring Boot 4.1.2** using **Spring Web MVC**. The project is currently a clean starter: the application runs, the test context loads, and the foundation is in place for adding your own features.

---

## 🧰 Tech Stack

| 🔹 Component  | 📌 Version / Detail                 |
| ------------- | ----------------------------------- |
| ☕ Language    | Java 21                             |
| 🍃 Framework   | Spring Boot 4.1.2                   |
| 🌐 Web         | Spring Boot Starter WebMVC          |
| 🔁 Dev Tools   | Spring Boot DevTools (runtime only) |
| 🧪 Testing     | Spring Boot WebMVC Test, JUnit 5    |
| 📦 Build Tool  | Maven (with the included wrapper)   |

---

## 📁 Project Structure

```text
codebot/
├── 📄 pom.xml                       # Maven configuration and dependencies
├── 🧭 mvnw / mvnw.cmd               # Maven wrapper scripts (Linux/macOS & Windows)
├── 📂 .mvn/wrapper/                 # Maven wrapper settings
├── 📂 src/
│   ├── 📂 main/
│   │   ├── ☕ java/com/codebot/codebot/
│   │   │   └── CodebotApplication.java   # 🚪 Application entry point
│   │   └── 📂 resources/
│   │       ├── ⚙️ application.properties  # App configuration
│   │       ├── 📂 static/                 # 🖼️ Static assets (CSS, JS, images)
│   │       └── 📂 templates/              # 📝 Server-side view templates
│   └── 📂 test/
│       └── ☕ java/com/codebot/codebot/
│           └── CodebotApplicationTests.java  # 🧪 Context-load test
└── 🙈 .gitignore
```

---

## ⚙️ Prerequisites

Before you begin, make sure you have:

- ☕ **JDK 21** or newer installed
- 🌍 An internet connection (the first build downloads dependencies)

> 💡 You do **not** need to install Maven separately. The included wrapper downloads the correct version for you.

---

## 🛠️ Getting Started

### 1️⃣ Clone the repository

```bash
git clone <your-repo-url>
cd codebot
```

### 2️⃣ Build the project

**🐧 Linux / 🍎 macOS**
```bash
./mvnw clean install
```

**🪟 Windows**
```cmd
mvnw.cmd clean install
```

### 3️⃣ Run the application

**🐧 Linux / 🍎 macOS**
```bash
./mvnw spring-boot:run
```

**🪟 Windows**
```cmd
mvnw.cmd spring-boot:run
```

🎉 Once it starts, the app runs on Spring Boot's default port **`8080`**: open [http://localhost:8080](http://localhost:8080) in your browser.

> ℹ️ Right now there are no pages or endpoints defined yet, so you'll see a 404 response. That's expected for a fresh project. Add a controller to start serving content.

---

## 🧪 Running Tests

```bash
./mvnw test          # 🐧 Linux / 🍎 macOS
mvnw.cmd test        # 🪟 Windows
```

The included `CodebotApplicationTests` test checks that the Spring application context loads successfully. ✅

---

## 🔧 Configuration

All configuration lives in `src/main/resources/application.properties`. The current file contains only:

```properties
spring.application.name=codebot
```

📌 Add settings here as your project grows, such as the server port:

```properties
server.port=9090
```

---

## 🗺️ Roadmap

- [x] 🏗️ Project scaffolding with Spring Boot 4.1.2 and Maven
- [x] 🧪 Basic application context test
- [ ] 🌐 Add REST or web controllers
- [ ] 🎨 Add templates or a front end
- [ ] 🗄️ Add a data layer
- [ ] 🔐 Add security

---

## 📚 Helpful Resources

- 📖 [Spring Boot Reference Documentation](https://docs.spring.io/spring-boot/4.1.2/reference/)
- 🌐 [Spring Web MVC Guide](https://docs.spring.io/spring-boot/4.1.2/reference/web/servlet.html)
- 🔁 [Spring Boot DevTools](https://docs.spring.io/spring-boot/4.1.2/reference/using/devtools.html)
- 🎓 [Building a RESTful Web Service](https://spring.io/guides/gs/rest-service/)
- 📦 [Apache Maven Documentation](https://maven.apache.org/guides/index.html)

---

<p align="center">
  Made with ☕ and 🍃 · Happy coding! 🚀
</p>
