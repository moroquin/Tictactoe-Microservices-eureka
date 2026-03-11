# Board State Update Implementation

## Overview

The frontend now fetches the actual board state from the backend after each move, ensuring the UI always reflects the true game state.

## Changes Made

### 1. New API Function: `getBoardState`

**File:** `frontend/src/services/gameApi.js`

**Endpoint:** `GET /game/board/{idGame}`

**Response Format:**

```json
{
  "id": "string",
  "idGame": "string",
  "idPlayerX": "string",
  "idPlayerO": "string",
  "board": [
    ["X", "O", "EMPTY"],
    ["EMPTY", "X", "EMPTY"],
    ["O", "EMPTY", "EMPTY"]
  ]
}
```

**Function:**

```javascript
export const getBoardState = async (gameId) => {
  const response = await fetch(`${API_BASE_URL}/board/${gameId}`);
  const data = await response.json();
  return data;
};
```

### 2. Board State Fetching Function

**File:** `frontend/src/components/GameBoard.jsx`

**Function:** `fetchBoardState()`

This function:

1. Calls the `/board/{idGame}` endpoint
2. Receives the `Mark[][]` board array
3. Converts it to the frontend format (9-element array)
4. Updates the board state

**Conversion Logic:**

- `"X"` → `'X'`
- `"O"` → `'O'`
- `"EMPTY"` → `null`

**Code:**

```javascript
const fetchBoardState = async () => {
  const boardData = await getBoardState(game.id);
  
  // Convert Mark[][] to our board format
  const newBoard = [];
  for (let row = 0; row < 3; row++) {
    for (let col = 0; col < 3; col++) {
      const mark = boardData.board[row][col];
      if (mark === 'X') {
        newBoard.push('X');
      } else if (mark === 'O') {
        newBoard.push('O');
      } else {
        newBoard.push(null);
      }
    }
  }
  setBoard(newBoard);
};
```

### 3. Updated Move Flow

**Previous Flow:**

1. Make move
2. If successful, update board **locally** (client-side calculation)
3. Switch player
4. Check game status

**New Flow:**

1. Make move
2. If successful, **fetch board state from backend**
3. Update board with backend data
4. Switch player
5. Check game status

**Code Changes:**

```javascript
if (moveResponse.responseCode === 'OK') {
  // OLD: Update board locally
  // const newBoard = [...board];
  // const index = row * 3 + column;
  // newBoard[index] = currentPlayer;
  // setBoard(newBoard);
  
  // NEW: Fetch the actual board state from backend
  await fetchBoardState();
  
  // Switch player
  const nextPlayer = currentPlayer === 'X' ? 'O' : 'X';
  setCurrentPlayer(nextPlayer);
  
  // Check game status
  await checkGameStatus();
}
```

### 4. Initial Board Load

The board state is now fetched when the game first loads:

```javascript
useEffect(() => {
  const initializeGame = async () => {
    await fetchBoardState();  // Fetch initial board
    await checkGameStatus();  // Check initial status
  };
  initializeGame();
}, []);
```

## Benefits

### ✅ Single Source of Truth

- The backend is the authoritative source for board state
- No client-side board calculation
- Eliminates sync issues between frontend and backend

### ✅ Handles Computer Moves Correctly

- Computer moves are calculated by the backend
- Frontend doesn't need to know where the computer placed its mark
- The backend sends `row: 0, column: 0`, backend decides actual position
- Frontend fetches the updated board to see where the move was made

### ✅ Error Recovery

- If a move fails or is invalid, the board state remains accurate
- No need to rollback client-side changes

### ✅ Supports Game Resume

- If a user refreshes the page, the board can be loaded from the backend
- Game state is preserved on the server

## API Calls Sequence

### Human Player Move

```text
1. POST /game/set/next/move/{playerId}
   Body: { row: 1, column: 1 }

2. POST /game/move/{gameId}
   Body: { playerId: "123", row: 1, column: 1 }

3. GET /game/board/{gameId}
   Response: { board: [[...], [...], [...]] }

4. GET /game/status/{gameId}
   Response: { gameStatus: "IN_PROGRESS" }
```

### Computer Player Move

```text
1. POST /game/move/{gameId}
   Body: { playerId: "456", row: 0, column: 0 }

2. GET /game/board/{gameId}
   Response: { board: [[...], [...], [...]] }

3. GET /game/status/{gameId}
   Response: { gameStatus: "IN_PROGRESS" }
```

## Debug Information

The debug boxes now show the board API calls:

**Request:**

```json
{
  "endpoint": "GET /game/board/game-123",
  "gameId": "game-123"
}
```

**Response:**

```json
{
  "id": "board-456",
  "idGame": "game-123",
  "idPlayerX": "player-x-id",
  "idPlayerO": "player-o-id",
  "board": [
    ["X", "EMPTY", "EMPTY"],
    ["EMPTY", "O", "EMPTY"],
    ["EMPTY", "EMPTY", "EMPTY"]
  ]
}
```

## Testing

To verify the implementation:

1. **Create a game** with a computer player
2. **Make a human move** - watch the debug boxes
3. **Click "Computer Turn"** - watch the debug boxes
4. **Verify** the board updates correctly after each move
5. **Check console logs** for board state details

Expected console output:

```text
Getting board state for game: game-123
Board API URL: http://localhost:8081/game/board/game-123
Board state: { id: "...", board: [[...], [...], [...]] }
Board updated from backend: [null, null, 'X', null, 'O', null, null, null, null]
```
