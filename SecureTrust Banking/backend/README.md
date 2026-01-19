# SecureTrust Bank - JavaFX Application

A complete banking application built with JavaFX, featuring login authentication, savings accounts, deposits, and automatic interest calculations.

## Default Login Credentials

### Test Users (10 Sample Customers)

| Name | Email | Password | Account Types |
|------|-------|----------|---|
| Mooki Letswalo | mooki@bac.bw | 123456 | Savings |
| Naledi Mthembu | naledi@bac.bw | password1 | Investment + Cheque |
| Thabo Nkosi | thabo@bac.bw | pass123 | Savings |
| Lindiwe Dlamini | lindiwe@bac.bw | secure99 | Investment |
| Kagiso Mabuza | kagiso@bac.bw | pwd2024 | Cheque + Savings |
| SecureTrust Corp | admin@securetrust.bw | corp123 | Investment (Company) |
| Boitumelo Sepako | boitumelo@bac.bw | work456 | Savings + Investment |
| Amara Khumalo | amara@bac.bw | bank789 | Cheque |
| Sipho Mkize | sipho@bac.bw | invest01 | Savings + Cheque |
| Mpilo Ncube | mpilo@bac.bw | safe999 | Investment |


## Project Structure

```
backend/
├── src/
│   ├── main/
│   │   ├── java/com/securetrust/
│   │   │   ├── MainApp.java              # Application entry point
│   │   │   ├── controller/
│   │   │   │   ├── LoginController.java  # Login logic
│   │   │   │   └── DashboardController.java  # Dashboard logic
│   │   │   ├── dao/
│   │   │   │   └── BankingDao.java       # Database access layer
│   │   │   └── model/
│   │   │       ├── BaseAccount.java      # Abstract base class (inheritance)
│   │   │       ├── AccountOperations.java # Interface (polymorphism)
│   │   │       ├── SavingsAccount.java   # Extends BaseAccount
│   │   │       ├── InvestmentAccount.java # Extends BaseAccount
│   │   │       ├── ChequeAccount.java    # Extends BaseAccount
│   │   │       ├── Customer.java         # Customer model
│   │   │       ├── Account.java          # Account entity
│   │   │       ├── Transaction.java      # Transaction entity
│   │   │       ├── CustomerType.java     # Enum: INDIVIDUAL, COMPANY
│   │   │       ├── AccountType.java      # Enum: SAVINGS, INVESTMENT, CHEQUE
│   │   │       └── TransactionType.java  # Enum: DEPOSIT, WITHDRAWAL, INTEREST
│   │   └── resources/
│   │       ├── login.fxml               # Login UI
│   │       ├── dashboard.fxml           # Dashboard UI
│   │       └── data.sql                 # Sample data
│   └── test/
│       └── SavingsAccountTest.java      # 30+ comprehensive unit tests
└── pom.xml                               # Maven configuration

```

## Technologies Used

- **JavaFX 21**: Modern desktop UI framework
- **Java 17**: Latest LTS Java version
- **H2 Database**: In-memory relational database
- **Maven**: Build and dependency management
- **JUnit 5**: Unit testing framework

