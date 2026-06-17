package learning;

// Main menu class that implements the Menu interface
class MainMenu implements Menu {

    // Scanner used to read user input from the console
    private java.util.Scanner scanner = new java.util.Scanner(System.in);

    // Starts the application menu loop
    public void start() {
        while (true) {

            // Display menu options
            printMenuHeader();

            // Read user input
            String input = scanner.nextLine();

            // Exit application if user types "exit"
            if (input.equals("exit")) System.exit(0);

            // Execute selected menu option
            switch (input) {
                case "1": signUp(); break;
                case "2": signInOrOut(); break;
                case "3": showProducts(); break;
                case "4": showOrders(); break;
                case "5": settings(); break;
                case "6": customerList(); break;
                default:
                    System.out.println("Only 1, 2, 3, 4, 5 is allowed. Try one more time.");
            }
        }
    }

    // Prints the main menu options
    public void printMenuHeader() {

        // Get currently logged-in user
        User user = ApplicationContext.getInstance().getLoggedInUser();

        System.out.println("\n=== MENU ===");
        System.out.println("1. Sign Up");

        // Display Sign In or Sign Out depending on login status
        System.out.println("2. " + (user == null ? "Sign In" : "Sign Out"));

        System.out.println("3. Product Catalog");
        System.out.println("4. My Orders");
        System.out.println("5. Settings");
        System.out.println("6. Customer List");
    }

    // Registers a new user
    private void signUp() {

        // Collect user information
        System.out.println("Enter first name:");
        String fn = scanner.nextLine();

        System.out.println("Enter last name:");
        String ln = scanner.nextLine();

        System.out.println("Enter password:");
        String pw = scanner.nextLine();

        System.out.println("Enter email:");
        String em = scanner.nextLine();

        // Create new user object
        User user = new DefaultUser(fn, ln, pw, em);

        // Register user through service layer
        String result = UserManagementServiceImpl.getInstance().registerUser(user);

        System.out.println(result);

        // Automatically log in newly registered user
        if (result.equals("New user is created"))
            ApplicationContext.getInstance().setLoggedInUser(user);
    }

    // Handles sign in and sign out functionality
    private void signInOrOut() {

        ApplicationContext ctx = ApplicationContext.getInstance();
        User u = ctx.getLoggedInUser();

        // If user is already logged in, sign them out
        if (u != null) {
            ctx.setLoggedInUser(null);
            System.out.println("Have a nice day! Look forward to welcoming back!");
            return;
        }

        // Prompt for login credentials
        System.out.println("Enter email:");
        String email = scanner.nextLine();

        System.out.println("Enter password:");
        String pass = scanner.nextLine();

        // Search for user by email
        User user = UserManagementServiceImpl.getInstance().getUserByEmail(email);

        // Validate credentials
        if (user == null || !user.getPassword().equals(pass)) {
            System.out.println("Unfortunately, such login and password doesn’t exist");
        } else {

            // Log user in
            ctx.setLoggedInUser(user);

            System.out.println(
                "Glad to see you back " +
                user.getFirstName() +
                " " +
                user.getLastName()
            );
        }
    }

    // Displays available products and allows adding them to cart
    private void showProducts() {

        ProductManagementService service =
                ProductManagementServiceImpl.getInstance();

        Cart cart = ApplicationContext.getInstance().getSessionCart();

        while (true) {

            // Display all products
            for (Product p : service.getProducts())
                System.out.println(p);

            System.out.println("Enter product id or 'menu' or 'checkout'");
            String input = scanner.nextLine();

            // Return to main menu
            if (input.equals("menu"))
                return;

            // Proceed to checkout
            if (input.equals("checkout")) {
                handleCheckout(cart);
                return;
            }

            try {

                // Convert input to product ID
                int id = Integer.parseInt(input);

                // Find product by ID
                Product p = service.getProductById(id);

                // Check if product exists
                if (p == null) {
                    System.out.println("Invalid product id");
                    continue;
                }

                // Add product to cart
                cart.addProduct(p);

                System.out.println("Added " + p.getProductName());

            } catch (Exception e) {

                // Handles invalid numeric input
                System.out.println("Invalid input");
            }
        }
    }

    // Handles purchase process
    private void handleCheckout(Cart cart) {

        ApplicationContext ctx = ApplicationContext.getInstance();
        User user = ctx.getLoggedInUser();

        // Ensure cart contains products
        if (cart.isEmpty()) {
            System.out.println("Your cart is empty");
            return;
        }

        // Ensure user is logged in
        if (user == null) {
            System.out.println("You are not logged in");
            return;
        }

        // Create new order
        DefaultOrder order = new DefaultOrder();

        // Copy cart products into order
        order.setProducts(cart.getProducts());

        // Assign order to current user
        order.setCustomerId(user.getId());

        while (true) {

            System.out.println("Enter credit card:");
            String cc = scanner.nextLine();

            // Validate credit card number
            if (!order.isCreditCardNumberValid(cc)) {
                System.out.println("Invalid card");
                continue;
            }

            // Save card number
            order.setCreditCardNumber(cc);

            // Store order
            OrderManagementServiceImpl.getInstance().addOrder(order);

            // Empty cart after successful purchase
            cart.clear();

            System.out.println("Purchase successful");
            return;
        }
    }

    // Displays orders belonging to the logged-in user
    private void showOrders() {

        ApplicationContext ctx = ApplicationContext.getInstance();
        User user = ctx.getLoggedInUser();

        // User must be logged in
        if (user == null) {
            System.out.println("Please log in first");
            return;
        }

        // Retrieve user's orders
        Order[] orders =
                OrderManagementServiceImpl.getInstance()
                .getOrdersByUserId(user.getId());

        // Check if any orders exist
        if (orders.length == 0) {
            System.out.println("No orders yet");
            return;
        }

        // Display orders
        for (Order o : orders)
            System.out.println("Order for user: " + o.getCustomerId());
    }

    // Allows user to update account settings
    private void settings() {

        ApplicationContext ctx = ApplicationContext.getInstance();
        User user = ctx.getLoggedInUser();

        // User must be logged in
        if (user == null) {
            System.out.println("Please log in first");
            return;
        }

        while (true) {

            System.out.println("1. Change Password");
            System.out.println("2. Change Email");
            System.out.println("menu to exit");

            String input = scanner.nextLine();

            // Return to main menu
            if (input.equals("menu"))
                return;

            switch (input) {

                case "1":
                    // Update password
                    System.out.println("Enter new password:");
                    user.setPassword(scanner.nextLine());
                    System.out.println("Password updated");
                    return;

                case "2":
                    // Update email
                    System.out.println("Enter new email:");
                    user.setEmail(scanner.nextLine());
                    System.out.println("Email updated");
                    return;

                default:
                    System.out.println("Only 1, 2 is allowed. Try one more time");
            }
        }
    }

    // Displays all registered users
    private void customerList() {

        for (User u : UserManagementServiceImpl.getInstance().getUsers()) {

            System.out.println(
                u.getId() + " " +
                u.getFirstName() + " " +
                u.getLastName() + " " +
                u.getEmail()
            );
        }
    }
}