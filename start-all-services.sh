#!/bin/bash

# Función para ejecutar un servicio
run_service() {
    local service_path=$1
    local service_name=$2
    echo "Starting $service_name..."
    cd "$service_path" && ./mvnw spring-boot:run &
    cd - > /dev/null
}

# Ejecutar todos los servicios
#run_service "services/eureka-server" "Eureka Server"
#sleep 10  # Esperar a que Eureka inicie

#run_service "services/config-server" "Config Server"
#sleep 5   # Esperar a que Config Server inicie

run_service "services/api-gateway" "API Gateway"
run_service "services/tictactoe/game" "Game Service"
run_service "services/tictactoe/turn" "Turn Service"
run_service "services/tictactoe/board" "Board Service"
run_service "services/tictactoe/player" "Player Service"

echo "All services started. Press Ctrl+C to stop all services."
wait