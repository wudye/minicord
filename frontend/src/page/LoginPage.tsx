import React, { use, useEffect } from 'react'
import { sentLoginRequest } from '../api/userApi'
import type { LoginResponse } from './types';
import { Avatar, Box, Container, Heading, Stack, Text
    , FormControl, FormLabel, Input

 } from '@chakra-ui/react';
import defaultAvatar from '../assets/avatar.png';
const LoginPage:React.FC = () => {

    const [userName, setUserName] = React.useState<string>('');
    const [password, setPassword] = React.useState<string>('');
    const [loginResponseData, setLoginResponseData] = React.useState<LoginResponse | null>(null);


    useEffect(() => {
        loginRequest();
    }, [userName])
    const loginRequest = async() => {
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

            <form>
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
                </Stack>
            </form>
        </Box>

    </Container>
  )
}

export default LoginPage
