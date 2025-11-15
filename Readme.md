# Tic-Tac-Toe Microservices

A distributed Tic-Tac-Toe game built with Spring Boot microservices architecture, featuring service discovery, distributed tracing, and a React frontend.

## 🏗️ Architecture

This project implements a microservices architecture with the following components:

### Backend Services

- **Eureka Server** - Service discovery and registration
- **Game Service** (Port 8081) - Game logic and orchestration
- **Board Service** (Port 8082) - Board state management
- **Player Service** (Port 8084) - Player management
- **Turn Service** (Port 8083) - Turn management and validation

### Infrastructure

- **Jaeger** - Distributed tracing and monitoring
- **Frontend** (Port 80) - React-based web interface

### Not Implemented (Future Work)

- **Config Server** - Centralized configuration management
- **API Gateway** - Single entry point and routing

## 🚀 Features

- **Multiple Game Modes**: Human vs Human, Human vs Computer, Computer vs Computer
- **Service Discovery**: Automatic service registration with Eureka
- **Distributed Tracing**: Request tracing across services with Jaeger
- **Containerized Deployment**: Full Docker Compose setup
- **Real-time Debugging**: API request/response monitoring in frontend
- **Responsive UI**: Mobile and desktop friendly interface

## 📋 Prerequisites

Before running this project, ensure you have the following installed:

### Required

- **Docker** (v20.10 or higher) - [Install Docker](https://docs.docker.com/get-docker/)
- **Docker Compose** (v2.0 or higher) - Usually included with Docker Desktop

### Optional (for development)

- **Java 21** - For local development
- **Maven 3.9+** - For building services locally
- **Node.js 16+** - For frontend development

## 🛠️ Quick Start

### 1. Clone the Repository

```bash
git clone <repository-url>
cd tictactoe-micro-services
```

### 2. Build and Run with Docker Compose

```bash
# Build and start all services
docker-compose up --build

# Or run in background
docker-compose up --build -d
```

### 3. Access the Application

- **Game Frontend**: <http://localhost> (Port 80)
- **Eureka Dashboard**: <http://localhost:8761>
- **Jaeger UI**: <http://localhost:16686>
- **Game Service API**: <http://localhost:8081>
- **Board Service API**: <http://localhost:8082>
- **Turn Service API**: <http://localhost:8083>
- **Player Service API**: <http://localhost:8084>

## 🎮 How to Play

1. **Open the frontend** at <http://localhost>
2. **Create a game**:
   - Enter names for Player X and Player O
   - Select player types (HUMAN or COMPUTER)
   - Click "Start Game"
3. **Play the game**:
   - Human players: Click on cells to make moves
   - Computer players: Moves are made automatically
4. **Monitor the game**: Watch API requests in the debug panels
5. **Start over**: Click "New Game" when finished

## 🐳 Docker Commands

### Basic Operations

```bash
# Start all services
docker-compose up

# Start with rebuild
docker-compose up --build

# Start in background
docker-compose up -d

# Stop all services
docker-compose down

# Stop and remove volumes
docker-compose down -v
```

### Individual Services

```bash
# Start specific service
docker-compose up eureka-server
docker-compose up game-service
docker-compose up frontend

# View logs
docker-compose logs game-service
docker-compose logs -f frontend  # Follow logs

# Restart service
docker-compose restart game-service
```

### Cleanup

```bash
# Remove containers and networks
docker-compose down

# Remove everything including images
docker-compose down --rmi all

# Clean up Docker system
docker system prune -a
```

## 📁 Project Structure

```
tictactoe-micro-services/
├── docker-compose.yml              # Main orchestration file
├── pom.xml                        # Parent Maven configuration
├── services/
│   ├── eureka-server/             # Service discovery
│   │   ├── src/
│   │   ├── Dockerfile
│   │   └── pom.xml
│   └── tictactoe/
│       ├── game/                  # Game orchestration service
│       │   ├── src/
│       │   ├── Dockerfile
│       │   └── pom.xml
│       ├── board/                 # Board management service
│       │   ├── src/
│       │   ├── Dockerfile
│       │   └── pom.xml
│       ├── player/                # Player management service
│       │   ├── src/
│       │   ├── Dockerfile
│       │   └── pom.xml
│       └── turn/                  # Turn management service
│           ├── src/
│           ├── Dockerfile
│           └── pom.xml
├── frontend/                      # React frontend
│   ├── src/
│   ├── Dockerfile
│   ├── package.json
│   └── README.md
├── jaeger/                        # Jaeger configuration
│   ├── Dockerfile
│   └── config.yml
└── start-all-services.sh          # Local development script
```

## 🔧 Configuration

### Environment Variables

The services use the following key environment variables:

```yaml
# Eureka Configuration
EUREKA_CLIENT_SERVICEURL_DEFAULTZONE: http://eureka-server:8761/eureka/

# Tracing Configuration
OTEL_EXPORTER_OTLP_ENDPOINT: http://jaeger:4318/v1/traces
OTEL_EXPORTER_OTLP_PROTOCOL: http/protobuf

# Frontend Configuration
VITE_API_BASE_URL: http://localhost:8081/game
```

### Service Ports

| Service | Port | Description |
|---------|------|-------------|
| Frontend | 80 | React web interface |
| Game Service | 8081 | Main game API |
| Board Service | 8082 | Board management |
| Turn Service | 8083 | Turn validation |
| Player Service | 8084 | Player management |
| Eureka Server | 8761 | Service registry |
| Jaeger UI | 16686 | Tracing dashboard |
| Jaeger OTLP | 4318 | Trace collection |

## 🔍 Monitoring and Debugging

### Eureka Dashboard

- URL: <http://localhost:8761>
- Shows all registered services
- Health status and instance information

### Jaeger Tracing

- URL: <http://localhost:16686>
- Distributed request tracing
- Performance monitoring
- Service dependency mapping

### Application Logs

```bash
# View all logs
docker-compose logs

# Follow specific service logs
docker-compose logs -f game-service

# View last 100 lines
docker-compose logs --tail=100 game-service
```

## 🚨 Troubleshooting

### Services Not Starting

1. **Check Docker resources**: Ensure Docker has enough memory (4GB+ recommended)
2. **Port conflicts**: Make sure ports 80, 8081-8084, 8761, 16686 are available
3. **Build issues**: Try `docker-compose down && docker-compose up --build`

### Service Registration Issues

1. **Check Eureka**: Visit <http://localhost:8761> to see registered services
2. **Wait for startup**: Services may take 30-60 seconds to fully register
3. **Check logs**: `docker-compose logs eureka-server`

### Frontend Connection Issues

1. **Verify backend**: Ensure game-service is running on port 8081
2. **Check API endpoint**: Verify `VITE_API_BASE_URL` in frontend configuration
3. **CORS issues**: Check browser console for CORS errors

### Common Commands for Debugging

```bash
# Check running containers
docker ps

# Check container health
docker-compose ps

# Restart problematic service
docker-compose restart game-service

# Rebuild specific service
docker-compose up --build game-service

# Check service logs
docker-compose logs game-service
```

## 🧪 Development

### Local Development (without Docker)

1. **Start Eureka Server**:

   ```bash
   cd services/eureka-server
   mvn spring-boot:run
   ```

2. **Start Services** (in separate terminals):

   ```bash
   cd services/tictactoe/game && mvn spring-boot:run
   cd services/tictactoe/board && mvn spring-boot:run
   cd services/tictactoe/player && mvn spring-boot:run
   cd services/tictactoe/turn && mvn spring-boot:run
   ```

3. **Start Frontend**:

   ```bash
   cd frontend
   npm install
   npm run dev
   ```

### Building Individual Services

```bash
# Build all services
mvn clean package

# Build specific service
cd services/tictactoe/game
mvn clean package
```

## 🔮 Future Enhancements

- **Config Server**: Centralized configuration management
- **API Gateway**: Single entry point with routing and load balancing
- **Database Integration**: Persistent game storage
- **Authentication**: User management and security
- **WebSocket Support**: Real-time game updates
- **Kubernetes Deployment**: Production-ready orchestration

## 📄 License

This project is licensed under the MIT License.

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch
3. Make your changes
4. Test with Docker Compose
5. Submit a pull request

## 📞 Support

For issues and questions:

1. Check the troubleshooting section
2. Review Docker Compose logs
3. Open an issue in the repository
