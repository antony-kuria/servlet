# ServletJpaDemo

A Java web application demonstrating the integration of **Jakarta Servlets**, **JPA/Hibernate ORM**, and **MySQL database persistence**. The project is packaged as a WAR file and designed to run on a Jakarta EE compatible application server.

## 🚀 Technologies Used

- **Java 24**
- **Maven**
- **Jakarta Servlet API 6.1**
- **Jakarta MVC API 3.0**
- **Jakarta Resource API 2.1**
- **Hibernate ORM 7.0.4.Final**
- **MySQL Connector/J 9.4**
- **JAXB Runtime 4.0.5**
- **JUnit 5.13**
- **WAR Deployment**

## 📋 Prerequisites

Install the following before running the project:

- JDK 24+
- Apache Maven 3.9+
- MySQL Server 8+
- Jakarta EE 10/11 compatible server:
  - Apache Tomcat 11+
  - Eclipse GlassFish
  - WildFly

Verify your environment:

```bash
java -version
mvn -version
mysql --version
```
## 🗄️ Database Configuration

The application uses MySQL with Hibernate ORM.

Create a database:

```sql
CREATE DATABASE servlet_jpa_demo;
```

Configure your persistence settings in:

```
src/main/resources/META-INF/persistence.xml
```

Example:

```xml
<persistence-unit name="demoPU">

    <provider>
        org.hibernate.jpa.HibernatePersistenceProvider
    </provider>

    <properties>

        <property 
            name="jakarta.persistence.jdbc.driver"
            value="com.mysql.cj.jdbc.Driver"/>

        <property
            name="jakarta.persistence.jdbc.url"
            value="jdbc:mysql://localhost:3306/servlet_jpa_demo"/>

        <property
            name="jakarta.persistence.jdbc.user"
            value="root"/>

        <property
            name="jakarta.persistence.jdbc.password"
            value="password"/>

        <property
            name="hibernate.hbm2ddl.auto"
            value="update"/>

        <property
            name="hibernate.show_sql"
            value="true"/>

    </properties>

</persistence-unit>
```

## 🏗️ Build the Application

Clone the project:

```bash
git clone <repository-url>
cd ServletJpaDemo
```

Build the WAR package:

```bash
mvn clean package
```

Generated file:

```
target/ServletJpaDemo-1.0-SNAPSHOT.war
```

## 🚢 Deploying the Application

Deploy the WAR file to a Jakarta-compatible server.

### Apache Tomcat Example

Copy:

```
target/ServletJpaDemo-1.0-SNAPSHOT.war
```

into:

```
<TOMCAT_HOME>/webapps/
```

Start Tomcat:

Linux/macOS:

```bash
./bin/startup.sh
```

Windows:

```cmd
bin\startup.bat
```

Access:

```
http://localhost:8080/ServletJpaDemo-1.0-SNAPSHOT
```

## 🔌 Application Features

This project demonstrates:

- Jakarta Servlet request handling
- MVC-style web application structure
- Hibernate entity persistence
- MySQL database integration
- CRUD database operations
- JPA entity management
- Server-side deployment using WAR

## 🧩 Example Servlet

Example servlet mapping:

```java
@WebServlet("/users")
public class UserServlet extends HttpServlet {

    protected void doGet(
            HttpServletRequest request,
            HttpServletResponse response
    ) throws IOException {

        response.getWriter()
                .println("ServletJpaDemo Running");
    }
}
```

## 🗃️ Example Entity

Example JPA entity:

```java
@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue
    private Long id;

    private String username;

    private String email;
}
```

## 🧪 Running Tests

Execute JUnit tests:

```bash
mvn test
```

## 📦 Dependency Overview

### Jakarta Servlet API

Provides HTTP request and response handling for web applications.

### Jakarta MVC API

Provides MVC framework support for Jakarta web applications.

### Jakarta Resource API

Provides resource management and connectivity APIs.

### Hibernate ORM

Handles object-relational mapping and persistence operations.

### MySQL Connector/J

Provides JDBC connectivity between Hibernate and MySQL.

### JAXB Runtime

Provides XML binding support required by Jakarta technologies.

### JUnit 5

Used for automated testing.

## 🛠️ Development Notes

- The project uses Java 24.
- The application is packaged as a WAR file.
- Servlet container dependencies are marked as `provided` because the application server supplies them.
- Hibernate manages persistence through JPA APIs.
- Database credentials should be configured externally in production environments.

## 📄 License

This project is intended for learning and demonstration purposes.
