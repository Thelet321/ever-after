import { useEffect, useState } from 'react'
import './App.css'

function App() {
  const [status, setStatus] = useState('בודק חיבור לשרת...')

  useEffect(() => {
    fetch('/api/health')
      .then((res) => res.json())
      .then((data) => setStatus(`השרת מחובר ועונה: ${data.status} (${data.service})`))
      .catch(() => setStatus('לא הצלחתי להתחבר לשרת - ודאי שה-backend רץ על פורט 8080'))
  }, [])

  return (
    <section style={{ padding: '2rem', fontFamily: 'sans-serif', direction: 'rtl' }}>
      <h1>The Ever After</h1>
      <p>{status}</p>
    </section>
  )
}

export default App
