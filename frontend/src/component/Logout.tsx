import React from 'react'
import { useDispatch } from 'react-redux'
import { logout } from '../store/authSlice'
import { useNavigate } from 'react-router-dom';
import { Button } from '@chakra-ui/react';
const Logout = () => {

    const dispatch = useDispatch();
    const navigate = useNavigate();
    const handleLogout =() => {
        dispatch(logout());
        navigate('/',  { replace: true });
    }
  return (
    <div>
      <h1>Logout Page</h1>
      <Button onClick={handleLogout}>Logout</Button>
    </div>
  )
}

export default Logout
