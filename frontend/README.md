# Tic-Tac-Toe Frontend

A React-based frontend application for playing Tic-Tac-Toe with a backend API. Supports Human vs Human, Human vs Computer, and Computer vs Computer game modes.

## Features

- 🎮 Multiple game modes (Human vs Human, Human vs Computer, Computer vs Computer)
- 🔍 Real-time API request/response debugging
- ✅ Backend validation for all moves
- 📱 Responsive design for mobile and desktop
- 🎨 Clean, modern UI with visual feedback

## Prerequisites

- **Node.js** (v16 or higher)
- **npm** or **yarn**
- **Backend API** running (default: `http://localhost:8081/game`)

## Installation

1. **Clone the repository** (if not already done):

   ```bash
   git clone <repository-url>
   cd frontend
   ```

2. **Install dependencies**:

   ```bash
   npm install
   ```

3. **Configure the API endpoint**:

   Edit the `.env` file to set your backend API URL:

   ```env
   VITE_API_BASE_URL=http://localhost:8081/game
   ```

## Running the Application

### Development Mode

Start the development server with hot reload:

```bash
npm run dev
```

The application will be available at: **<http://localhost:5173/>**

### Production Build

Build the application for production:

```bash
npm run build
```

Preview the production build:

```bash
npm run preview
```

## Docker

### Option 1: Docker Build (Development)

Build and run the development version:

```bash
# Build the development image
docker build --target development -t tictactoe-frontend:dev .

# Run the container
docker run -p 5173:5173 \
  -e VITE_API_BASE_URL=http://localhost:8081/game \
  -v $(pwd):/app \
  -v /app/node_modules \
  tictactoe-frontend:dev
```

Access at: **<http://localhost:5173/>**

### Option 2: Docker Build (Production)

Build and run the production version with nginx:

```bash
# Build the production image
docker build --target production -t tictactoe-frontend:prod .

# Run the container
docker run -p 80:80 \
  -e VITE_API_BASE_URL=http://your-backend-api:8081/game \
  tictactoe-frontend:prod
```

Access at: **<http://localhost/>**

### Option 3: Docker Compose (Recommended)

Using docker-compose for easier management:

**Development:**

```bash
docker-compose up frontend-dev
```

**Production:**

```bash
docker-compose up frontend-prod
```

**With custom environment variables:**

```bash
# Create a .env file or export variables
export VITE_API_BASE_URL=http://your-api:8081/game

# Run
docker-compose up frontend-prod
```

**Stop and remove containers:**

```bash
docker-compose down
```

## How to Play

### 1. Create a Game

- Enter names for Player X and Player O
- Select player types (HUMAN or COMPUTER)
- Click "Start Game"

### 2. Play the Game

- **Human players**: Click on any cell to make a move
- **Computer players**: Moves are made automatically
- Watch the debug boxes to see API requests and responses

### 3. Game End

- The game ends when a player wins or it's a draw
- Click "New Game" to start over

## Project Structure

```text
frontend/
├── src/
│   ├── components/
│   │   ├── GameSetup.jsx       # Game creation screen
│   │   ├── GameSetup.css
│   │   ├── GameBoard.jsx       # Game play screen
│   │   └── GameBoard.css
│   ├── services/
│   │   └── gameApi.js          # API integration layer
│   ├── App.jsx                 # Main app component
│   ├── App.css
│   ├── main.jsx                # Entry point
│   └── index.css
├── public/                     # Static assets
├── .env                        # Environment variables
├── Dockerfile                  # Docker configuration
├── docker-compose.yml          # Docker Compose configuration
├── nginx.conf                  # Nginx configuration for production
├── package.json
└── vite.config.js             # Vite configuration
```

## API Endpoints Used

- `POST /game/new` - Create a new game
- `GET /game/status/{gameId}` - Get game status
- `POST /game/set/next/move/{playerId}` - Set next move (human players)
- `POST /game/move/{gameId}` - Execute a move

## Environment Variables

| Variable | Description | Default |
|----------|-------------|---------|
| `VITE_API_BASE_URL` | Backend API base URL | `http://localhost:8081/game` |

## Debugging

The application includes debug boxes that show:

- API request details (endpoint, parameters, body)
- API response details (status, data, errors)

Open browser DevTools (F12) for additional console logs.

## Troubleshooting

### Backend Connection Issues

**Error**: "Failed to create game"

**Solution**:

- Ensure backend API is running
- Check the API URL in `.env`
- Verify CORS is enabled on the backend

### Port Already in Use

**Error**: "Port 5173 is already in use"

**Solution**:

```bash
# Kill the process using port 5173
lsof -ti:5173 | xargs kill -9

# Or use a different port
npm run dev -- --port 3000
```

## Technologies Used

- **React** 18.x - UI framework
- **Vite** - Build tool and dev server
- **CSS3** - Styling
- **Fetch API** - HTTP requests

## License

MIT
