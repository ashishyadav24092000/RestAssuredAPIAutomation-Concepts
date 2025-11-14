# RestAssured API Automation – Concepts (Beginner to Advanced)

A complete **REST Assured API Automation Framework** designed for learning and interview preparation.  
This repository covers everything from **beginner-level basics** to **advanced frameworks**, including  
best practices, data-driven testing, logging, assertions, and TestNG integration.

---

## 🚀 Features Covered (Beginner → Advanced Order)

### ✅ **1. REST Assured Basics**
- What is API testing?
- HTTP methods (GET, POST, PUT, DELETE, PATCH)
- REST Assured setup  
- Simple GET & POST requests  
- Validations using `Hamcrest` matchers  
- Basic JSON parsing

---

### ✅ **2. Request & Response Handling**
- Query Params, Path Params  
- Headers & Cookies  
- Response extraction  
- JSONPath & POJO parsing  
- Serialization & Deserialization

---

### ✅ **3. Framework Concepts**
- Page Object Model (POM) style for APIs  
- Request Builder + Response Validator  
- Environment management  
- Config manager (properties reader)  
- Custom utilities (logger, json reader, excel reader)

---

### ✅ **4. Advanced REST Assured Features**
- SpecBuilder (RequestSpec & ResponseSpec)  
- Filters (logs, custom logging)  
- Authentication  
  - Bearer token  
  - OAuth2  
  - API Key  
- File Upload / Download  
- Schema validation

---

### ✅ **5. TestNG Integration**
- Test structure  
- Groups  
- Suites (testng.xml)  
- Parameters  
- Retry logic  
- Listeners & reporting

---

### ✅ **6. Data Driven Testing**
- Test data from:
  - JSON
  - Excel
  - Properties  
- Parameterization  
- DTO/POJO Model classes  

---

### ✅ **7. Framework Utilities Included**
- Logger utility  
- Excel reader  
- JSON reader  
- API response logger  
- Config manager  
- Custom assertions  

---

### 📁 Project Structure
src
├── main
│ ├── java
│ ├── resources
├── test
│ ├── java
│ ├── resources
pom.xml
.gitignore
README.md


---

## 🛠️ Technology Stack
- **Java 8+**
- **REST Assured**
- **TestNG**
- **Maven**
- **Hamcrest**
- **Jackson/Gson**
- **Log4j / SLF4J**

---

## ▶️ How to Run Tests
### Run entire suite
- CLick on the file /Test case you want to run and select run as "testNG" 

### Run with TestNG XML
CLick on the xml file /Test suite you want to run and select run as "testNG"
