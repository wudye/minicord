import React, { use } from 'react'
import LoginPage from './LoginPage'
import RegisterPage from './RegisterPage'
import { useSelector } from 'react-redux'
import { Flex, Box , Container, Heading, Stack, Button, Menu, MenuButton, MenuList, MenuItem
  , Text

} from '@chakra-ui/react'
import { Link } from 'react-router'


const HomePage = () => {


  /* const accessToken = localStorage.getItem('accessToken');
  const refreshToken = localStorage.getItem('refreshToken');
  const userRole = localStorage.getItem('userRole'); */
  const isLoggedIn = useSelector((state:any) => state.auth.isLoggedIn);
  const userRole = useSelector((state:any) => state.auth.userResponse.userRole);  

  return (
    <Flex minH="100vh" direction="column">

    <Box as="nav"  bg="teal.500" px={6} py={4} color="white" boxShadow="md">

      <Container maxW="6xl" display="flex" justifyContent="space-between" alignItems="center">
        <Heading as="h1" size="lg">
          Minicord
        </Heading>
        <Stack direction="row" spacing={16} align="center">
          <Link to="/friend" >
            <Button colorScheme='Blue' variant="solid" size="lg"> FriendChat </Button>
          </Link>
          <Link to="/group" >
            <Button colorScheme='Blue' variant="solid" size="lg"> GroupChat </Button>
          </Link>

        { isLoggedIn && userRole === 'ADMIN' && (
           <Link to="/manager" >
            <Button colorScheme='Blue' variant="solid" size="lg"> Management </Button>
          </Link>
        )}
         {isLoggedIn ? (
          <Menu>
            <MenuButton as={Button} colorScheme="blue" variant="outline">
              Account
            </MenuButton>
            <MenuList color="black">
              <MenuItem as={Link} to="/profile">Profile</MenuItem>
              <MenuItem as={Link} to="/logout">Logout</MenuItem>
            </MenuList>
          </Menu>
         ): (
          <Link to="/login" >
            <Button colorScheme='Blue' variant="solid" size="lg"> Login </Button>
          </Link>
         )
         }
          
        </Stack>
      </Container>
    </Box>

    <div>
     
      <div>
          
        
          <Text fontSize="5xl" py={12} >
            welcome back! Here are some features you can explore:
          </Text>
          <Heading as="h1">Features:</Heading>
          <Heading as="h2">private chat friend to friend</Heading>
          <Text>crud friend in friend page</Text>
          <Heading as="h2">group chat room</Heading>
          <Text>crud group in group page</Text>
          <Heading as="h2">management page</Heading>
          <Text>freeze one account or a group  and check friend and group and message</Text>
          <Heading as="h2">profile page</Heading>
          <Heading as="h2">logout</Heading>
          <Text>check and update your account or you can check your friend group list with crud</Text>
        </div>
    </div>
     </Flex>
  )
}

export default HomePage
