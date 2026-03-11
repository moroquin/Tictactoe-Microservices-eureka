# Computer Player Flow Documentation

## Overview

This document explains how the computer player works in the Tic-Tac-Toe frontend application.

## Current Implementation

### Computer Player Behavior

When it's a computer player's turn:

1. **A button appears** with the text "Computer Turn"
2. **User clicks the button** to trigger the computer's move
3. **Request is sent** to the backend with `row: 0, column: 0`
4. **Backend processes** the move and determines the actual position
5. **Response is received** and the board is updated
6. **Game continues** to the next player's turn

### Flow Diagram

```text
Computer's Turn
      ↓
[Computer Turn] Button Appears
      ↓
User Clicks Button
      ↓
Frontend sends: POST /game/move/{gameId}
  Body: { playerId: <computer-id>, row: 0, column: 0 }
      ↓
Backend processes and decides actual position
      ↓
Backend responds with move result
      ↓
Frontend updates board based on response
      ↓
Frontend switches to next player
      ↓
Frontend checks game status
```

## Code Flow

### 1. Button Display Logic

```javascript
// Show button only when:
// - Game is in progress
// - Current player is COMPUTER type
{gameStatus === 'IN_PROGRESS' && 
 (currentPlayer === 'X' ? game.playerX.type : game.playerO.type) === 'COMPUTER' && (
  <button 
    className="computer-turn-button" 
    onClick={makeComputerMove}
    disabled={isProcessing}
  >
    {isProcessing ? 'Processing...' : 'Computer Turn'}
  </button>
)}
```

### 2. Computer Move Function

```javascript
const makeComputerMove = async () => {
  setIsProcessing(true);
  try {
    // Computer always sends row: 0, column: 0
    const row = 0;
    const column = 0;
    
    console.log(`Computer making move with row: ${row}, column: ${column}`);
    await handleMove(row, column);
  } catch (error) {
    console.error('Error making computer move:', error);
  } finally {
    setIsProcessing(false);
  }
};
```

### 3. Move Handling

The `handleMove` function processes both human and computer moves:

**For COMPUTER players:**
- Skips the "Set Next Move" step (lines 100-119)
- Directly calls `POST /game/move/{gameId}` with row: 0, column: 0
- Backend determines the actual position

**For HUMAN players:**
- First calls `POST /game/set/next/move/{playerId}` with actual row/column
- Then calls `POST /game/move/{gameId}` with the same row/column

### 4. API Request for Computer

```javascript
// Request sent to backend
{
  endpoint: "POST /game/move/{gameId}",
  gameId: "123",
  body: {
    playerId: "computer-player-id",
    row: 0,
    column: 0
  }
}
```

### 5. Response Handling

After the backend responds:
- If `responseCode === 'OK'`: Board is updated, player switches, game status checked
- If error: Error message is displayed to user

## Differences: Human vs Computer

| Aspect | Human Player | Computer Player |
|--------|-------------|-----------------|
| **Trigger** | Click on board cell | Click "Computer Turn" button |
| **Position Selection** | User selects (row, col) | Always sends (0, 0) |
| **Set Next Move** | ✅ Called first | ❌ Skipped |
| **Make Move** | ✅ Called with actual position | ✅ Called with (0, 0) |
| **Backend Logic** | Uses provided position | Determines position via AI |

## User Experience

### Human vs Computer Game

1. **Human's Turn:**
   - Board cells are clickable
   - User clicks a cell
   - Move is processed
   - Turn switches to computer

2. **Computer's Turn:**
   - Board cells are disabled
   - Blue "Computer Turn" button appears
   - User clicks the button
   - Backend calculates move
   - Board updates with computer's move
   - Turn switches back to human

### Computer vs Computer Game

1. **First Computer's Turn:**
   - "Computer Turn" button appears
   - User clicks button
   - Move is processed

2. **Second Computer's Turn:**
   - "Computer Turn" button appears again
   - User clicks button
   - Move is processed

3. **Repeat** until game ends

## Debug Information

The debug boxes show:

**Request:**
```json
{
  "endpoint": "POST /game/move/123",
  "gameId": "123",
  "body": {
    "playerId": "456",
    "row": 0,
    "column": 0
  }
}
```

**Response:**
```json
{
  "responseCode": "OK",
  "message": "Move successful",
  "gameStatus": "IN_PROGRESS"
}
```

## Testing the Flow

### Test Case 1: Human vs Computer

1. Create game: Player X = Human, Player O = Computer
2. Make a move as human (click a cell)
3. Observe "Computer Turn" button appears
4. Click "Computer Turn" button
5. Check debug boxes:
   - Request shows row: 0, column: 0
   - Response shows backend's decision
6. Board updates with computer's move

### Test Case 2: Computer vs Computer

1. Create game: Player X = Computer, Player O = Computer
2. Click "Computer Turn" for Player X
3. Click "Computer Turn" for Player O
4. Repeat until game ends
5. Each click sends row: 0, column: 0 to backend

## Backend Expectations

The backend should:

1. **Receive** `POST /game/move/{gameId}` with `{ playerId, row: 0, column: 0 }`
2. **Recognize** this is a computer player (based on playerId)
3. **Calculate** the actual move position using AI/algorithm
4. **Execute** the move at the calculated position
5. **Return** success response with game status
6. **Update** game state accordingly

## Notes

- The frontend does NOT calculate computer moves
- The frontend always sends (0, 0) for computer players
- The backend is responsible for AI logic
- The user must manually trigger each computer move
- This gives users control over game pace
- Debug boxes show the actual API communication

