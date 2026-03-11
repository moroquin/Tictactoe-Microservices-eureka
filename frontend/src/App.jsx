import { useState } from 'react'
import GameSetup from './components/GameSetup'
import GameBoard from './components/GameBoard'
import SwaggerPage from './components/SwaggerPage'
import './App.css'

function App() {
  const [currentGame, setCurrentGame] = useState(null)
  const [showSwagger, setShowSwagger] = useState(false)

  const handleGameCreated = (game) => {
    setCurrentGame(game)
  }

  const handleNewGame = () => {
    setCurrentGame(null)
  }

  return (
    <div className="app">
      <div style={{ display: 'flex', justifyContent: 'flex-end', padding: '8px 16px' }}>
        <button
          onClick={() => setShowSwagger((v) => !v)}
          style={{
            padding: '6px 14px',
            fontSize: '13px',
            cursor: 'pointer',
            borderRadius: '4px',
            border: '1px solid #89bf04',
            background: showSwagger ? '#89bf04' : 'transparent',
            color: showSwagger ? '#fff' : '#89bf04',
            fontWeight: 600,
          }}
        >
          {showSwagger ? 'Back to Game' : 'API Docs'}
        </button>
      </div>

      {showSwagger ? (
        <SwaggerPage />
      ) : !currentGame ? (
        <GameSetup onGameCreated={handleGameCreated} />
      ) : (
        <GameBoard game={currentGame} onNewGame={handleNewGame} />
      )}
    </div>
  )
}

export default App
