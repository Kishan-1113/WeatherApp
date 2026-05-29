# 🌦️ WeatherApp

A beautiful Java Spring Boot weather dashboard that delivers live weather data with MongoDB caching and a polished UI.

---

## ✨ Project Summary

WeatherApp is a responsive weather dashboard built with Spring Boot and MongoDB. It offers a clean static user interface, fast weather lookup, and cached responses to improve performance for repeated searches.

### Key features

- 🌍 Live weather search by city or region
- 🧠 MongoDB caching for repeat queries
- ⚡ REST API endpoint for JSON data
- 🎛️ Weather unit toggle (Celsius / Fahrenheit)
- 💾 Saved search history in the browser
- 📦 Easy local development and deployment

---

## 🧱 Tech Stack

- Java 21
- Spring Boot 3.5.7
- Spring Web
- Spring Data MongoDB
- Jackson for JSON parsing
- Lombok for cleaner model code
- Static HTML/CSS/JS dashboard UI

---

## 🚀 Requirements

- Java 21 or newer
- Maven wrapper (`mvnw`)
- MongoDB running locally on `localhost:27017`
- Valid weather API key

---

## ⚙️ Configuration

The app loads configuration from environment variables and supports an optional `.env` file.

### Required environment variable

- `WEATHER_API_KEY` — your weather provider access key

### Optional environment variables

- `USER_NAME` — placeholder security username
- `PASSWORD` — placeholder security password

### Example `.env`

```properties
WEATHER_API_KEY=your_api_key_here
USER_NAME=admin
PASSWORD=secret
```

> 🔒 Keep your API key private and do not commit `.env` to GitHub.

---

## 🌐 Default Ports

- `8080` — default Spring Boot HTTP port

### Change port

Use one of these methods:

- `SERVER_PORT=8090` environment variable
- `server.port=8090` in `src/main/resources/application.properties`

---

## ▶️ Run Locally

### 1. Start MongoDB

Make sure MongoDB is running on `localhost:27017`.

### 2. Set environment variables

PowerShell example:

```powershell
$env:WEATHER_API_KEY="your_api_key_here"
```

### 3. Start the app

```powershell
cd "c:\Users\Kishan Bhadra\Desktop\JavaWebProject\WeatherApp"
.\mvnw spring-boot:run
```

### 4. Build and run the jar

```powershell
.\mvnw clean package -DskipTests
java -jar target\new_parts-0.0.1-SNAPSHOT.jar
```

---

## 🌎 How to Access

Open your browser and visit:

- `http://localhost:8080/` — root URL redirect to dashboard
- `http://localhost:8080/weather/region.html` — weather dashboard page
- `http://localhost:8080/weather/api/{region}` — JSON API endpoint

### Example API call

```text
http://localhost:8080/weather/api/London
```

---

## 📦 Deployment

### Build for production

```powershell
.\mvnw clean package -DskipTests
```

### Run the packaged application

```powershell
java -jar target\new_parts-0.0.1-SNAPSHOT.jar
```

### Deploy to a server

1. Install Java 21 on the host machine
2. Install MongoDB or connect to a remote MongoDB cluster
3. Set `WEATHER_API_KEY` in the environment
4. Copy `target/new_parts-0.0.1-SNAPSHOT.jar`
5. Start the application with `java -jar`
6. Optionally configure Nginx/Apache for reverse proxy and SSL

---

## 🔧 Project Structure

```
WeatherApp/
├── src/main/java/com/exmpl/new_parts
│   ├── Controllers
│   ├── Model
│   ├── Repository
│   └── Services
├── src/main/resources/static/weather/region.html
└── src/main/resources/application.properties
```

---

## 🧪 API Endpoints

| Endpoint | Method | Description |
|---|---|---|
| `/` | GET | Redirects to the dashboard |
| `/weather/region.html` | GET | Weather dashboard UI |
| `/weather/api/{region}` | GET | JSON weather response for a region |
| `/weather/city/{region}` | GET | Redirects to dashboard with city query |

---

## 💡 Notes & Tips

- The UI is a static page that calls the backend API for weather data.
- MongoDB cache failures are handled gracefully, so the app still works even if MongoDB is unavailable.
- If you want to replace the weather provider, update `WeatherServices.java`.

---

## 🧰 Troubleshooting

- If the app does not start:
  - Confirm Java 21 is installed
  - Confirm MongoDB is running
  - Confirm `WEATHER_API_KEY` is configured

- If the dashboard fails to load weather data:
  - Check the browser console for JavaScript errors
  - Verify the API endpoint returns valid JSON
  - Ensure the API key is correct and active

- If you see API errors:
  - Inspect `/weather/api/{region}` directly
  - Review logs for request failures and origin issues

---

## 🙌 Enjoy

This README is designed for GitHub and should make the project easy to understand, run, and deploy. If you'd like, I can also add a `LICENSE` and GitHub repository badges next. 
