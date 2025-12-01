import { useState, useEffect } from 'react';
import { getGameStatus, makeMove, setNextMove, getBoardState } from '../services/gameApi';
import './GameBoard.css';

const GameBoard = ({ game, onNewGame }) => {
  const [board, setBoard] = useState(Array(9).fill(null));
  const [currentPlayer, setCurrentPlayer] = useState('X');
  const [gameStatus, setGameStatus] = useState('IN_PROGRESS');
  const [message, setMessage] = useState('');
  const [isProcessing, setIsProcessing] = useState(false);
  const [lastRequest, setLastRequest] = useState(null);
  const [lastResponse, setLastResponse] = useState(null);

  useEffect(() => {
    // Fetch initial board state and game status
    const initializeGame = async () => {
      await fetchBoardState();
      await checkGameStatus();
    };
    initializeGame();
  }, []);

  const fetchBoardState = async () => {
    try {
      const request = { endpoint: `GET /game/board/${game.id}`, gameId: game.id };
      setLastRequest(request);

      const boardData = await getBoardState(game.id);
      setLastResponse(boardData);

      console.log('Board data received:', boardData);
      console.log('Board array:', boardData.board);

      // Convert Mark[][] to our board format
      // Mark can be X, O, EMPTY, null, or other values
      if (boardData.board) {
        const newBoard = [];
        for (let row = 0; row < 3; row++) {
          for (let col = 0; col < 3; col++) {
            const mark = boardData.board[row][col];
            console.log(`Position [${row}][${col}] = "${mark}" (type: ${typeof mark})`);

            // Handle different possible values
            if (mark === 'X' || mark === 'x') {
              newBoard.push('X');
            } else if (mark === 'O' || mark === 'o') {
              newBoard.push('O');
            } else if (mark === 'EMPTY' || mark === null || mark === '' || mark === undefined) {
              newBoard.push(null);
            } else {
              // Unknown value - log it and treat as empty
              console.warn(`Unknown mark value: "${mark}"`);
              newBoard.push(null);
            }
          }
        }
        console.log('Board updated from backend:', newBoard);
        setBoard(newBoard);
      } else {
        console.error('No board data in response!');
      }
    } catch (error) {
      console.error('Error fetching board state:', error);
      setLastResponse({ error: error.message });
    }
  };

  const checkGameStatus = async () => {
    try {
      const request = { endpoint: `GET /game/status/${game.id}`, gameId: game.id };
      setLastRequest(request);

      const status = await getGameStatus(game.id);

      setLastResponse(status);
      setGameStatus(status.gameStatus);
      updateMessage(status.gameStatus);
    } catch (error) {
      console.error('Error checking game status:', error);
      setLastResponse({ error: error.message });
    }
  };

  const updateMessage = (status) => {
    const playerXName = game.playerX.name;
    const playerOName = game.playerO.name;
    const currentPlayerName = currentPlayer === 'X' ? playerXName : playerOName;

    switch (status) {
      case 'X_WON':
        setMessage(`${playerXName} (X) wins!`);
        break;
      case 'O_WON':
        setMessage(`${playerOName} (O) wins!`);
        break;
      case 'DRAW':
        setMessage("It's a draw!");
        break;
      case 'IN_PROGRESS':
        setMessage(`${currentPlayerName}'s turn (${currentPlayer})`);
        break;
      default:
        setMessage(`${currentPlayerName}'s turn (${currentPlayer})`);
    }
  };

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

  const handleCellClick = async (index) => {
    // Allow clicking even on marked spots - let backend validate
    if (gameStatus !== 'IN_PROGRESS' || isProcessing) {
      return;
    }

    const currentPlayerData = currentPlayer === 'X' ? game.playerX : game.playerO;

    // Only allow human players to click
    if (currentPlayerData.type !== 'HUMAN') {
      return;
    }

    const row = Math.floor(index / 3);
    const column = index % 3;

    setIsProcessing(true);
    await handleMove(row, column);
    setIsProcessing(false);
  };

  const handleMove = async (row, column) => {
    try {
      const currentPlayerData = currentPlayer === 'X' ? game.playerX : game.playerO;
      console.log(`Handling move for ${currentPlayerData.name} (${currentPlayer}) at row ${row}, col ${column}`);

      // For human players, set next move first
      if (currentPlayerData.type === 'HUMAN') {
        console.log('Setting next move for human player');

        const setMoveRequest = {
          endpoint: `POST /game/set/next/move/${currentPlayerData.id}`,
          playerId: currentPlayerData.id,
          body: { row, column }
        };
        setLastRequest(setMoveRequest);

        const setMoveResponse = await setNextMove(currentPlayerData.id, { row, column });
        setLastResponse(setMoveResponse);

        if (setMoveResponse.responseCode !== 'OK') {
          const errorMsg = `Set Next Move Failed: ${setMoveResponse.message || 'Failed to set move'}`;
          console.error(errorMsg);
          setMessage(errorMsg);
          return;
        }
      }

      // Make the move
      const moveRequest = {
        endpoint: `POST /game/move/${game.id}`,
        gameId: game.id,
        body: {
          playerId: currentPlayerData.id,
          row,
          column,
        }
      };
      setLastRequest(moveRequest);

      const moveResponse = await makeMove(game.id, {
        playerId: currentPlayerData.id,
        row,
        column,
      });

      setLastResponse(moveResponse);
      console.log('Move response:', moveResponse);

      if (moveResponse.responseCode === 'OK') {
        // Fetch the actual board state from backend
        await fetchBoardState();

        // Switch player
        const nextPlayer = currentPlayer === 'X' ? 'O' : 'X';
        setCurrentPlayer(nextPlayer);
        console.log('Switched to player:', nextPlayer);

        // Check game status
        await checkGameStatus();
      } else {
        // Show backend validation error
        const errorMsg = `Backend Validation: ${moveResponse.message || 'Invalid move'}`;
        console.error(errorMsg);
        setMessage(errorMsg);
      }
    } catch (error) {
      console.error('Error making move:', error);
      setMessage('Error making move. Please try again.');
      setLastResponse({ error: error.message });
    }
  };

  const renderCell = (index) => {
    return (
      <button
        key={index}
        className={`cell ${board[index] ? 'filled' : ''}`}
        onClick={() => handleCellClick(index)}
        disabled={isProcessing || gameStatus !== 'IN_PROGRESS'}
      >
        {board[index]}
      </button>
    );
  };

  // Debug: Check if button should show
  const currentPlayerData = currentPlayer === 'X' ? game.playerX : game.playerO;
  const isComputerTurn = currentPlayerData.type === 'COMPUTER';
  const shouldShowButton = gameStatus === 'IN_PROGRESS' && isComputerTurn;

  console.log('Button visibility check:', {
    gameStatus,
    currentPlayer,
    currentPlayerType: currentPlayerData.type,
    isComputerTurn,
    shouldShowButton,
    isProcessing
  });

  return (
    <div className="game-board">
      <h1>Tic-Tac-Toe</h1>
      <div className="game-info">
        <div className="players">
          <div className={`player ${currentPlayer === 'X' ? 'active' : ''}`}>
            <strong>{game.playerX.name}</strong> (X) - {game.playerX.type}
          </div>
          <div className={`player ${currentPlayer === 'O' ? 'active' : ''}`}>
            <strong>{game.playerO.name}</strong> (O) - {game.playerO.type}
          </div>
        </div>
        <div className="message">{message}</div>
      </div>

      <div className="board">
        {[0, 1, 2, 3, 4, 5, 6, 7, 8].map(renderCell)}
      </div>

      {/* Debug: Show current board state */}
      <div style={{ marginTop: '10px', padding: '10px', background: '#f0f0f0', fontSize: '12px' }}>
        <strong>Board State:</strong> [{board.map((cell, i) => `${i}:${cell || 'null'}`).join(', ')}]
      </div>

      {/* Show Computer Turn button when it's computer's turn */}
      {shouldShowButton && (
        <button
          className="computer-turn-button"
          onClick={makeComputerMove}
          disabled={isProcessing}
        >
          {isProcessing ? 'Processing...' : 'Computer Turn'}
        </button>
      )}

      {(gameStatus === 'X_WON' || gameStatus === 'O_WON' || gameStatus === 'DRAW') && (
        <button className="new-game-button" onClick={onNewGame}>
          New Game
        </button>
      )}

      <div className="debug-section">
        <div className="debug-box">
          <h3>Last Request</h3>
          <pre>{lastRequest ? JSON.stringify(lastRequest, null, 2) : 'No request yet'}</pre>
        </div>
        <div className="debug-box">
          <h3>Last Response</h3>
          <pre>{lastResponse ? JSON.stringify(lastResponse, null, 2) : 'No response yet'}</pre>
        </div>
      </div>
    </div>
  );
};

export default GameBoard;

