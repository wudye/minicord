
import { Outlet, createBrowserRouter, RouterProvider } from "react-router-dom"
import HomePage from "./page/HomePage"
import LoginPage from "./page/LoginPage"
import RegisterPage from "./page/RegisterPage"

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
        path: "/register",
        element: <RegisterPage />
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
