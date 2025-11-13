import { useState } from 'react'
import GameSetup from './components/GameSetup'
import GameBoard from './components/GameBoard'
import './App.css'

function App() {
  const [currentGame, setCurrentGame] = useState(null)

  const handleGameCreated = (game) => {
    setCurrentGame(game)
  }

  const handleNewGame = () => {
    setCurrentGame(null)
  }

  return (
    <div className="app">
      {!currentGame ? (
        <GameSetup onGameCreated={handleGameCreated} />
      ) : (
        <GameBoard game={currentGame} onNewGame={handleNewGame} />
      )}
    </div>
  )
}

export default App
