import  { useEffect, useState }from 'react'
import { Flex, Heading, Box, Stack, Button, Menu, MenuButton
, MenuList, MenuItem, Text,
Container
} from '@chakra-ui/react'
import { Link } from 'react-router-dom'
import axoios from 'axios';
 
interface GroupResponse {
    id: number;
    groupName: string;
    createAt: string;
    ownerName: string;
}
interface UserResponse {
    id: string
    userName: string;
    userPassword: string;
    userAccount: string;
    createTime: string;
    updateTime: string;
}

interface Pageabel<T> {
    content: T[];
    totalPages: number;
    totalElements: number; 
    size: number; // current page element size (10)
    number: number; // current page number(0 based)
}

const ManagementPage = () => {

    const [groups, setGroups] = useState<Pageabel<GroupResponse>>({
        content: [],
        totalPages: 0,
        totalElements: 0,
        size: 10,
        number: 0
    });
    const [users, setUsers] = useState<Pageabel<UserResponse>>({
        content: [],
        totalPages: 0,
        totalElements: 0,
        size: 10,
        number: 0
    });
        

    type SelectedItem = (GroupResponse | UserResponse) & {type: 'group' | 'user'};
    const [selectedItem, setSelectedItem] = useState<SelectedItem | null>(null);


    const [currentPage, setCurrentPage] = useState(1);

    const getGroups = async(page: number) => {
        try {


            const res = await axoios.get (`http://localhost:8090/api/group/get?pageNum=${page - 1}&pageSize=10`,
            { headers: {
                'Authorization': `Bearer ${localStorage.getItem('accessToken')}`
            }});
            setGroups(res.data);
        } catch (error) {
            console.error("Error fetching groups:", error);
        }
    }


    useEffect(() => {
        getGroups(currentPage);
    }, [currentPage]);


    const handlePreviousPage = () => {
        if (currentPage > 1) {
            const newPage = currentPage - 1;
            setCurrentPage(newPage);
            // fetch data for newPage
        }
    };
    const handleNextPage = () => {
        if (currentPage < groups.totalPages) {
            const newPage = currentPage + 1;
            setCurrentPage(newPage);    
            // fetch data for newPage
        }
    };
    
    
  return (
   <Flex justify="center" direction="column"  align="center" display="flex" >
        <Box as="nav" bg="gray.700" px={6} py={4} color="white" boxShadow="md" w="100%">
            <Container maxW="6xl" display="flex" justifyContent="space-between" alignItems="center">
            <Heading as="h1" size="md" alignItems="center" justifyContent="space-between" display="flex">
            Management Page - Admins Only
            <Stack direction="row" spacing={104} align="center" mt={4}>
                <Link to="/" >
                    <Button colorScheme='Blue' variant="solid" size="md"> HomePage </Button>
                </Link>
                <Menu>
                    <MenuButton as={Button} variant="ghost" borderRadius="full" p={2} color="white"  _hover={{ bg: 'blue.600' }}>
                        Account
                    </MenuButton>
                    <MenuList color="black">
                        <MenuItem as={Link} to="/profile">Profile</MenuItem>
                        <MenuItem as={Link} to="/logout">Logout</MenuItem>
                    </MenuList>
                </Menu>
            </Stack>
        </Heading>
        </Container>
    </Box>
    <Flex align="center" justify="center" mt={20}>
        <Box className=' p-4 border-r boder-gray-300 text-center mt-4' >
          <Text className='text-2xl font-bold mb-4' py={4}>Welcome to the Management Page</Text>
           <Box as="table" width="100%" border="1px" borderColor="gray.300" borderRadius="md" overflow="hidden">
                <Box as="thead" bg="gray.200">
                    <Box as="tr">
                        <Box as="th" p={2} border="1px" borderColor="gray.300">GroupName</Box>
                        <Box as="th" p={2} border="1px" borderColor="gray.300">GroupId</Box>
                        <Box as="th" p={2} border="1px" borderColor="gray.300">CreateTime</Box>
                        <Box as="th" p={2} border="1px" borderColor="gray.300">OwnerName</Box>
                    </Box>
                </Box>
                <Box as="tbody">
                    {
                        groups.content.map((group, idx) => (
                            <Box as="tr"
                            key={idx}
                            className='hover:bg-gray-100 cursor-pointer'
                            onClick ={() => setSelectedItem({...group, type: 'group'}) }
                            >
                                <Box as="td" p={2} border="1px" borderColor="gray.300">{group.groupName}</Box>
                                <Box as="td" p={2} border="1px" borderColor="gray.300">{group.id}</Box>
                                <Box as="td" p={2} border="1px" borderColor="gray.300">{group.createAt}</Box>
                                <Box as="td" p={2} border="1px" borderColor="gray.300">{group.ownerName}</Box>
                            </Box>
                        ))
                    }  
                </Box>
       
            </Box>
                     <Flex  justifyContent="space-between"  mt={14} mb={4} align="center" >
                    <Button onClick= {handlePreviousPage} 
                        isDisabled={currentPage === 1}
                        colorScheme='teal'
                        >
                            Previous
                        </Button>
                        <Text>
                            Page {currentPage} of {groups.totalPages}
                        </Text>
                    <Button onClick= {handleNextPage} 
                        isDisabled={currentPage === groups.totalPages}
                        colorScheme='teal'
                        >
                            Next
                        </Button>
             </Flex>
        </Box>
    </Flex>
   </Flex>
  )
}

export default ManagementPage
