# Debug: Board Not Displaying Marks

## Issue

After implementing the board state fetching from `/board/{idGame}`, the marks (X and O) are not showing on the board.

## Debugging Steps Added

### 1. Enhanced Console Logging

**In `gameApi.js`:**

- Log the full URL being called
- Log the complete response
- Log the board array specifically

**In `GameBoard.jsx`:**

- Log each cell value as it's being converted
- Log the type of each mark value
- Log the final board array before setting state

### 2. Visual Debug Display

Added a debug display below the board showing the current board state:

```
Board State: [0:null, 1:null, 2:X, 3:null, 4:O, 5:null, 6:null, 7:null, 8:null]
```

### 3. Enhanced Mark Conversion

Updated the conversion logic to handle multiple possible values:

- `'X'` or `'x'` → `'X'`
- `'O'` or `'o'` → `'O'`
- `'EMPTY'`, `null`, `''`, `undefined` → `null`
- Unknown values → logged as warning and treated as `null`

## What to Check

### 1. Open Browser Console (F12)

Look for these logs after making a move:

```text
Getting board state for game: <gameId>
Board API URL: http://localhost:8081/game/board/<gameId>
Board state response: { id: "...", board: [...] }
Board array from response: [["X", "O", "EMPTY"], ...]
Position [0][0] = "X" (type: string)
Position [0][1] = "O" (type: string)
Position [0][2] = "EMPTY" (type: string)
...
Board updated from backend: ['X', 'O', null, ...]
```

### 2. Check Debug Boxes

**Last Request:**

```json
{
  "endpoint": "GET /board/<gameId>",
  "gameId": "<gameId>"
}
```

**Last Response:**
Should show the complete board response with the `board` array.

### 3. Check Visual Debug Display

Below the board, you should see:

```
Board State: [0:X, 1:O, 2:null, ...]
```

## Possible Issues

### Issue 1: API Endpoint Not Found (404)

**Symptom:** Console shows "Failed to get board state: 404"

**Solution:** Verify the backend has the `/game/board/{idGame}` endpoint

**Check:** Look at the "Board API URL" log - should be `http://localhost:8081/game/board/<gameId>`

### Issue 2: Wrong Mark Values

**Symptom:** Console shows unknown mark values

**Example:**

```
Position [0][0] = "MARK_X" (type: string)
Unknown mark value: "MARK_X"
```

**Solution:** Update the conversion logic to handle the actual enum values

### Issue 3: Board Array Structure Different

**Symptom:** Error accessing `boardData.board[row][col]`

**Possible causes:**

- Board is a flat array instead of 2D array
- Board is nested differently
- Board field has a different name

**Solution:** Check the actual response structure in console

### Issue 4: State Not Updating

**Symptom:** Board state logs show correct values but UI doesn't update

**Check:**

- Is `setBoard(newBoard)` being called?
- Is the board state array actually changing?
- Are there any React rendering errors?

### Issue 5: Timing Issue

**Symptom:** Board updates but then gets overwritten

**Check:**

- Is there another place updating the board state?
- Is the player switching before board updates?

## Expected Console Output

### Successful Flow

```text
1. Getting board state for game: abc123
2. Board API URL: http://localhost:8081/game/board/abc123
3. Board state response: { id: "...", idGame: "abc123", board: [[...], [...], [...]] }
4. Board array from response: [["X", "EMPTY", "EMPTY"], ["EMPTY", "O", "EMPTY"], ["EMPTY", "EMPTY", "EMPTY"]]
5. Board data received: { id: "...", board: [...] }
6. Board array: [["X", "EMPTY", "EMPTY"], ...]
7. Position [0][0] = "X" (type: string)
8. Position [0][1] = "EMPTY" (type: string)
9. Position [0][2] = "EMPTY" (type: string)
10. Position [1][0] = "EMPTY" (type: string)
11. Position [1][1] = "O" (type: string)
12. Position [1][2] = "EMPTY" (type: string)
13. Position [2][0] = "EMPTY" (type: string)
14. Position [2][1] = "EMPTY" (type: string)
15. Position [2][2] = "EMPTY" (type: string)
16. Board updated from backend: ['X', null, null, null, 'O', null, null, null, null]
```

## Next Steps

1. **Make a move** in the game
2. **Open browser console** (F12)
3. **Look for the logs** listed above
4. **Check the debug boxes** for request/response
5. **Check the visual debug display** below the board
6. **Report what you see** - especially:
   - The actual URL being called
   - The actual response structure
   - The actual mark values in the board array
   - Any errors in the console

This will help identify exactly where the issue is!
