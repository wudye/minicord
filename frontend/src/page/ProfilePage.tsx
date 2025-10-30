import React, { useEffect, useState } from 'react'
import { Avatar, Box, Button, Container, Flex, Heading, Input , Text} from '@chakra-ui/react'
import { useNavigate } from 'react-router-dom';
import type { LoginResponse } from '../page/types';
import { fetchProfileDataRequest } from '../api/userApi';
import { updateProfileDataRequest } from '../api/userApi';
import type {UpdateProfile} from '../page/types';

const ProfilePage = () => {
    const [profileData, setProfileData] = React.useState<LoginResponse | null>(null);
    const navigate = useNavigate();

    const [newUsername, setNewUsername] = useState("");
    const [newAvartarUrl, setNewAvatarUrl] = useState("")
    const [isEditing, setIsEditing] = React.useState(false);
    const [newPassword, setNewPassword] = React.useState('');
    const [confirmPassword, setConfirmPassword] = React.useState('');
    const [passwordError, setPasswordError] = React.useState('');
    const [isSaving, setIsSaving] = React.useState(false);
    const [updatedProfile, setUpdatedProfile] = React.useState<UpdateProfile>({
        userName: '',
        avatarUrl: '',
        password: ''
    });
    const fetchProfileData = async() => {
        try {
            const res = await fetchProfileDataRequest();
            setProfileData(res.data);
            console.log("Profile data fetched successfully:", res.data.avatarUrl);
        } catch (error) {
            console.error("Error fetching profile data:", error);
        }
    }
    useEffect(() => {

    fetchProfileData();

    }, []);


    const handleChange = (e: React.ChangeEvent<HTMLInputElement>) => {
        const {name, value} = e.target;

        if (name === 'password') {
            setNewPassword(value);
        } else if (name === 'confirmPassword') {
            setConfirmPassword(value);
            if (value && newPassword && value !== newPassword) {
                setPasswordError('Passwords do not match');
            } else {
                setPasswordError('');
            }
        }  else if (name === 'userName') {
            setNewUsername(value);
        } else if (name === 'avatarUrl') {
            setNewAvatarUrl(value);
            
        }
        
        setUpdatedProfile({
            ...updatedProfile,
            [name]: value
        });
        setProfileData({
            ...profileData!,
            [name]: value
        });
    }


    const handleSave = async (e?: React.SyntheticEvent) => {
        // If called from a form submit event, prevent default navigation.
        if (e && typeof (e as any).preventDefault === 'function') {
            (e as any).preventDefault();
        }
      
        try {
            await updateProfileDataRequest(updatedProfile);
            console.log("Saved profile data:", profileData);
        } catch (err) {
            console.error('Error saving profile:', err);
        } finally {
            setIsSaving(false);
            setIsEditing(false);
        }
    }

    const handleEditProfile = () => {
        setIsEditing(true);

    }



    return (
    <Flex direction="column" align="center" justify="center" >
        <Flex bg="blue.500" w="100%" p={4} color="white" mb={8} boxShadow="md" justifyContent="space-between"  align="center">
            <Button colorScheme='teal' onClick={() => navigate("/")}>Go Home</Button>
            <Button ml={4} colorScheme='red' onClick={() => navigate("/logout")}>Logout</Button>
        </Flex>
        <Box bg="white" p={8} borderRadius="md" boxShadow="md" w="400px">
            <Heading as="h2" size="lg" mb={6} textAlign="center">
            Profile Page
            </Heading>
            <Container>
            <p>This is the profile page. User details and settings will be displayed here.</p>
            </Container>
        </Box>
        <Flex flex={1} p={4}  mt={8} mb={4}>
            <Box w="100%" borderLeft="1px" borderColor="gray.300" pr={14}>
                <Flex direction="column" align="center">
                    <form onSubmit={handleSave}>
                {
                    isEditing ? (
                        <>
                            <Input 
                            name="avatarUrl"
                            onChange= {handleChange }
                            mb={4}
                            placeholder='input your avatar url'
                            value={profileData?.avatarUrl || ''}
                            autoComplete='avatar'
                            />
                              <Input
                        name="userName"
                        onChange={handleChange}
                        mb={2}
                        autoComplete='username'
                        placeholder='input your username'
                    />
                    password change 
                        <Input 
                        name='newPassword'
                        type='password'
                        onChange={handleChange}
                        mb={2}
                        placeholder='Enter new password'
                        autoComplete='new-password'
                    />
                    new password confirmation
                    <Input
                        name='confirmPassword'
                        type='password'
                        value={confirmPassword}
                        onChange={handleChange}
                        mb={2}
                        autoComplete='new-password'
                        placeholder='Confirm new password'
                    />
                    {
                        passwordError && (
                            <Text color="red.500" mt={2}>{passwordError}</Text>
                        )
                    }
                    <Box mt={4}>
                        <Button colorScheme='green' type='button' onClick={handleSave}  mr={2}>Save Changes</Button>
                        <Button onClick={() => setIsEditing(false)}>Cancel</Button>
                    </Box>
                        </>
                    
                    ) : (
                          <>
                <Avatar size="2xl" src={profileData?.avatarUrl} mb={4} />

                      
                        <Heading as="h3" size="md" mb={2}>Username: {profileData?.userName}</Heading>
                        <Heading as="h3" size="md" mb={2}>Email: {profileData?.email}</Heading>
                         <Heading as="h3" size="md" mb={2}>Role: {profileData?.userRole}</Heading>
                     <Button colorScheme='blue' onClick={handleEditProfile} mt={4} mr={2}>Edit Profile</Button>

                   </>
                    )
                }
                </form>
                </Flex>
            </Box>

        </Flex>

    </Flex>
  )
}

export default ProfilePage

