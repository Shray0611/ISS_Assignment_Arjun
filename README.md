# ISS Assignment – Java Web Application

A Java-based web application developed using **Java, Jakarta Servlets, JSP, HTML, CSS, JavaScript, and Apache Tomcat**.

## Technology Stack

- Java 17
- Jakarta Servlets
- JSP (JavaServer Pages)
- Apache Tomcat 10.1.x
- HTML, CSS, JavaScript
- Git

## Prerequisites

Ensure the following software is installed:

1. **JDK 17 or compatible version**
2. **Apache Tomcat 10.1.x**
3. **Git**
4. **Visual Studio Code**

## 1. Clone the Repository

Open Git Bash or a terminal and execute:

```bash
git clone <YOUR_REPOSITORY_URL>
cd ISS_ASSIGNMENT
```

## 2. Apache Tomcat Server Setup and Configuration

This project uses **Apache Tomcat 10.1.x** as its web server and servlet container.

### Step 1: Download Apache Tomcat

1. Visit the official Apache Tomcat website:
   https://tomcat.apache.org/download-10.cgi
2. Download the **Windows ZIP distribution** under Tomcat 10.1.x.
3. Extract the downloaded ZIP file.

Example installation directory:

```text
C:\apache-tomcat-10.1.x
```

### Step 2: Configure Tomcat Environment Variables

Open Git Bash and configure the Tomcat installation path:

```bash
TOMCAT="/c/apache-tomcat-10.1.x"

export CATALINA_HOME="$TOMCAT"
export CATALINA_BASE="$TOMCAT"
```

**Note:** Replace the example path with your actual Tomcat installation directory.

### Step 3: Configure Jakarta Servlet API

Tomcat 10.1 provides the Jakarta Servlet API required to compile the servlet classes.

The Servlet API JAR is located at:

```text
<TOMCAT_HOME>/lib/servlet-api.jar
```

This JAR will be included in the Java compilation classpath.

**Important:** Do not copy or package another Servlet API JAR inside the deployed application. Tomcat already provides it.

## 3. Deploy the Web Application

From the repository root, execute:

```bash
mkdir -p "$TOMCAT/webapps/ISS_WebApp"

cp -r java/isswebapp/webapp/. "$TOMCAT/webapps/ISS_WebApp/"
```

The application will be deployed inside Tomcat's `webapps` directory.

Expected deployment structure:

```text
webapps/
└── ISS_WebApp/
    ├── index.jsp
    ├── login.jsp
    ├── register.jsp
    ├── welcome.jsp
    └── WEB-INF/
        └── web.xml
```

## 4. Compile Java Servlet Classes

Navigate to the repository root and execute:

```bash
mkdir -p "$TOMCAT/webapps/ISS_WebApp/WEB-INF/classes"

javac -cp "$TOMCAT/lib/servlet-api.jar" \
-d "$TOMCAT/webapps/ISS_WebApp/WEB-INF/classes" \
java/isswebapp/src/*.java
```

This command compiles all Java servlet classes and places the generated `.class` files inside Tomcat's `WEB-INF/classes` directory.

## 5. Start the Apache Tomcat Server

To start the server using Git Bash:

```bash
"$TOMCAT/bin/startup.bat"
```

Once started, Tomcat will run on port `8080` by default.

To stop the server:

```bash
"$TOMCAT/bin/shutdown.bat"
```

## 6. Access the Web Application

After successfully starting Tomcat, open a browser and access the following URLs:

| Resource | URL |
|---|---|
| Home Page | http://localhost:8080/ISS_WebApp/ |
| Hello Servlet | http://localhost:8080/ISS_WebApp/hello |
| Login Page | http://localhost:8080/ISS_WebApp/login.jsp |
| Registration Page | http://localhost:8080/ISS_WebApp/register.jsp |

## 7. Updating the Application

Whenever changes are made to the application, follow the appropriate steps.

### Updating Java Servlet Files

Recompile the Java files:

```bash
javac -cp "$TOMCAT/lib/servlet-api.jar" \
-d "$TOMCAT/webapps/ISS_WebApp/WEB-INF/classes" \
java/isswebapp/src/*.java
```

Restart Tomcat if required.

### Updating JSP, HTML, CSS or JavaScript Files

Copy the updated web application files:

```bash
cp -r java/isswebapp/webapp/. "$TOMCAT/webapps/ISS_WebApp/"
```

Refresh the browser to view the changes.

## 8. Troubleshooting

### 1. CATALINA_HOME Environment Variable Error

Ensure that the Tomcat environment variables are configured correctly:

```bash
export CATALINA_HOME="$TOMCAT"
export CATALINA_BASE="$TOMCAT"
```

### 2. HTTP 404 – Not Found

Check the following:

- The application is deployed inside `webapps/ISS_WebApp`.
- Java servlet classes are compiled inside `WEB-INF/classes`.
- Servlet URL mappings are configured correctly.
- The requested URL matches the application context path.

### 3. Jakarta Servlet Import Errors

Ensure that the Tomcat 10.1 `servlet-api.jar` is included in the compilation classpath.

Also, verify that the project uses `jakarta.servlet` imports rather than the older `javax.servlet` package.

### 4. Port 8080 Already in Use

Another application may already be using port 8080.

Either stop the existing process or modify the port configuration in:

```text
<TOMCAT_HOME>/conf/server.xml
```

### 5. Tomcat Does Not Start

Check the Tomcat logs located inside:

```text
<TOMCAT_HOME>/logs/
```

Review the logs for compilation, configuration, or port-related errors.

---

## Project Information

**Project:** ISS Assignment – Java Web Application

**Server:** Apache Tomcat 10.1.x

**Language:** Java 17

**Technologies:** Java, Jakarta Servlets, JSP, HTML, CSS, JavaScript

**Deployment:** Apache Tomcat Web Application Server