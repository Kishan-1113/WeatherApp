# WeatherApp

A clean Spring Boot weather dashboard that fetches live weather data from an external API and caches responses in MongoDB.

## Project Overview

WeatherApp is a Java Spring Boot application that provides:
- A modern static weather dashboard UI served from `src/main/resources/static/weather/region.html`
- A backend REST API endpoint at `/weather/api/{region}`
- Local caching through MongoDB for faster repeat lookups
- A user-friendly search interface with saved history and unit toggling

## Technology Stack

- Java 21
- Spring Boot 3.5.7
- Spring Web
- Spring Data MongoDB
- Jackson for JSON processing
- Lombok for model boilerplate reduction

## Required Services

- Java 21 or later
- MongoDB running locally on `localhost:27017` (default)
- A valid weather API key

## Configuration

The application supports environment-based configuration and optional `.env` file loading.

### Required environment variables

- `WEATHER_API_KEY` — your weather API access key

### Optional environment variables

- `USER_NAME` and `PASSWORD` — placeholder values if Spring Security is enabled later

### Example `.env`

```properties
WEATHER_API_KEY=your_api_key_here
USER_NAME=admin
PASSWORD=secret
```

## Ports

- Default Spring Boot HTTP port: `8080`
- Override using:
  - `SERVER_PORT=8090` (environment variable)
  - or `server.port=8090` in `application.properties`

> Note: the application may use another port if overridden by your system or environment.

## Run Locally

### 1. Start MongoDB

Ensure MongoDB is running locally on `localhost:27017`.

### 2. Set the API key

On Windows PowerShell:

```powershell
$env:WEATHER_API_KEY="your_api_key_here"
```

### 3. Run the app

```powershell
cd "c:\Users\Kishan Bhadra\Desktop\JavaWebProject\WeatherApp"
.\mvnw spring-boot:run
```

Or build and run the packaged jar:

```powershell
.\mvnw clean package -DskipTests
java -jar target\new_parts-0.0.1-SNAPSHOT.jar
```

## Accessing the App

Open your browser and go to:

- `http://localhost:8080/` — redirects to the weather dashboard
- `http://localhost:8080/weather/region.html` — dashboard page
- `http://localhost:8080/weather/api/{region}` — JSON endpoint, e.g. `/weather/api/London`

## Deployment

### Build for production

```powershell
.\mvnw clean package -DskipTests
```

### Run the jar

```powershell
java -jar target\new_parts-0.0.1-SNAPSHOT.jar
```

### Deploy to a server

- Install Java 21 on the target host
- Start MongoDB or configure a remote MongoDB instance
- Set `WEATHER_API_KEY` in the environment or in an `.env` file
- Copy the generated `target/new_parts-0.0.1-SNAPSHOT.jar`
- Run the app with `java -jar`
- Configure a reverse proxy (Nginx, Apache) if you want a custom domain or SSL

## Notes

- The application gracefully handles MongoDB cache failures, so it still works if the cache is unavailable.
- The UI is a static HTML dashboard and fetches live data from `/weather/api/{region}`.
- If you need a different weather provider, update the implementation in `WeatherServices.java`.

## Project Structure

- `src/main/java/com/exmpl/new_parts` — application source code
- `src/main/resources/static/weather/region.html` — static UI page
- `src/main/resources/application.properties` — Spring Boot configuration

## Troubleshooting

- If the app does not start, verify Java and MongoDB are both running.
- If `/weather/api/{region}` returns an error, ensure `WEATHER_API_KEY` is valid and configured.
- If the UI does not display weather, open browser console to inspect fetch errors.

