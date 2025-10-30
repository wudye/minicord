export interface LoginResponse {
    accessToken: string;
    refreshToken: string;

    userId: string;
    userName: string;
    userAccount: string;
    avatarUrl: string;
    email: string;
    userRole: string;

}
 
export interface UpdateProfile {
    userName?: string;
    avatarUrl?: string;
    password?: string;
}