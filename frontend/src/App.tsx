
import { Outlet, createBrowserRouter, RouterProvider } from "react-router-dom"
import HomePage from "./page/HomePage"
import LoginPage from "./page/LoginPage"
import RegisterPage from "./page/RegisterPage"
import LoginSuccessHandler from "./component/LoginSuccessHandler"
import Logout from "./component/Logout"
import ProfilePage from "./page/ProfilePage"
import ManagementPage from "./page/ManagementPage"

const router = createBrowserRouter([
  {
    path: "/",
    element: (
      <>
        <Outlet />
      </>
    ),
    children: [
      {
        path: "/", 
        element: <HomePage />
      },
      {
        path: "/login",
        element: <LoginPage />
      },
      {
        path: "/login/success",
        element: <LoginSuccessHandler />
      },
      {
        path: "/register",
        element: <RegisterPage />
      },
      {
        path: "/logout",
        element: <Logout />
      }
      ,
      {
        path: "/profile",
        element: <ProfilePage />
      },
      {
        path:"/manager",
        element: <ManagementPage />
      }
    ]
  }
])
function App() {

  return (
    <RouterProvider router={router} />
  )
}

export default App
