package learning;

//DefaultCart represents a user's shopping cart
//It stores all products the user has added before checkout
class DefaultCart implements Cart {

// Internal ArrayList used to store products in the cart
private java.util.ArrayList<Product> products =
new java.util.ArrayList<>();

// Checks whether the cart contains any products
public boolean isEmpty() {

// Returns true if products list is empty
// Returns false if products exist in the cart
return products.isEmpty();
}

// Adds a product to the cart
public void addProduct(Product product) {

// Add the supplied product object to the products list
products.add(product);
}

// Returns all products currently in the cart
public Product[] getProducts() {

// Convert ArrayList<Product> into Product[]
// and return it
return products.toArray(new Product[0]);
}

// Removes all products from the cart
public void clear() {

// Empty the products list
products.clear();
}
}
