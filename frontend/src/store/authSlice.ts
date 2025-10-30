import { createSlice, type PayloadAction } from "@reduxjs/toolkit";

import type { LoginResponse } from '../page/types';
const initialState = {
    isLoggedIn: false,
    userResponse: {
    accessToken: '',
    refreshToken: '',
        userId: '',
        userName: '',
        userAccount: '',
        avatarUrl: '', 
        email: '',
       
        userRole: '',

    } as LoginResponse
}


const authSlice = createSlice({
    name: "auth",
    initialState,
    reducers: {
        login: (state, action: PayloadAction<LoginResponse>) => {
            state.isLoggedIn = true;
    
            localStorage.setItem('accessToken', action.payload.accessToken);
            localStorage.setItem('refreshToken', action.payload.refreshToken);
            localStorage.setItem('userRole', action.payload.userRole);           
            state.userResponse = action.payload;
        },
        logout: (state) => {
            state.isLoggedIn = false;
            state.userResponse = {
                accessToken: '',
                refreshToken: '',
                userId: '',
                userName: '',
                userAccount: '',
                avatarUrl: '',
                email: '',
                userRole: '',
            } as LoginResponse;
            localStorage.removeItem('accessToken');
            localStorage.removeItem('refreshToken');
            localStorage.removeItem('userRole');
        }
    }
})

export const { login, logout } = authSlice.actions;
export default authSlice.reducer;