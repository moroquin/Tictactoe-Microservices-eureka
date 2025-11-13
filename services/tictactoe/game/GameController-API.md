# Game Controller API Documentation

Base Path: `/game`

## Endpoints

### 1. Create New Game

Creates a new Tic-Tac-Toe game with two players.

**Endpoint:** `POST /game/new`

**Request Body:**
```json
{
  "playerX": "string",
  "playerO": "string",
  "playerXType": "string",
  "playerOType": "string"
}
```

**Request Fields:**
| Field | Type | Description |
|-------|------|-------------|
| playerX | string | Name/ID of player X |
| playerO | string | Name/ID of player O |
| playerXType | string | Type of player X (HUMAN or COMPUTER) |
| playerOType | string | Type of player O (HUMAN or COMPUTER) |

**Response:**
```json
{
  "id": "string",
  "playerX": {
    "id": "string",
    "name": "string",
    "type": "HUMAN|COMPUTER",
    "nextMove": {
      "row": 0,
      "column": 0
    },
    "isNextMoveSet": false
  },
  "playerO": {
    "id": "string",
    "name": "string",
    "type": "HUMAN|COMPUTER",
    "nextMove": {
      "row": 0,
      "column": 0
    },
    "isNextMoveSet": false
  }
}
```

**Response Fields:**
| Field | Type | Description |
|-------|------|-------------|
| id | string | Unique game identifier |
| playerX | Player | Player X details |
| playerO | Player | Player O details |

---

### 2. Get Game Status

Retrieves the current status of a game.

**Endpoint:** `GET /game/status/{idGame}`

**Path Parameters:**
| Parameter | Type | Description |
|-----------|------|-------------|
| idGame | string | The unique game identifier |

**Response:**
```json
{
  "gameStatus": "CREATED|IN_PROGRESS|X_WON|O_WON|DRAW"
}
```

**Response Fields:**
| Field | Type | Description | Possible Values |
|-------|------|-------------|-----------------|
| gameStatus | GameStatus | Current status of the game | CREATED, IN_PROGRESS, X_WON, O_WON, DRAW |

---

### 3. Get All Games

Retrieves a list of all games.

**Endpoint:** `GET /game/all`

**Response:**
```json
[
  {
    "id": "string",
    "playerX": "string",
    "playerO": "string",
    "status": "CREATED|IN_PROGRESS|X_WON|O_WON|DRAW",
    "boardId": "string",
    "turnId": "string"
  }
]
```

**Response Fields:**
| Field | Type | Description |
|-------|------|-------------|
| id | string | Unique game identifier |
| playerX | string | Player X identifier |
| playerO | string | Player O identifier |
| status | GameStatus | Current game status |
| boardId | string | Associated board identifier |
| turnId | string | Current turn identifier |

---

### 4. Make a Move

Makes a move in the game for a specific player.

**Endpoint:** `POST /game/move/{idGame}`

**Path Parameters:**
| Parameter | Type | Description |
|-----------|------|-------------|
| idGame | string | The unique game identifier |

**Request Body:**
```json
{
  "playerId": "string",
  "row": 0,
  "column": 0
}
```

**Request Fields:**
| Field | Type | Description |
|-------|------|-------------|
| playerId | string | ID of the player making the move |
| row | integer | Row position (0-2) |
| column | integer | Column position (0-2) |

**Response:**
```json
{
  "responseCode": "OK|ERROR|INVALID_MOVE|...",
  "message": "string"
}
```

**Response Fields:**
| Field | Type | Description |
|-------|------|-------------|
| responseCode | ResponseCodes | Status code of the move operation |
| message | string | Descriptive message about the result |

**Response Codes:**
| Code | Description |
|------|-------------|
| OK | Move was successful |
| ERROR | General error occurred |
| INVALID_MOVE | The move is not valid |
| SPOT_ALREADY_MARKED | The position is already occupied |
| GAME_OVER | The game has already ended |
| GAME_NOT_FOUND | Game with given ID not found |
| BOARD_NOT_FOUND | Board not found |
| PLAYER_NOT_FOUND | Player not found |
| PLAYER_NOT_TURN | Not the player's turn |
| PLAYER_NOT_IN_GAME | Player is not part of this game |
| NOT_YOUR_TURN | It's not your turn to play |
| NO_MOVE_SET | No move has been set |

---

### 5. Set Next Move

Sets the next move coordinates for a player (typically used for computer/AI players).

**Endpoint:** `POST /game/set/next/move/{playerId}`

**Path Parameters:**
| Parameter | Type | Description |
|-----------|------|-------------|
| playerId | string | The unique player identifier |

**Request Body:**
```json
{
  "row": 0,
  "column": 0
}
```

**Request Fields:**
| Field | Type | Description |
|-------|------|-------------|
| row | integer | Row position (0-2) for the next move |
| column | integer | Column position (0-2) for the next move |

**Response:**
```json
{
  "responseCode": "OK|ERROR|PLAYER_NOT_FOUND|..."
}
```

**Response Fields:**
| Field | Type | Description |
|-------|------|-------------|
| responseCode | ResponseCodes | Status code of the operation |

---

## Data Models

### Player
```json
{
  "id": "string",
  "name": "string",
  "type": "HUMAN|COMPUTER",
  "nextMove": {
    "row": 0,
    "column": 0
  },
  "isNextMoveSet": false
}
```

### GameStatus Enum
- `CREATED` - Game has been created but not started
- `IN_PROGRESS` - Game is currently being played
- `X_WON` - Player X has won
- `O_WON` - Player O has won
- `DRAW` - Game ended in a draw

### PlayerType Enum
- `HUMAN` - Human player
- `COMPUTER` - Computer/AI player

### ResponseCodes Enum
- `OK` - Operation successful
- `ERROR` - General error
- `INVALID_MOVE` - Invalid move
- `SPOT_ALREADY_MARKED` - Position already occupied
- `GAME_OVER` - Game has ended
- `GAME_NOT_FOUND` - Game not found
- `BOARD_NOT_FOUND` - Board not found
- `PLAYER_NOT_FOUND` - Player not found
- `PLAYER_NOT_TURN` - Not player's turn
- `PLAYER_NOT_IN_GAME` - Player not in game
- `PLAYER_ALREADY_IN_GAME` - Player already in game
- `PLAYER_ALREADY_WON` - Player already won
- `PLAYER_ALREADY_LOST` - Player already lost
- `PLAYER_ALREADY_DRAW` - Game already drawn
- `PLAYER_ALREADY_MOVED` - Player already moved
- `NO_MOVE_SET` - No move set
- `NOT_YOUR_TURN` - Not your turn

