const API_BASE_URL = import.meta.env.VITE_API_BASE_URL;

/**
 * Create a new game
 * @param {Object} gameData - Game creation data
 * @param {string} gameData.playerX - Name of player X
 * @param {string} gameData.playerO - Name of player O
 * @param {string} gameData.playerXType - Type of player X (HUMAN or COMPUTER)
 * @param {string} gameData.playerOType - Type of player O (HUMAN or COMPUTER)
 * @returns {Promise<Object>} Game object with id and player details
 */
export const createGame = async (gameData) => {
  console.log("Creating game with data:", gameData);
  try {
    const response = await fetch(`${API_BASE_URL}/new`, {
      method: "POST",
      headers: {
        "Content-Type": "application/json",
      },
      body: JSON.stringify(gameData),
    });

    console.log("Response status:", response.status);

    if (!response.ok) {
      const errorText = await response.text();
      console.error("Failed to create game:", errorText);
      throw new Error(`Failed to create game: ${response.status}`);
    }

    const data = await response.json();
    console.log("Game created successfully:", data);
    return data;
  } catch (error) {
    console.error("Error in createGame:", error);
    throw error;
  }
};

/**
 * Get game status
 * @param {string} gameId - The game ID
 * @returns {Promise<Object>} Game status object
 */
export const getGameStatus = async (gameId) => {
  try {
    console.log("Getting game status for:", gameId);
    const response = await fetch(`${API_BASE_URL}/status/${gameId}`);

    if (!response.ok) {
      const errorText = await response.text();
      console.error("Failed to get game status:", errorText);
      throw new Error(`Failed to get game status: ${response.status}`);
    }

    const data = await response.json();
    console.log("Game status:", data);
    return data;
  } catch (error) {
    console.error("Error in getGameStatus:", error);
    throw error;
  }
};

/**
 * Get all games
 * @returns {Promise<Array>} Array of all games
 */
export const getAllGames = async () => {
  const response = await fetch(`${API_BASE_URL}/all`);

  if (!response.ok) {
    throw new Error("Failed to get all games");
  }

  return response.json();
};

/**
 * Make a move in the game
 * @param {string} gameId - The game ID
 * @param {Object} moveData - Move data
 * @param {string} moveData.playerId - ID of the player making the move
 * @param {number} moveData.row - Row position (0-2)
 * @param {number} moveData.column - Column position (0-2)
 * @returns {Promise<Object>} Response with responseCode and message
 */
export const makeMove = async (gameId, moveData) => {
  try {
    console.log("Making move:", { gameId, moveData });
    const response = await fetch(`${API_BASE_URL}/move/${gameId}`, {
      method: "POST",
      headers: {
        "Content-Type": "application/json",
      },
      body: JSON.stringify(moveData),
    });

    if (!response.ok) {
      const errorText = await response.text();
      console.error("Failed to make move:", errorText);
      throw new Error(`Failed to make move: ${response.status}`);
    }

    const data = await response.json();
    console.log("Move response:", data);
    return data;
  } catch (error) {
    console.error("Error in makeMove:", error);
    throw error;
  }
};

/**
 * Get board state
 * @param {string} gameId - The game ID
 * @returns {Promise<Object>} Board object with id, idGame, idPlayerX, idPlayerO, and board (Mark[][])
 */
export const getBoardState = async (gameId) => {
  try {
    const url = `${API_BASE_URL}/board/${gameId}`;
    console.log("Getting board state for game:", gameId);
    console.log("Board API URL:", url);

    const response = await fetch(url);

    if (!response.ok) {
      const errorText = await response.text();
      console.error("Failed to get board state:", errorText);
      throw new Error(`Failed to get board state: ${response.status}`);
    }

    const data = await response.json();
    console.log("Board state response:", data);
    console.log("Board array from response:", data.board);
    return data;
  } catch (error) {
    console.error("Error in getBoardState:", error);
    throw error;
  }
};

/**
 * Set next move for a player
 * @param {string} playerId - The player ID
 * @param {Object} moveData - Move coordinates
 * @param {number} moveData.row - Row position (0-2)
 * @param {number} moveData.column - Column position (0-2)
 * @returns {Promise<Object>} Response with responseCode
 */
export const setNextMove = async (playerId, moveData) => {
  try {
    console.log("Setting next move:", { playerId, moveData });
    const response = await fetch(`${API_BASE_URL}/set/next/move/${playerId}`, {
      method: "POST",
      headers: {
        "Content-Type": "application/json",
      },
      body: JSON.stringify(moveData),
    });

    if (!response.ok) {
      const errorText = await response.text();
      console.error("Failed to set next move:", errorText);
      throw new Error(`Failed to set next move: ${response.status}`);
    }

    const data = await response.json();
    console.log("Set next move response:", data);
    return data;
  } catch (error) {
    console.error("Error in setNextMove:", error);
    throw error;
  }
};
