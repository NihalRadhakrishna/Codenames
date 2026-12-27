function PlayerRoom() {
  return (
    <main className="flex flex-1 flex-col gap-6 px-4 py-6">
      <section className="flex flex-1 flex-col rounded-xl border border-red-800 bg-red-950/40 p-4">
        <h2 className="mb-4 text-center text-2xl font-semibold text-red-400">Red Team</h2>
        <div className="grid flex-1 grid-cols-2 gap-4">
          <div className="rounded-lg border border-red-800 bg-zinc-950/60 p-4">
            <h3 className="text-lg font-medium text-red-300">Spymaster</h3>
          </div>
          <div className="rounded-lg border border-red-800 bg-zinc-950/60 p-4">
            <h3 className="text-lg font-medium text-red-300">Operative</h3>
          </div>
        </div>
      </section>

      <section className="flex flex-1 flex-col rounded-xl border border-blue-800 bg-blue-950/40 p-4">
        <h2 className="mb-4 text-center text-2xl font-semibold text-blue-400">Blue Team</h2>
        <div className="grid flex-1 grid-cols-2 gap-4">
          <div className="rounded-lg border border-blue-800 bg-zinc-950/60 p-4">
            <h3 className="text-lg font-medium text-blue-300">Spymaster</h3>
          </div>
          <div className="rounded-lg border border-blue-800 bg-zinc-950/60 p-4">
            <h3 className="text-lg font-medium text-blue-300">Operative</h3>
          </div>
        </div>
      </section>
    </main>
  )
}

export default PlayerRoom
