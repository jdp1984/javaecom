package learning;

//ApplicationContext is a global shared object that stores application-wide state
//(e.g. logged-in user, current cart, main menu)
//It follows the Singleton pattern so only ONE instance exists in the whole app
class ApplicationContext {

// Singleton instance of ApplicationContext
private static ApplicationContext instance;

// Stores the currently logged-in user (null if no user is logged in)
private User loggedInUser;

// Stores reference to the main menu of the application
private Menu mainMenu;

// Stores the current session cart (user's shopping cart during runtime)
private Cart sessionCart;

// Private constructor prevents other classes from creating instances
// Ensures only one ApplicationContext exists
private ApplicationContext() {}

// Returns the single instance of ApplicationContext
public static ApplicationContext getInstance() {

// Create instance if it doesn't exist yet
if (instance == null)
instance = new ApplicationContext();

// Return the shared instance
return instance;
}

// Sets the currently logged-in user
public void setLoggedInUser(User user) {

// If a user logs in/out, clear the cart to avoid mixing sessions
if (this.sessionCart != null)
this.sessionCart.clear();

// Update the logged-in user
this.loggedInUser = user;
}

// Returns the currently logged-in user (can be null)
public User getLoggedInUser() {
return loggedInUser;
}

// Store reference to the main menu
public void setMainMenu(Menu menu) {
this.mainMenu = menu;
}

// Retrieve the main menu reference
public Menu getMainMenu() {
return mainMenu;
}

// Get the current session cart (create it if it doesn't exist yet)
public Cart getSessionCart() {

// Lazy initialization: only create cart when needed
if (sessionCart == null)
sessionCart = new DefaultCart();

return sessionCart;
}
}
