import Navbar from './components/Navbar'
import MainMenu from './pages/MainMenu'
import PlayerRoom from './pages/PlayerRoom'
import { BrowserRouter, Routes, Route } from 'react-router-dom'

function App() {
  return (
    <BrowserRouter>
      <div className="flex min-h-screen flex-col bg-zinc-950">
        <Navbar />
        <Routes>
          <Route path="/" element={<MainMenu />} />
          <Route path="/player-room" element={<PlayerRoom />} />
        </Routes>
      </div>
    </BrowserRouter>
  )
}

export default App
