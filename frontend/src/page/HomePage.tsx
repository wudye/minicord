import React from 'react'
import LoginPage from './LoginPage'
import RegisterPage from './RegisterPage'

const HomePage = () => {
  return (
    <div>
      this is home page
      <div className="w-[200px] mt-4 p-4 bg-blue-500 text-white rounded">
        <a href="/login">login please</a>
        </div>
        <div className="w-[200px] mt-4 p-4 bg-blue-500 text-white rounded">
        <a href="/register">register please</a>
        </div>
    </div>
  )
}

export default HomePage
