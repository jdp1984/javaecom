package learning;

class DefaultUser implements User {
    private static int counter = 1;
// Static counter used to generate unique IDs for each user

    private int id;
    private String firstName;
    private String lastName;
    private String password;
    private String email;

// creating instance variables(each user has their own set)

    public DefaultUser(String firstName, String lastName, String password, String email) {
//The constructor takes the user details that were entered and stores them in the instance variables of that specific user object.
       
 this.id = counter++;
//Everytime values are passedinto our constructor the counter goes up 

        this.firstName = firstName;
        this.lastName = lastName;
        this.password = password;
        this.email = email;                         // Set user details from the input parameters
    }

    public static void clearState() { counter = 1; }
// reset counter to 0 when called

    public int getId() { return id; }
    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public String getPassword() { return password; }
    public String getEmail() { return email; }

//Getters allow other classes to safely read private instance variables without accessing them directly.


    public void setPassword(String newPassword) { this.password = newPassword; }
    public void setEmail(String newEmail) { this.email = newEmail; }

//Setters provide controlled access to update private fields of an object.
}