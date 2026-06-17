package learning;

interface UserManagementService {
    String registerUser(User user);
    User[] getUsers();
    User getUserByEmail(String email);
}
