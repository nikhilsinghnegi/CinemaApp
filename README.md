
# CinemaApp

CinemaApp is a movie streaming application consisting of:
- **React** – Frontend
- **Spring Boot** – Upload and Playback Service
- **PostgreSQL** – Database
- **MinIO** – Object Storage

## Prerequisites

Make sure the following tools are installed:

- Docker Desktop
- Java (JDK)
- Node.js and npm

## Project Setup and Execution

Follow the steps below to start all application components.

### 1. Start PostgreSQL and MinIO Containers

Open a terminal and navigate to the project root directory:

```bash
cd /d D:\CinemaApp
```

Run the following command:

```bash
docker compose up
```

To run the containers in the background:

```bash
docker compose up -d
```

### 2. Start the Spring Boot Upload and Playback Service

Open a new terminal and navigate to the target directory:

```bash
cd /d D:\CinemaApp\UploadAndPlaybackService\target
```

Run the Spring Boot application:

```bash
java "-Duser.timezone=Asia/Kolkata" -jar .\upload-playback-service-1.0-SNAPSHOT.jar
```

This starts the Upload and Playback Service with the timezone configured to `Asia/Kolkata`.

### 3. Start the React Frontend

Open another terminal and navigate to the frontend directory:

```bash
cd /d D:\CinemaApp\frontend
```

Install dependencies (if not already installed):

```bash
npm install
```

Start the React development server:

```bash
npm run dev
```

The frontend will typically be available at:

```text
http://localhost:5173
```

Check the terminal for the actual development server URL.

## Startup Order

Start the application components in the following order:

1. **PostgreSQL and MinIO** – Start using Docker Compose.
2. **Spring Boot Upload and Playback Service** – Start the backend.
3. **React Frontend** – Start the frontend development server.

## Stopping the Application

To stop the React frontend and Spring Boot service, press:

```text
Ctrl + C
```

To stop the Docker containers, navigate to the project root:

```bash
cd /d D:\CinemaApp
```

Run:

```bash
docker compose down
```

## Project Directory Structure

```text
D:\CinemaApp
│
├── UploadAndPlaybackService
│   └── target
│       └── upload-playback-service-1.0-SNAPSHOT.jar
│
├── frontend
│   └── React application
│
└── docker-compose.yml
```

## Important Notes

- Ensure Docker Desktop is running before starting the containers.
- Make sure PostgreSQL and MinIO are running before starting the Spring Boot service.
- Start the frontend only after the backend service is running.
- Ensure the required application configuration and environment variables are set correctly.
