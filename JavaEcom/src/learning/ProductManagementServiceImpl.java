package learning;

//ProductManagementServiceImpl is responsible for managing all products in the system
//It implements ProductManagementService interface
class ProductManagementServiceImpl implements ProductManagementService {

// Singleton instance (only one instance of this service exists in the application)
private static ProductManagementServiceImpl instance;

// Internal storage of all products using an ArrayList
// This list holds all Product objects in memory
private java.util.ArrayList<Product> products =
new java.util.ArrayList<>();

// Private constructor prevents other classes from creating new instances
// This enforces the Singleton pattern
private ProductManagementServiceImpl() {

// Pre-load initial products into the system
products.add(new DefaultProduct(1, "Laptop", "Electronics", 1000));
products.add(new DefaultProduct(2, "Phone", "Electronics", 500));
products.add(new DefaultProduct(3, "Headphones", "Audio", 100));
}

// Provides global access to the single instance of this class
public static ProductManagementServiceImpl getInstance() {

// If no instance exists yet, create one
if (instance == null)
instance = new ProductManagementServiceImpl();

// Return the existing (or newly created) instance
return instance;
}

// Returns all products as an array (not exposing the internal ArrayList directly)
public Product[] getProducts() {

// Convert ArrayList to array to protect internal data structure
return products.toArray(new Product[0]);
}

// Searches for a product by its ID
public Product getProductById(int id) {

// Loop through all products in the list
for (Product p : products)

// If product ID matches the input ID, return that product
if (p.getId() == id)
return p;

// If no matching product is found, return null
return null;
}

// Clears all products from the service (used for resetting state/testing)
public void clearServiceState() {
products.clear();
}
}