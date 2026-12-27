import { Link } from 'react-router-dom'

type MenuItemProps = {
  title: string
  description: string
  to: string
}

function MenuItem({ title, description, to }: MenuItemProps) {
  return (
    <Link
      to={to}
      className="block w-full rounded-xl border border-zinc-700 bg-zinc-900 px-5 py-4 text-left transition hover:border-zinc-500 hover:bg-zinc-800"
    >
      <h2 className="text-xl font-semibold text-white">{title}</h2>
      <p className="mt-1 text-sm text-zinc-400">{description}</p>
    </Link>
  )
}

export default MenuItem
