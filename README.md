# TQFit – Workout Planner

TQFit is a workout planning application developed as part of the **Test i Qualitat** course at the Universitat Autònoma de Barcelona (UAB), during the 2026–2027 academic year.

The application allows users to manage exercises, create workout plans and organize training sessions.

## Features

- Exercise management and catalogue.
- Workout plan creation and management.
- Workout session management.
- Exercise and equipment compatibility validation.
- Workout generation based on user preferences.
- Export functionality.

## Technologies

- **Java 17**
- **Spring Boot 3.5.7**
- **Maven**
- **JUnit 5**
- **Mockito**
- **Apache POI**
- **Checkstyle**
- **GitHub Actions**

## Architecture

The application follows the **Model-View-Controller (MVC)** architectural pattern, separating business logic, user interaction and application control.

## Requirements

- Java 17 or higher
- Maven 3.9 or higher

## Running the application

Clone the repository:

```bash
git clone https://github.com/MarcGalvany/TQFit.git
cd TQFit
```

Run the application:

```bash
mvn spring-boot:run
```

## Running the tests

Execute the complete test suite with:

```bash
mvn test
```

To run the complete verification process, including the configured quality checks:

```bash
mvn verify
```

## Continuous Integration

The project uses **GitHub Actions** to automatically execute the build, tests and code quality checks.

The CI workflow is triggered when changes are integrated into the `main` branch. The repository also uses branch protection rules to prevent merges when the required checks fail.

## Authors

- Marc Galvany Pardo
- Pau Barredo Aranda

## Academic context

Developed for the course **Test i Qualitat – 2026/2027** at the Universitat Autònoma de Barcelona (UAB).# TQFit