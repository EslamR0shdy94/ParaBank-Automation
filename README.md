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

### 1️⃣ Login Tests
| Test Case | Description |
|-----------|-------------|
| **TC01** | Test successful login |

### 2️⃣ Login Negative Tests
| Test Case | Description |
|-----------|-------------|
| **TC02** | Login with empty password |
| **TC03** | Login with empty username |
| **TC04** | Login with empty username and password |
| **TC05** | Login with invalid password |
| **TC06** | Login with invalid username |

### 3️⃣ Open Account Test
| Test Case | Description |
|-----------|-------------|
| **TC07** | Open new Checking account |
| **TC08** | Open new savings account |

### 4️⃣ Accounts Overview Test
| Test Case | Description |
|-----------|-------------|
| **TC09** | Verify newly created account appears in Accounts Overview |

### 5️⃣ Find Transactions Negative Test
| Test Case | Description |
|-----------|-------------|
| **TC10** | Search with (alphabets) on date range |
| **TC11** | Search with empty Amount field |
| **TC12** | Search with Empty date Field |
| **TC13** | Search with empty date range |
| **TC14** | Search with Empty Transaction ID Field |
| **TC15** | Search with invalid date format |
| **TC16** | Search with Invalid date range |
| **TC17** | Search with invalid Transaction ID |
| **TC18** | Search with Negative Amount |
| **TC19** | Search with non-numeric amount |
| **TC20** | Search with Not date Format (alphabets) |
| **TC21** | Search with reversed date Format |
| **TC22** | Search with reversed date range |
| **TC23** | Search with Wrong Transaction ID |

### 6️⃣ Find Transactions Test
| Test Case | Description |
|-----------|-------------|
| **TC24** | Search for transaction by ID |
| **TC25** | Search for transactions by amount |
| **TC26** | Search for transactions by date range |
| **TC27** | Search for transactions by specific date |

### 7️⃣ Transfer Funds Negative Test
| Test Case | Description |
|-----------|-------------|
| **TC28** | Transfer funds from account with positive balance to zero balance account with zero amount |
| **TC29** | Transfer funds from account with Negative or Zero balance to Positive balance account with Negative amount |
| **TC30** | Transfer funds from account with positive balance to zero balance account with Empty amount |
| **TC31** | Transfer funds from account with positive balance to zero balance account with (Alphabets) amount |
| **TC32** | Transfer funds from account with positive balance to zero balance account with Negative amount |
| **TC33** | Transfer funds from account with Negative or Zero balance to Positive balance account with Positive amount |

### 8️⃣ Transfer Funds Test
| Test Case | Description |
|-----------|-------------|
| **TC34** | Transfer funds from account with positive balance to zero balance account |

### 9️⃣ Bill Pay Test with Invalid Data
| Test Case | Description |
|-----------|-------------|
| **TC35** | Test All forms Empty submission |
| **TC36** | Test Bill Pay with Empty Account |
| **TC37** | Test Bill Pay with Empty Address |
| **TC38** | Test Bill Pay with Empty amount |
| **TC39** | Test Bill Pay with Empty City |
| **TC40** | Test Bill Pay with Empty Mobile Number |
| **TC41** | Test Bill Pay with Empty Payee Name |
| **TC42** | Test Bill Pay with Empty State |
| **TC43** | Test Bill Pay with Empty Verify Account |
| **TC44** | Test Bill Pay with Empty ZIP Code |
| **TC45** | Test Bill Pay with Invalid (Numeric) City |
| **TC46** | Test Bill Pay with Invalid (Numeric) Payee Name |
| **TC47** | Test Bill Pay with Invalid (Numeric) State |
| **TC48** | Test Bill Pay with Negative amount |
| **TC49** | Test Bill Pay with Non-numeric (Alphabet) Mobile Number |
| **TC50** | Test Bill Pay with Non-numeric (Alphabet) ZIP Code |
| **TC51** | Test Bill Pay with Non-Numeric Account |
| **TC52** | Test Bill Pay with Non-numeric amount |
| **TC53** | Test Bill Pay with Non-Numeric Verify Account |
| **TC54** | Test Bill Pay with Zero amount |
| **TC55** | Test if Transfer fails due to Negative balance in From Account |
| **TC56** | Test if Transfer fails due to zero balance in From Account |

### 🔟 Bill Pay Test with Valid Data
| Test Case | Description |
|-----------|-------------|
| **TC57** | Pay a bill and verify success message |

### 1️⃣1️⃣ Request Loan Negative Test
| Test Case | Description |
|-----------|-------------|
| **TC58** | Loan Request with Empty Down Payment |
| **TC59** | Loan Request with Empty Loan Amount |
| **TC60** | Loan Request with Negative Account |
| **TC61** | Loan Request with Negative Down Payment |
| **TC62** | Loan Request with Negative Loan Amount |
| **TC63** | Loan Request with Zero Account |
| **TC64** | Loan Request with Zero Loan Amount |
| **TC65** | Request loan with Account Lower Than Loan |

### 1️⃣2️⃣ Request Loan Test
| Test Case | Description |
|-----------|-------------|
| **TC66** | Loan Request with Zero Down Payment |
| **TC67** | Request loan with valid amount and verify approval or denial |

### 1️⃣3️⃣ Update Contact Info Negative Test
| Test Case | Description |
|-----------|-------------|
| **TC68** | try to Update contact information with empty forms |
| **TC69** | try to Update contact information with empty Address |
| **TC70** | try to Update contact information with empty city |
| **TC71** | try to Update contact information with empty first name |
| **TC72** | try to Update contact information with empty Last Name |
| **TC73** | try to Update contact information with empty Phone |
| **TC74** | try to Update contact information with empty State |
| **TC75** | try to Update contact information with empty Zip Code |
| **TC76** | try to Update contact information with (Alphabets) Phone |
| **TC77** | try to Update contact information with (Alphabets) Zip Code |
| **TC78** | try to Update contact information with numeric city |
| **TC79** | try to Update contact information with numeric first name |
| **TC80** | try to Update contact information with numeric Last Name |
| **TC81** | try to Update contact information with numeric State |

### 1️⃣4️⃣ Update Contact Info Test
| Test Case | Description |
|-----------|-------------|
| **TC82** | Update contact information successfully |

### 1️⃣5️⃣ Logout Test
| Test Case | Description |
|-----------|-------------|
| **TC83** | User can log out successfully From Home Page |
| **TC84** | User can log out successfully from Account Overview page |
| **TC85** | User can log out successfully from Bill Pay page |
| **TC86** | User can log out successfully from Find Transactions page |
| **TC87** | User can log out successfully from Open New Account page |
| **TC88** | User can log out successfully from Request Loan page |
| **TC89** | User can log out successfully from Transfer Funds page |
| **TC90** | User can log out successfully from Update Contact Info page |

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

## 👨‍💻 Author

- **Eslam Roshdy**
- [LinkedIn](www.linkedin.com/in/eslam-roshdy-a638b2175)
- Email: esroshdy22@gmail.com

---
