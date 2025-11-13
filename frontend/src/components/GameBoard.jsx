import { useState, useEffect } from 'react';
import { getGameStatus, makeMove, setNextMove } from '../services/gameApi';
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
    checkGameStatus();
  }, []);

  useEffect(() => {
    // If current player is computer, make automatic move
    if (gameStatus === 'IN_PROGRESS' && !isProcessing) {
      const currentPlayerData = currentPlayer === 'X' ? game.playerX : game.playerO;
      if (currentPlayerData.type === 'COMPUTER') {
        setTimeout(() => makeComputerMove(), 1000);
      }
    }
  }, [currentPlayer, gameStatus, isProcessing]);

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
      // Find all empty spots
      const emptyIndices = board
        .map((cell, index) => (cell === null ? index : null))
        .filter(index => index !== null);

      if (emptyIndices.length === 0) {
        setIsProcessing(false);
        return;
      }

      // Pick a random empty spot
      const randomIndex = emptyIndices[Math.floor(Math.random() * emptyIndices.length)];
      const row = Math.floor(randomIndex / 3);
      const column = randomIndex % 3;

      console.log(`Computer choosing position: row ${row}, column ${column}`);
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
        // Update board locally
        const newBoard = [...board];
        const index = row * 3 + column;
        newBoard[index] = currentPlayer;
        setBoard(newBoard);
        console.log('Board updated:', newBoard);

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

