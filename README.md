# 🎥 SyncWatch v2: The Secure Monolith

SyncWatch is a real-time, full-stack application designed to allow users to watch local video files together in perfect synchronization. Originally a lightweight P2P prototype, v2 has been completely re-architected into a hardened, database-backed Spring Boot monolith featuring enterprise-grade security, robust WebSocket management, and a unified React interface.

## ✨ Key Features

* **🔒 Stateless Authentication:** Comprehensive user registration and login system secured by Spring Security 6, utilizing auto-expiring JSON Web Tokens (JWT).
* **🛑 Session Management (The Room Bouncer):** Server-side connection tracking via Spring WebSocket events that strictly limits rooms to a maximum of two users, mitigating WebRTC collisions.
* **⚡ Bulletproof P2P WebRTC Video:** Live camera and microphone feeds routed directly browser-to-browser. Enhanced with an intelligent ICE Candidate Queueing System to eliminate STUN server race conditions.
* **⏱️ Real-Time Synchronization & Chat:** Isolated STOMP WebSocket topics ensure that any timeline interactions (pause, play, scrub) are instantly synchronized within the room, accompanied by an integrated real-time chat functionality for seamless communication.
* **📦 Unified Deployment:** The React Vite build is compiled directly into the Spring Boot static directory, enabling the entire full-stack application to be served and routed from a single port.

## 🛠️ Tech Stack

**Frontend:**
* React.js (Vite)
* WebRTC API (Google STUN integration)
* SockJS & STOMP.js (WebSocket client)

**Backend:**
* Java 17 & Spring Boot 3
* Spring Security 6 (JWT Filter Chain)
* Spring Data JPA & Hibernate
* MySQL Database
* Spring WebSocket & STOMP Messaging

## 🚀 Getting Started

### 📋 Prerequisites
Ensure you have the following installed on your local environment:
* **Java 17+** & **Maven**
* **Node.js** & **npm**
* **MySQL Server** (Running locally on port 3306)
* **Ngrok** (For P2P network testing)

### 1️⃣ Database & Environment Setup
Create a local MySQL database named `syncwatch`.
Secure your application by providing database credentials and a JWT secret via your system's Environment Variables before initiating the backend:
* `DB_PASSWORD` = Your local MySQL root password
* `JWT_SECRET` = A secure, long hex string (e.g., a 256-bit cryptographic secret)

### 2️⃣ The Unified Build Process
SyncWatch v2 operates as a single fused application. Follow these steps to build the unified deployment:

1. Navigate to your React frontend directory and generate the production build:
   ```bash
   npm run build
   ```
2. Copy the contents of the generated `/dist` folder.
3. Paste the contents into the Spring Boot backend directory at `src/main/resources/static/` (Create the `static` folder if it does not already exist).

### 3️⃣ Run the Server
Initialize the Spring Boot application using your preferred IDE or via Maven:

```bash
./mvnw spring-boot:run
```
The full-stack application (UI, REST API, and WebSockets) is now operational at `http://localhost:8080`.

### 4️⃣ Testing with Collaborators (Ngrok)
To facilitate a WebRTC P2P connection with an external user, establish a secure tunnel to your local port 8080:

```bash
ngrok http 8080
```
Share the generated `https://...` Ngrok URL with your collaborator. The application utilizes relative routing, ensuring CORS and WebSockets automatically adapt to the Ngrok domain.

---
*Built by Abhijeet Soni*
