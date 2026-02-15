import { useState } from 'react'
import reactLogo from './assets/react.svg'
import viteLogo from '/vite.svg'
import './App.css'
import Login from './assets/Login'
import { BrowserRouter, Route, Routes } from 'react-router-dom'
import Home from './assets/Home'
import Register from './assets/Register'
import AddEmployee from './assets/AddEmployee'
import EditEmployee from './assets/EditEmployee'

function App() {
  const [count, setCount] = useState(0)

  return (
    <>
    <BrowserRouter>
    <Routes>
      <Route path = "/" element ={<Login/>} />
      <Route path="/register" element={<Register/>}/>
      <Route path="/home" element={<Home/>}/>
      <Route path="/employee/add" element={<AddEmployee/>}/>
      <Route path="/employee/edit/:id" element={<EditEmployee/>}/>
    </Routes>
    
    </BrowserRouter>
     
    </>
  )
}

export default App
