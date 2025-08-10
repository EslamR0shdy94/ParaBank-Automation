# Bank Website Automation - TestNG & Selenium

## 🎯 Objective
This project contains automated tests for an Bank website ([Para Bank](https://parabank.parasoft.com/parabank/index.htm)) focusing on:

✅ User Authentication:
-Successful login and logout from different pages
-Negative login scenarios (empty/invalid username or password)

✅ Account Management:
-Opening new savings accounts and verifying in Accounts Overview
-Viewing accounts and transaction history

✅ Bill Payment:
-Valid bill payment and success message verification
-Negative bill payment scenarios (empty fields, invalid formats, zero/negative amounts)

✅ Transactions Search: 
-Searching by transaction ID, amount, date, and date range
-Handling invalid and empty search inputs

✅ Loan Requests:
-Valid loan requests and approval/denial verification
-Negative loan scenarios (empty, zero, or negative values)

✅ Funds Transfer:
-Valid transfers between accounts
-Negative transfers (empty, invalid, zero, or negative amounts)

✅ Update Contact Information:
-Successful contact info updates
-Negative update attempts (empty fields, invalid formats)

---

## 🧪 Test Suites & Test Cases

### 1️⃣ Open Account Test
| Test Case | Description |
|-----------|-------------|
| **TC01** | Open new savings account |

### 2️⃣ Accounts Overview Test
| Test Case | Description |
|-----------|-------------|
| **TC02** | Verify newly created account appears in Accounts Overview |

### 3️⃣ Bill Pay Test with Invalid Data
| Test Case | Description |
|-----------|-------------|
| **TC03** | Empty form submission |
| **TC04** | Test Bill Pay with Empty Account |
| **TC05** | Test Bill Pay with Empty Address |
| **TC06** | Test Bill Pay with Empty amount |
| **TC07** | Test Bill Pay with Empty City |
| **TC08** | Test Bill Pay with Empty Mobile Number |
| **TC09** | Test Bill Pay with Empty Payee Name |
| **TC10** | Test Bill Pay with Empty State |
| **TC11** | Test Bill Pay with Empty Verify Account |
| **TC12** | Test Bill Pay with Empty ZIP Code |
| **TC13** | Test Bill Pay with Invalid (Numeric) City |
| **TC14** | Test Bill Pay with Invalid (Numeric) Payee Name |
| **TC15** | Test Bill Pay with Invalid (Numeric) State |
| **TC16** | Test Bill Pay with Negative amount |
| **TC17** | Test Bill Pay with Non-numeric (Alphabet) Mobile Number |
| **TC18** | Test Bill Pay with Non-numeric (Alphabet) ZIP Code |
| **TC19** | Test Bill Pay with Non-Numeric Account |
| **TC20** | Test Bill Pay with Non-numeric amount |
| **TC21** | Test Bill Pay with Non-Numeric Verify Account |
| **TC22** | Test Bill Pay with Zero amount |
| **TC23** | Test if Transfer fails due to negative balance in From Account |
| **TC24** | Test if Transfer fails due to zero balance in From Account |

### 4️⃣ Bill Pay Test with Valid Data
| Test Case | Description |
|-----------|-------------|
| **TC25** | Pay a bill and verify success message |

### 5️⃣ Find Transactions Negative Test
| Test Case | Description |
|-----------|-------------|
| **TC26** | Search with (alphabets) on date range |
| **TC27** | Search with empty Amount field |
| **TC28** | Search with Empty date Field |
| **TC29** | Search with empty date range |
| **TC30** | Search with Empty Transaction ID Field |
| **TC31** | Search with invalid date format |
| **TC32** | Search with Invalid date range |
| **TC33** | Search with invalid Transaction ID |
| **TC34** | Search with Negative Amount |
| **TC35** | Search with non-numeric amount |
| **TC36** | Search with Not date Format (alphabets) |
| **TC37** | Search with reversed date Format |
| **TC38** | Search with reversed date range |
| **TC39** | Search with Wrong Transaction ID |

### 6️⃣ Find Transactions Test
| Test Case | Description |
|-----------|-------------|
| **TC40** | Search for transaction by ID |
| **TC41** | Search for transactions by amount |
| **TC42** | Search for transactions by date range |
| **TC43** | Search for transactions by specific date |

### 7️⃣ Login Negative Tests
| Test Case | Description |
|-----------|-------------|
| **TC44** | Login with empty password |
| **TC45** | Login with empty username |
| **TC46** | Login with empty username and password |
| **TC47** | Login with invalid password |
| **TC48** | Login with invalid username |

### 8️⃣ Login Tests
| Test Case | Description |
|-----------|-------------|
| **TC49** | Test successful login |

### 9️⃣ Logout Test
| Test Case | Description |
|-----------|-------------|
| **TC50** | User can log out successfully From Home Page |
| **TC51** | User can log out successfully from Account Overview page |
| **TC52** | User can log out successfully from Bill Pay page |
| **TC53** | User can log out successfully from Find Transactions page |
| **TC54** | User can log out successfully from Open New Account page |
| **TC55** | User can log out successfully from Request Loan page |
| **TC56** | User can log out successfully from Transfer Funds page |
| **TC57** | User can log out successfully from Update Contact Info page |

### 🔟 Request Loan Negative Test
| Test Case | Description |
|-----------|-------------|
| **TC58** | Loan Request with Empty Down Payment |
| **TC59** | Loan Request with Empty Loan Amount |
| **TC60** | Loan Request with Negative Account |
| **TC61** | Loan Request with Negative Down Payment |
| **TC62** | Loan Request with Negative Loan Amount |
| **TC63** | Loan Request with Zero Account |
| **TC64** | Loan Request with Zero Loan Amount |
| **TC65** | Request loan with valid amount and verify approval or denial |

### 1️⃣1️⃣ Request Loan Test
| Test Case | Description |
|-----------|-------------|
| **TC66** | Loan Request with Zero Down Payment |
| **TC67** | Request loan with valid amount and verify approval or denial |

### 1️⃣2️⃣ Transfer Funds Negative Test
| Test Case | Description |
|-----------|-------------|
| **TC68** | Transfer funds from account with positive balance to zero balance account with zero amount |
| **TC69** | Transfer funds from account with Negative or Zero balance to Positive balance account with Negative amount |
| **TC70** | Transfer funds from account with positive balance to zero balance account with Empty amount |
| **TC71** | Transfer funds from account with positive balance to zero balance account with (Alphabets) amount |
| **TC72** | Transfer funds from account with positive balance to zero balance account with Negative amount |
| **TC73** | Transfer funds from account with Negative or Zero balance to Positive balance account with Positive amount |

### 1️⃣3️⃣ Transfer Funds Test
| Test Case | Description |
|-----------|-------------|
| **TC74** | Transfer funds from account with positive balance to zero balance account |

### 1️⃣4️⃣ Update Contact Info Negative Test
| Test Case | Description |
|-----------|-------------|
| **TC75** | try to Update contact information with empty forms |
| **TC76** | try to Update contact information with empty Address |
| **TC77** | try to Update contact information with empty city |
| **TC78** | try to Update contact information with empty first name |
| **TC79** | try to Update contact information with empty first name (duplicate case) |
| **TC80** | try to Update contact information with empty Phone |
| **TC81** | try to Update contact information with empty State |
| **TC82** | try to Update contact information with empty Zip Code |
| **TC83** | try to Update contact information with (Alphabets) Phone |
| **TC84** | try to Update contact information with (Alphabets) Zip Code |
| **TC85** | try to Update contact information with numeric city |
| **TC86** | try to Update contact information with numeric first name |
| **TC87** | try to Update contact information with numeric first name (duplicate case) |
| **TC88** | try to Update contact information with numeric State |

### 1️⃣5️⃣ Update Contact Info Test
| Test Case | Description |
|-----------|-------------|
| **TC89** | Update contact information successfully |                                                                     |

Each test case includes: objective, steps, expected results, screenshots, and pass/fail criteria.

---

## 🧑‍💻 Tech Stack
- Java 17+
- Selenium WebDriver
- TestNG
- Maven
- Page Object Model (POM)

---

## 🏗️ Project Structure

```bash
automation-saucedemo [ecommerce_automation]
│
├── src
│   └── test
│       └── java
│       │     ├── pages          # Page Object classes for each page
│       │     ├── Tests          # TestNG test classes
│       │     └── utils          # Utility classes (e.g. AdminInitializer)
│       │ 
│       │
│       │
│       └── resources
│               └── testng.xml          # TestNG suite configuration
│
├── target
│       └── surefire-reports
│                     └── index.html      # TestNG generated report
│                              
│
├── pom.xml                    # Maven dependencies & build config
└── README.md                  # Project documentation
```
## ⚙️ Setup Instructions

### ✅ Prerequisites
- JDK 17 or higher
- Maven installed and configured
- IntelliJ IDEA or Eclipse

### 📥 Installation Steps
```bash
git clone https://github.com/EslamR0shdy94/parabank-automation.git
mvn clean install
```

### 🧪 Running Tests
```bash
mvn clean test
```
### 📊 Generate Allure Report with screen shots for both pass/fail tests
```bash
allure serve target/allure-results
```
---

## 👨‍💻 Author

- **Eslam Roshdy**
- [LinkedIn](www.linkedin.com/in/eslam-roshdy-a638b2175)
- Email: esroshdy22@gmail.com

---