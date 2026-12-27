import { Link } from 'react-router-dom'

function Navbar() {
  return (
    <nav className="border-b border-zinc-800 bg-zinc-950">
      <div className="mx-auto flex max-w-5xl items-center justify-between px-4 py-3">
        <span className="text-lg font-semibold tracking-wide text-white">Codenames</span>

        <div className="flex items-center gap-1 sm:gap-2">
          <Link
            to="/"
            className="inline-block rounded-lg px-3 py-2 text-sm text-zinc-300 transition hover:bg-zinc-800 hover:text-white"
          >
            Home
          </Link>
          <Link
            to="/how-to-play"
            className="inline-block rounded-lg px-3 py-2 text-sm text-zinc-300 transition hover:bg-zinc-800 hover:text-white"
          >
            How to play
          </Link>
          <button
            type="button"
            className="rounded-lg px-3 py-2 text-sm text-zinc-300 transition hover:bg-zinc-800 hover:text-white"
          >
            Profile
          </button>
        </div>
      </div>
    </nav>
  )
}

export default Navbar
