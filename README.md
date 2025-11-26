# Nokia Movie Task Resolution

## Initial Setup

I decided to create the initial setup using the IntelliJ IDEA Ultimate New Project Spring Boot wizard.

**The project configuration is as follows:**

- **Name:** NokiaMovieTask
- **Language:** Java
- **Type:** Maven
- **Group:** com.nokia
- **Artifact**: nokia-movie-task
- **Package name**: com.nokia.movietask
- **JDK:** temurin-17
- **Packaging:** JAR
- **Spring Boot:** 4.0.0
- **Dependencies:** Spring Web, Spring Data JPA, H2 Database

To complete the setup, I created a simple in-memory H2 database data source with no authentication by opening `application.properties`, pasting the lines below, and then clicking the gutter icon next to the URL.

I also disabled the normal Spring Boot startup logs to keep the console clean.

```ini
spring.datasource.url=jdbc:h2:file:/data/nokia
spring.datasource.driverClassName=org.h2.Driver
logging.level.root=OFF
spring.jpa.hibernate.ddl-auto=update
```

## ER Diagram

```mermaid
erDiagram
  MOVIE {
    string title PK
    string director_name PK
    int  length_seconds
  }

  MOVIE_ACTOR {
    string title PK
    string director_name PK
    string actor_name PK
  }

  PERSON {
    string name PK
    string nationality
  }

  PERSON ||--o{ MOVIE : "directs"
  PERSON ||--o{ MOVIE_ACTOR : "acts in"

  MOVIE ||--o{ MOVIE_ACTOR : "has actors"
```

## Development

To run the application, open `NokiaMovieTaskApplication` and press Run. This class starts a Spring application in console mode only, disabling the embedded web server. It then executes `ConsoleRunner.run()`, which reads user input, validates the syntax of commands using regex patterns, and routes it either to the help command, which prints the available commands and their flags, or to one of the three basic commands: list, add, or delete.

The code follows a three-layer architecture consisting of entity classes, service classes, and repository interfaces. The repositories extend `JpaRepository` from Spring Data JPA, which already provides the most common CRUD operations out of the box.

## Tutorials used

- [Tutorial: Create your first Spring application | IntelliJ IDEA Documentation](https://www.jetbrains.com/help/idea/your-first-spring-application.html)
- [Tutorial: Explore Spring support features | IntelliJ IDEA Documentation](https://www.jetbrains.com/help/idea/spring-support-tutorial.html#create-repo)
- [Spring Boot With H2 Database | Baeldung](https://www.baeldung.com/spring-boot-h2-database)
- [Spring Boot Without A Web Server | Baeldung](https://www.baeldung.com/spring-boot-no-web-server)
- [Getting Started | Accessing Data with JPA](https://spring.io/guides/gs/accessing-data-jpa)
