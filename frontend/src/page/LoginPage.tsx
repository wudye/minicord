import React, { useState, useEffect } from 'react'
import { sentLoginRequest } from '../api/userApi'
import type { LoginResponse } from './types';
import { Avatar, Box, Container, Heading, Stack, Text
    , FormControl, FormLabel, Input, Button, HStack

 } from '@chakra-ui/react';
import defaultAvatar from '../assets/avatar.png';
import {useLocation, useNavigate } from 'react-router';
import { useDispatch } from 'react-redux';
import { login } from '../store/authSlice';

const LoginPage:React.FC = () => {

    const [userName, setUserName] = useState<string>('');
    const [password, setPassword] = useState<string>('');
    const [loginResponseData, setLoginResponseData] = React.useState<LoginResponse | null>(null);
    const [loading, setLoading] = React.useState<boolean>(false);
    const navigate = useNavigate();
    const location = useLocation();
    const dispatch = useDispatch();


    const oauthProviders: {id: string; lable: string} [] = [
        {id: 'github', lable: 'Github'},
        {id: 'google', lable: 'Google'},
        {id: 'x', lable: 'X'},
    ]
    useEffect(() => {
/*         loginRequest();
 */    }, [userName])
/*     const loginRequest = async() => {
        if(userName === ''){
            return;
        }
        try {
            const res = await sentLoginRequest({userName, password});
            console.log("Login successful", res.data);
            if (res.data.avatarUrl === null || res.data.avatarUrl === '') {
                res.data.avatarUrl = defaultAvatar;
            }
            console.log("Avatar URL:", res.data.avatarUrl);
            setLoginResponseData(res.data);
        } catch (error) {
            console.error("Login failed", error);
        }
    } */

    const onSubmit = async(e: React.FormEvent) => {
        e.preventDefault();
        if (userName.trim() === '' || password.trim() === '') {
            alert('Please enter both username and password.');
            return;
        }
        setLoading(true);
        try {

            const res = await sentLoginRequest({userName, password});

            console.log("Login successful", res.data);

            dispatch(login(res.data));


            setLoginResponseData(res.data);
            const fromPage = location.state?.from?.pathname || "/";
            navigate(fromPage,  { replace: true });

        }catch (error) {
            console.error("Login failed", error);
        } finally {

            setLoading(false);
        }
    }

    const handleOauthLogin = (providerId: string) => {
        console.log("Initiating OAuth login with provider:", providerId);
        const url = `http://localhost:8090/oauth2/authorization/${providerId}`;

        console.log("Redirecting to OAuth URL:", url);

        window.location.href = url;
    }


  return (
    <Container className="mx-auto max-w-md px-4" py={12}>
        <Box bg="white" p={8} rounded="lg" boxShadow="lg">
            <Stack spacing={6} align= "center" mb={4}>
                <Avatar bg="blue.500" src= {loginResponseData ? loginResponseData?.avatarUrl : defaultAvatar}>
                 
                </Avatar>
                <Heading as="h1" size="lg">
                    Welcome, {loginResponseData ? loginResponseData.userName : 'Guest'}!
                </Heading>
                <Text color="gray.500">your account to do communication</Text>
            </Stack>

            <form onSubmit={onSubmit}>
                <Stack  spacing={4}>
                    <FormControl id="userName" isRequired>
                        <FormLabel>user account</FormLabel>
                        <Input 
                         value= {userName}
                         onChange={(e) => setUserName(e.target.value)}
                         placeholder="Enter your user account"
                         className="border border-gray-500  rounded w-full"
                         autoComplete="username"
                        />
                        <FormControl id="password" isRequired mt={4}>
                            <FormLabel>Password</FormLabel>
                            <Input 
                            type="password"
                            value={password}
                            onChange={(e)=>setPassword(e.target.value)}
                            placeholder='enter your password'
                            autoComplete="current-password"
                            />
                                                    
                        </FormControl>
                    </FormControl>
                    <Button type="button" variant="outline" colorScheme="green" onClick={() => navigate("/register")}>
                        Not a member? Sign up now
                    </Button>
                    <Button type="submit" colorScheme="blue" isLoading={loading} loadingText="Logging in..."> 
                        Login
                    </Button>

                    <Text textAlign="center" color="gray.500">Or login with</Text>
                    <HStack spacing={6} justifyContent="center">
                        {
                            oauthProviders.map((p) => (
                                <Button  key={p.id} variant="outline" 
                                onClick= {() => handleOauthLogin(p.id)}
                                >
                                    {p.lable}
                                </Button>
                        
                            ))
                        }
                    </HStack>
                </Stack>
            </form>
        </Box>

    </Container>
  )
}

export default LoginPage
