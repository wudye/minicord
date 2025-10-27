import axios from 'axios'
import React, { useEffect } from 'react'
import { useNavigate } from 'react-router-dom'
import { useDispatch } from 'react-redux';
import { login } from '../store/authSlice';
import type { LoginResponse } from '../page/types';



const LoginSuccessHandler = () => {


  const navigate = useNavigate();
  const dispatch = useDispatch();

  const access = localStorage.getItem('accessToken');

  const fetchUserData = async() => {
/* 
    const params = new URLSearchParams(window.location.search);
    const accessToken = params.get('accessToken');
    const refreshToken = params.get('refreshToken');
    localStorage.setItem('accessToken', accessToken || '');
    localStorage.setItem('refreshToken', refreshToken || '');
    const res = await axios.get("http://localhost:8090/api/user/getCurrentUser");
    console.log("User data fetched successfully:", res.data);
    const loginResponseData: LoginResponse = {
      accessToken: accessToken || '',
      refreshToken: refreshToken || '',
      ...res.data
    };

    dispatch(login(loginResponseData));
    navigate('/', { replace: true });
     */

    const res =  await axios.get("http://localhost:8090/api/user/oauthToken",
    {
        headers: {
            'Content-Type': 'application/json'
        },
        withCredentials: true
    })
    console.log("OAuth login successful:", res.data);
    //dispatch(login(res.data));
    navigate('/', { replace: true });


  }
  


  useEffect(() => {
    if (!access || access === '')
    fetchUserData();

  }, [])
  return (
    <div>
      Login successful!
    </div>
  )
}

export default LoginSuccessHandler
