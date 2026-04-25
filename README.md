🔐 JWT Authentication & Third-Party API Integration

This project demonstrates a secure backend application built using Spring Boot, implementing JWT-based authentication along with third-party API integration (NASA APOD API).

🚀 Features
🔑 JWT Authentication (Login & Token Validation)
🔐 Secure API endpoints using Spring Security
🌐 Integration with external API (NASA APOD)
⚙️ Environment-based configuration for API keys
🧱 Layered Architecture (Controller → Service → DTO)
🛠️ Tech Stack
Java 17
Spring Boot
Spring Security
JWT (JSON Web Token)
RestTemplate (External API calls)
Maven
📂 Project Structure
com.security.authentication
│
├── Controller
├── Service
├── Service.Impl
├── Dto
├── Security
└── Config
🔗 External API Used

NASA Astronomy Picture of the Day (APOD)

https://api.nasa.gov/planetary/apod
⚙️ Configuration

Set your API key using environment variables:

application.yml
api:
  key: ${api_key}
  url: https://api.nasa.gov/planetary/apod
Set Environment Variable (Windows)
setx api_key YOUR_API_KEY
