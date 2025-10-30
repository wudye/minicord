import axios from "axios";
import type {UpdateProfile} from '../page/types';

if (!import.meta.env.VITE_BACK_END_URL) {
    throw new Error("VITE_BACK_END_URL is not defined");
}

axios.defaults.baseURL = import.meta.env.VITE_BACK_END_URL;


const accessToken = localStorage.getItem('accessToken');

console.log("Access Token from localStorage:", accessToken);
export const  sentLoginRequest = async(params: {userName: string, password: string}) => {
    return await axios.post("/api/user/login", params,
    {
        headers: {
            'Content-Type': 'application/json'
        },
        withCredentials: true
    }
    )
}

export const fetchProfileDataRequest = async() => {
    return await axios.get ("/api/user/getCurrentUser2", {
        headers: {
          Authorization: 'Bearer ' + localStorage.getItem('accessToken')
        }
    });
}

export const updateProfileDataRequest = async(profileData: UpdateProfile) => {
    return await axios.post("/api/user/updateUserSave", profileData, {
        headers: {
          Authorization: 'Bearer ' + localStorage.getItem('accessToken'),   
            'Content-Type': 'application/json'
        }
    });
}

