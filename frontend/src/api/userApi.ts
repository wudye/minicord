import axios from "axios";

if (!import.meta.env.VITE_BACK_END_URL) {
    throw new Error("VITE_BACK_END_URL is not defined");
}

axios.defaults.baseURL = import.meta.env.VITE_BACK_END_URL;

   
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