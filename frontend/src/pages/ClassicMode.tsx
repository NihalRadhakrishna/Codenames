import { useNavigate } from 'react-router-dom'

const options = [
    {
        id: 'create-game',
        title: 'Create game',
        description: 'Start a new room and invite your friends',
        accent: 'hover:border-red-700 focus-visible:border-red-600',
        bar: 'bg-red-500',
    },
    {
        id: 'join-game',
        title: 'Join game',
        description: 'Enter a room code to join an existing game',
        accent: 'hover:border-blue-700 focus-visible:border-blue-600',
        bar: 'bg-blue-500',
    },
]

function ClassicMode() {

    // const navigate = useNavigate()

    // const handleClick = (optionId: string) => {
    //     if (optionId === 'create-game') {
    //         try {

    //         }
    //     }
    // }


    return (
        <main className="flex flex-1 items-center justify-center bg-zinc-950 px-4 py-10">
            <section className="w-full max-w-md">
                <h1 className="text-center text-4xl font-bold tracking-wide text-white">Classic</h1>
                <p className="mt-2 text-center text-zinc-400">Create a game or join one</p>

                <div className="mt-8 flex flex-col gap-3">
                    {options.map((option) => (
                        <button
                            key={option.id}
                            type="button"
                            className={`relative block w-full cursor-pointer overflow-hidden rounded-xl border border-zinc-700 bg-zinc-900 py-5 pr-5 pl-6 text-left transition outline-none hover:bg-zinc-800 ${option.accent}`}
                        >
                            <span className={`absolute inset-y-0 left-0 w-1.5 ${option.bar}`} aria-hidden="true" />
                            <span className="block text-xl font-semibold text-white">{option.title}</span>
                            <span className="mt-1 block text-sm text-zinc-400">{option.description}</span>
                        </button>
                    ))}
                </div>
            </section>
        </main>
    )
}

export default ClassicMode
