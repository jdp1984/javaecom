package learning;

//OrderManagementServiceImpl is responsible for managing all orders in the system
//It implements the OrderManagementService interface
class OrderManagementServiceImpl implements OrderManagementService {

// Singleton instance (only one instance of this service exists in the application)
private static OrderManagementServiceImpl instance;

// Internal storage for all orders
// This ArrayList holds every Order placed in the system
private java.util.ArrayList<Order> orders =
new java.util.ArrayList<>();

// Private constructor prevents other classes from creating new instances
// This enforces the Singleton pattern
private OrderManagementServiceImpl() {}

// Provides global access to the single instance of this class
public static OrderManagementServiceImpl getInstance() {

// If instance does not exist yet, create it
if (instance == null)
instance = new OrderManagementServiceImpl();

// Return existing (or newly created) instance
return instance;
}

// Adds a new order to the system
public void addOrder(Order order) {

// Store the order in the orders list
orders.add(order);
}

// Returns all orders belonging to a specific user
public Order[] getOrdersByUserId(int userId) {

// Stream through all orders
// Filter only orders where customerId matches userId
// Convert result back into an array
return orders.stream()
.filter(o -> o.getCustomerId() == userId)
.toArray(Order[]::new);
}

// Returns all orders in the system as an array
public Order[] getOrders() {

// Convert internal ArrayList to array
return orders.toArray(new Order[0]);
}

// Clears all stored orders (used for resetting state/testing)
public void clearServiceState() {
orders.clear();
}
}
