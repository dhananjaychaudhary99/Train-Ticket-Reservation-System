# Train Ticket Reservation System

A Java-based console application designed to simplify train ticket reservations. The project aims to provide essential railway reservation operations, including train search, passenger management, seat availability, ticket booking, PNR generation, and ticket cancellation.

> **Project Status:** Under Development

## Overview

The Train Ticket Reservation System is a Core Java and Maven-based project developed to demonstrate object-oriented programming, application design, data management, input validation, and exception handling.

The initial implementation is planned to use in-memory data storage without requiring an external database or web interface.

## Live Demo

Visit the project website:

**[Train Ticket Reservation System – Live Website](https://dhananjaychaudhary99.github.io/Train-Ticket-Reservation-System/)**

> **Note:** This GitHub Pages link provides the project's website. The Java console application itself is intended to run locally and cannot be executed directly through GitHub Pages.

## Planned Features

- **Train Management:** Add, view, and manage train information.
- **Train Search:** Search for trains using relevant journey details.
- **Passenger Management:** Maintain passenger information.
- **Seat Availability:** Check available seats before booking.
- **Ticket Booking:** Book tickets for passengers.
- **PNR Generation:** Generate a unique Passenger Name Record (PNR) for each booking.
- **PNR Verification:** Retrieve booking information using a PNR number.
- **Ticket Cancellation:** Cancel existing reservations and update seat availability.
- **Input Validation:** Validate user inputs and booking details.
- **Exception Handling:** Handle invalid inputs and application errors appropriately.

*These are planned features; their implementation will be updated as development progresses.*

## Technology Stack

| Technology | Purpose |
|---|---|
| Java 17+ | Core application development |
| Maven | Project management and build automation |
| Git | Version control |
| GitHub | Source code hosting and collaboration |
| JUnit | Automated testing (planned) |

## Project Structure

The project follows the standard Maven directory convention:

```text
Train-Ticket-Reservation-System/
│
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/
│   │   │       └── booking/
│   │   │           └── train/
│   │   └── resources/
│   │
│   └── test/
│       ├── java/
│       └── resources/
│
├── .gitignore
├── LICENSE
├── README.md
└── pom.xml
```

Additional Java classes and test files will be added as the application develops.

## Prerequisites

Install the following software:

- Java Development Kit (JDK) 17 or later
- Apache Maven 3.9 or later
- Git

Verify your installations:

```bash
java -version
javac -version
mvn -version
git --version
```

## Getting Started

### 1. Clone the Repository

```bash
git clone https://github.com/dhananjaychaudhary99/Train-Ticket-Reservation-System.git
```

### 2. Open the Project Directory

```bash
cd Train-Ticket-Reservation-System
```

### 3. Build and Test

After the application source code and tests have been added, run:

```bash
mvn clean test
```

### 4. Package the Application

```bash
mvn clean package
```

### 5. Run the Application

The execution command will be documented after the main application entry point and build configuration are implemented.

## Learning Objectives

This project aims to strengthen practical knowledge of:

- Object-Oriented Programming (OOP)
- Classes and Objects
- Encapsulation and Abstraction
- Collections Framework
- Exception Handling
- Input Validation
- Modular Application Design
- Maven Build Lifecycle
- Unit Testing
- Git and GitHub

## Future Improvements

Potential enhancements include:

- Database integration using MySQL.
- Persistent storage of passenger and booking records.
- Graphical user interface.
- REST API integration.
- User authentication and authorization.
- Improved booking management and reporting.

These enhancements are not part of the initial implementation scope.

## Testing

Automated tests will be added to verify core application functionality, including:

- Train search.
- Seat availability.
- Ticket booking.
- PNR generation and retrieval.
- Ticket cancellation.
- Input validation and error handling.

Test results will be documented after the corresponding tests have been implemented and executed.

## Contributing

Contributions, suggestions, and improvements are welcome.

1. Fork the repository.
2. Create a new branch.
3. Make your changes.
4. Test your changes.
5. Submit a pull request with a clear description.

## License

This project is licensed under the MIT License. See the [LICENSE](LICENSE) file for details.

## Author

**Dhananjay Chaudhary**

GitHub: [@dhananjaychaudhary99](https://github.com/dhananjaychaudhary99)

---

If you find this project useful, consider giving the repository a star!
