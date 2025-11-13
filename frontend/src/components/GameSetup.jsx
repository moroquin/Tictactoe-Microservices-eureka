import { useState } from 'react';
import { createGame } from '../services/gameApi';
import './GameSetup.css';

const GameSetup = ({ onGameCreated }) => {
  const [playerXName, setPlayerXName] = useState('');
  const [playerOName, setPlayerOName] = useState('');
  const [playerXType, setPlayerXType] = useState('HUMAN');
  const [playerOType, setPlayerOType] = useState('HUMAN');
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState('');
  const [lastRequest, setLastRequest] = useState(null);
  const [lastResponse, setLastResponse] = useState(null);

  const handleSubmit = async (e) => {
    e.preventDefault();
    setError('');

    if (!playerXName.trim() || !playerOName.trim()) {
      setError('Please enter names for both players');
      return;
    }

    setLoading(true);

    try {
      const gameData = {
        playerX: playerXName.trim(),
        playerO: playerOName.trim(),
        playerXType,
        playerOType,
      };

      const request = {
        endpoint: 'POST /game/new',
        body: gameData
      };
      setLastRequest(request);

      console.log('Submitting game creation with data:', gameData);
      const game = await createGame(gameData);

      setLastResponse(game);
      console.log('Game created successfully, response:', game);

      // Validate the response has the expected structure
      if (!game || !game.id) {
        console.error('Invalid game response:', game);
        setError('Invalid response from server. Please check the API.');
        return;
      }

      onGameCreated(game);
    } catch (err) {
      const errorMessage = err.message || 'Failed to create game. Please try again.';
      setError(errorMessage);
      setLastResponse({ error: errorMessage });
      console.error('Error creating game:', err);
    } finally {
      setLoading(false);
    }
  };

  return (
    <div className="game-setup">
      <h1>Tic-Tac-Toe</h1>
      <h2>Create New Game</h2>

      <form onSubmit={handleSubmit}>
        <div className="player-section">
          <h3>Player X</h3>
          <div className="form-group">
            <label htmlFor="playerXName">Name:</label>
            <input
              type="text"
              id="playerXName"
              name="playerXName"
              value={playerXName}
              onChange={(e) => setPlayerXName(e.target.value)}
              placeholder="Enter player X name"
              disabled={loading}
              autoComplete="off"
            />
          </div>
          <div className="form-group">
            <label>Type:</label>
            <div className="radio-group">
              <label>
                <input
                  type="radio"
                  name="playerXType"
                  value="HUMAN"
                  checked={playerXType === 'HUMAN'}
                  onChange={(e) => setPlayerXType(e.target.value)}
                  disabled={loading}
                />
                Human
              </label>
              <label>
                <input
                  type="radio"
                  name="playerXType"
                  value="COMPUTER"
                  checked={playerXType === 'COMPUTER'}
                  onChange={(e) => setPlayerXType(e.target.value)}
                  disabled={loading}
                />
                Computer
              </label>
            </div>
          </div>
        </div>

        <div className="player-section">
          <h3>Player O</h3>
          <div className="form-group">
            <label htmlFor="playerOName">Name:</label>
            <input
              type="text"
              id="playerOName"
              name="playerOName"
              value={playerOName}
              onChange={(e) => setPlayerOName(e.target.value)}
              placeholder="Enter player O name"
              disabled={loading}
              autoComplete="off"
            />
          </div>
          <div className="form-group">
            <label>Type:</label>
            <div className="radio-group">
              <label>
                <input
                  type="radio"
                  name="playerOType"
                  value="HUMAN"
                  checked={playerOType === 'HUMAN'}
                  onChange={(e) => setPlayerOType(e.target.value)}
                  disabled={loading}
                />
                Human
              </label>
              <label>
                <input
                  type="radio"
                  name="playerOType"
                  value="COMPUTER"
                  checked={playerOType === 'COMPUTER'}
                  onChange={(e) => setPlayerOType(e.target.value)}
                  disabled={loading}
                />
                Computer
              </label>
            </div>
          </div>
        </div>

        {error && <div className="error-message">{error}</div>}

        <button type="submit" disabled={loading} className="start-button">
          {loading ? 'Creating Game...' : 'Start Game'}
        </button>
      </form>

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

export default GameSetup;

