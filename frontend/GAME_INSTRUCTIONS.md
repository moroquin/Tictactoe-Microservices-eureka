# Tic-Tac-Toe Frontend - Game Instructions

## Overview
This is a React-based frontend for a Tic-Tac-Toe game that connects to a backend API.

## Prerequisites
- Node.js installed
- Backend API running on `http://localhost:8081/game` (configurable in `.env`)

## Installation & Running

1. **Install dependencies** (if not already done):
   ```bash
   npm install
   ```

2. **Start the development server**:
   ```bash
   npm run dev
   ```

3. **Open in browser**:
   Navigate to `http://localhost:5173/`

## How to Play

### Screen 1: Game Setup
1. Enter a name for **Player X**
2. Select player type: **HUMAN** or **COMPUTER**
3. Enter a name for **Player O**
4. Select player type: **HUMAN** or **COMPUTER**
5. Click **Start Game**

### Screen 2: Game Board
- The game board displays a 3x3 grid
- The current player is highlighted in green
- Player information shows at the top

#### For Human Players:
- Click on any empty cell to make your move
- The system will:
  1. Call `setNextMove` API to register your move
  2. Call `makeMove` API to execute the move
  3. Update the board
  4. Check game status
  5. Switch to the next player

#### For Computer Players:
- Moves are made automatically after a 1-second delay
- The computer randomly selects an empty cell
- The system will:
  1. Call `makeMove` API directly (no setNextMove needed)
  2. Update the board
  3. Check game status
  4. Switch to the next player

### Game End
When the game ends (win or draw):
- A message displays the result
- Click **New Game** to return to the setup screen

## API Configuration

The API base URL is configured in `.env`:
```
VITE_API_BASE_URL=http://localhost:8081/game
```

To change the API endpoint, edit this file and restart the dev server.

## Debugging

The application includes extensive console logging:
- Open browser DevTools (F12)
- Check the Console tab for detailed logs of:
  - Game creation
  - Move attempts
  - API responses
  - Error messages

## Game Modes

You can play in different modes:
- **Human vs Human**: Both players click to make moves
- **Human vs Computer**: You play against the computer
- **Computer vs Computer**: Watch two computers play (fully automated)

## Troubleshooting

### "Failed to create game" error
- Ensure the backend API is running on port 8081
- Check the browser console for detailed error messages
- Verify the API endpoint in `.env` is correct

### Moves not registering
- Check browser console for API errors
- Ensure you're clicking on empty cells only
- Wait for the current move to complete before making another

### Computer not moving
- Check browser console for errors
- Ensure the game status is "IN_PROGRESS"
- The computer has a 1-second delay before moving

## Technical Details

### API Endpoints Used
1. `POST /game/new` - Create new game
2. `GET /game/status/{gameId}` - Get game status
3. `POST /game/set/next/move/{playerId}` - Set next move (humans only)
4. `POST /game/move/{gameId}` - Execute move

### Move Flow
**Human Player:**
```
User clicks cell → setNextMove(playerId, {row, col}) → makeMove(gameId, {playerId, row, col}) → getGameStatus(gameId) → Update UI
```

**Computer Player:**
```
Auto-select cell → makeMove(gameId, {playerId, row, col}) → getGameStatus(gameId) → Update UI
```

## File Structure
```
src/
├── components/
│   ├── GameSetup.jsx       # Game creation screen
│   ├── GameSetup.css
│   ├── GameBoard.jsx       # Game play screen
│   └── GameBoard.css
├── services/
│   └── gameApi.js          # API integration
├── App.jsx                 # Main app component
└── main.jsx                # Entry point
```

