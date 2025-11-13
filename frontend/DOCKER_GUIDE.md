# Docker Quick Start Guide

This guide provides quick commands to get the Tic-Tac-Toe frontend running with Docker.

## Prerequisites

- Docker installed ([Get Docker](https://docs.docker.com/get-docker/))
- Docker Compose installed (usually comes with Docker Desktop)
- Backend API running (or accessible via network)

## Quick Start

### 1. Development Mode (with hot reload)

```bash
# Using Docker Compose (recommended)
docker-compose up frontend-dev

# Or using Docker directly
docker build --target development -t tictactoe-frontend:dev .
docker run -p 5173:5173 -v $(pwd):/app -v /app/node_modules tictactoe-frontend:dev
```

Access at: <http://localhost:5173>

### 2. Production Mode (optimized build with nginx)

```bash
# Using Docker Compose (recommended)
docker-compose up frontend-prod

# Or using Docker directly
docker build --target production -t tictactoe-frontend:prod .
docker run -p 80:80 tictactoe-frontend:prod
```

Access at: <http://localhost>

## Configuration

### Environment Variables

Set the backend API URL:

```bash
# Option 1: Export environment variable
export VITE_API_BASE_URL=http://your-backend:8081/game
docker-compose up frontend-prod

# Option 2: Inline with docker run
docker run -p 80:80 -e VITE_API_BASE_URL=http://your-backend:8081/game tictactoe-frontend:prod

# Option 3: Create .env file
echo "VITE_API_BASE_URL=http://your-backend:8081/game" > .env
docker-compose up frontend-prod
```

## Common Commands

### Build Images

```bash
# Development image
docker build --target development -t tictactoe-frontend:dev .

# Production image
docker build --target production -t tictactoe-frontend:prod .

# Build without cache
docker build --no-cache --target production -t tictactoe-frontend:prod .
```

### Run Containers

```bash
# Development (with volume mounting for hot reload)
docker run -d -p 5173:5173 \
  -v $(pwd):/app \
  -v /app/node_modules \
  --name tictactoe-dev \
  tictactoe-frontend:dev

# Production
docker run -d -p 80:80 \
  --name tictactoe-prod \
  tictactoe-frontend:prod
```

### Manage Containers

```bash
# View running containers
docker ps

# View logs
docker logs tictactoe-prod
docker logs -f tictactoe-dev  # Follow logs

# Stop containers
docker stop tictactoe-prod
docker-compose down

# Remove containers
docker rm tictactoe-prod
docker rm tictactoe-dev

# Remove images
docker rmi tictactoe-frontend:prod
docker rmi tictactoe-frontend:dev
```

### Docker Compose Commands

```bash
# Start services
docker-compose up                    # Foreground
docker-compose up -d                 # Background (detached)
docker-compose up frontend-dev       # Specific service

# Stop services
docker-compose stop                  # Stop without removing
docker-compose down                  # Stop and remove containers

# View logs
docker-compose logs                  # All services
docker-compose logs -f frontend-dev  # Follow specific service

# Rebuild
docker-compose build                 # Rebuild images
docker-compose up --build            # Rebuild and start

# Clean up
docker-compose down -v               # Remove containers and volumes
docker-compose down --rmi all        # Remove containers and images
```

## Troubleshooting

### Port Already in Use

```bash
# Find process using port 5173
lsof -i :5173

# Kill the process
kill -9 <PID>

# Or use a different port
docker run -p 3000:5173 tictactoe-frontend:dev
```

### Container Won't Start

```bash
# Check logs
docker logs <container-name>

# Check if image built successfully
docker images | grep tictactoe

# Rebuild without cache
docker build --no-cache -t tictactoe-frontend:prod .
```

### API Connection Issues

```bash
# Check if backend is accessible from container
docker exec -it <container-name> sh
wget http://your-backend:8081/game/status

# Verify environment variables
docker exec -it <container-name> env | grep VITE
```

### Volume Mounting Issues (Development)

```bash
# On Windows, use absolute path
docker run -v C:/path/to/frontend:/app tictactoe-frontend:dev

# On Mac/Linux
docker run -v $(pwd):/app tictactoe-frontend:dev
```

## Health Check

The production image includes a health check endpoint:

```bash
# Check health
curl http://localhost/health

# Docker health status
docker ps --format "table {{.Names}}\t{{.Status}}"
```

## Multi-Stage Build Explanation

The Dockerfile uses multi-stage builds:

1. **Builder Stage**: Installs dependencies and builds the app
2. **Production Stage**: Serves built files with nginx (lightweight)
3. **Development Stage**: Runs Vite dev server with hot reload

This approach:

- Reduces production image size (~150MB vs ~1GB)
- Separates build and runtime dependencies
- Provides both dev and prod environments from one Dockerfile

## Best Practices

1. **Use Docker Compose** for easier management
2. **Set environment variables** via `.env` file
3. **Use volumes** in development for hot reload
4. **Don't use volumes** in production (baked into image)
5. **Check logs** when troubleshooting
6. **Use health checks** in production
7. **Clean up** unused images and containers regularly

## Production Deployment

For production deployment:

```bash
# Build production image
docker build --target production -t tictactoe-frontend:1.0.0 .

# Tag for registry
docker tag tictactoe-frontend:1.0.0 your-registry/tictactoe-frontend:1.0.0

# Push to registry
docker push your-registry/tictactoe-frontend:1.0.0

# Deploy on server
docker pull your-registry/tictactoe-frontend:1.0.0
docker run -d -p 80:80 \
  -e VITE_API_BASE_URL=http://api.production.com/game \
  --restart unless-stopped \
  --name tictactoe-frontend \
  your-registry/tictactoe-frontend:1.0.0
```

