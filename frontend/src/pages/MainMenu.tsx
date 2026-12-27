import MenuItem from '../components/MenuItem'

const gameModes = [
    {
        id: 'player-room',
        title: 'Player vs Player',
        description: 'Play against friends 4v4 standard mode',
    },
    {
        id: 'player-ai-room',
        title: 'Player vs AI',
        description: 'Play against AI',
    },
    {
        id: 'ai-room',
        title: 'AI vs AI',
        description: 'Watch AI play against each other',
    },
]

function MainMenu() {
    return (
        <main className="flex flex-1 items-center justify-center bg-zinc-950 px-4 py-10">
            <section className="w-full max-w-md">
                <h1 className="text-center text-4xl font-bold tracking-wide text-white">Codenames</h1>
                <p className="mt-2 text-center text-zinc-400">Choose a game mode</p>

                <div className="mt-8 flex flex-col gap-3">
                    {gameModes.map((mode) => (
                        <MenuItem
                            key={mode.id}
                            title={mode.title}
                            description={mode.description}
                            to={mode.id}
                        />
                    ))}
                </div>
            </section>
        </main>
    )
}

export default MainMenu
