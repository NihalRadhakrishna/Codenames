import Navbar from './components/Navbar'
import MainMenu from './pages/MainMenu'
import PlayerRoom from './pages/PlayerRoom'
import ClassicMode from './pages/ClassicMode'
import { BrowserRouter, Routes, Route } from 'react-router-dom'
import { SessionProvider } from './context/SessionContext'


function App() {
  return (
    <SessionProvider>
      <BrowserRouter>
        <div className="flex min-h-screen flex-col bg-zinc-950">
          <Navbar />
          <Routes>
            <Route path="/" element={<MainMenu />} />
            <Route path="/classic" element={<ClassicMode />} />
            <Route path="/player-room" element={<PlayerRoom />} />
          </Routes>
        </div>
      </BrowserRouter>
    </SessionProvider>
  )
}

export default App
