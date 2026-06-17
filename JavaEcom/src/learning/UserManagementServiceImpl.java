package learning;

class UserManagementServiceImpl implements UserManagementService {

    private static UserManagementServiceImpl instance;

// holds the single instance of this class (used for Singleton pattern)
// ensures only one UserManagementService exists in the whole application

    private java.util.ArrayList<User> users = new java.util.ArrayList<>();

    private UserManagementServiceImpl() {}
// private constructor prevents other classes from creating new instances
// this forces the use of getInstance() method instead


// returns the single instance of this class (Singleton access point)
    public static UserManagementServiceImpl getInstance() {

  // if instance doesn't exist yet, create it
        if (instance == null) instance = new UserManagementServiceImpl();
        return instance;
 // always return the same instance
    }

// takes a User object that was created from user input (sign up form)
    public String registerUser(User user) {
        if (user.getEmail() == null || user.getEmail().isEmpty())
            return "You have to input email to register. Please, try one more time";
// if its empty or nothing was inputed print message 

//loops through our array list called users 
        for (User u : users) {
            if (u.getEmail().equals(user.getEmail()))
                return "This email is already used by another user. Please, use another email";
        }// if current index in array list is equal to current user object . Don’t add it and print error message 

        users.add(user);
        return "New user is created";
    }
//if the above conditions are not met  add it to our array list 


    public User getUserByEmail(String email) {
        for (User u : users) {
            if (u.getEmail().equals(email)) return u;
        }
        return null;
    }//takes email as a parameter, loops through users array and if the email entered matches an email already in our array, selectt it, otherwise do nothing

    public User[] getUsers() { return users.toArray(new User[0]); }
    public void clearServiceState() { users.clear(); }
}//converts our arraylist to an array


