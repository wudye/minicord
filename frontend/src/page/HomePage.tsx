import React, { use } from 'react'
import LoginPage from './LoginPage'
import RegisterPage from './RegisterPage'
import { useSelector } from 'react-redux'


const HomePage = () => {


  /* const accessToken = localStorage.getItem('accessToken');
  const refreshToken = localStorage.getItem('refreshToken');
  const userRole = localStorage.getItem('userRole'); */
  const isLoggedIn = useSelector((state:any) => state.auth.isLoggedIn);
  const userRole = useSelector((state:any) => state.auth.userResponse.userRole);  

  return (

    <div>
      this is home page
      {isLoggedIn == false ? (
        <>
        
            <div className="w-[200px] mt-4 p-4 bg-blue-500 text-white rounded">
        <a href="/login">login please</a>
        </div>
        <div className="w-[200px] mt-4 p-4 bg-blue-500 text-white rounded">
        <a href="/register">register please</a>
        </div>
        </> 
      ):
      (
        <div>
          
          welcome back!
        </div>
      )
      }
  
       {isLoggedIn && userRole && (
          <div className="mt-4 p-4 bg-green-500 text-white rounded">
            <button>go managment page </button>
            </div>
        )
          } 
    </div>
  )
}

export default HomePage
