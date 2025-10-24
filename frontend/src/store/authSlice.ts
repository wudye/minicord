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
        }
    }
})

export const { login, logout } = authSlice.actions;
export default authSlice.reducer;