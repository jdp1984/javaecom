package learning;

class DefaultProduct implements Product {
    private int id;
    private String name;
    private String category;
    private double price;
// creating instance variables(each user has their own set)

    public DefaultProduct(int id, String name, String category, double price) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.price = price;
    }
//The constructor takes the user details that were entered and stores them in the instance variables of that specific user object.


    public int getId() { return id; }
    public String getProductName() { return name; }

//Getters allow other classes to safely read private instance variables without accessing them directly.

    public String toString() {
        return id + ". " + name + " (" + category + ") - €" + price;
    }
}
//defines how the object will look when printed 

