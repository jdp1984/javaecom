package learning;

class DefaultOrder implements Order {

    private int customerId;
    private Product[] products;
    private String creditCard;
//storing variables 
    public boolean isCreditCardNumberValid(String input) {
        return input.matches("\\d{16}");
    }//checks if number Is 16 digits

    public void setCreditCardNumber(String input) { this.creditCard = input; }
    public void setProducts(Product[] products) { this.products = products; }
    public void setCustomerId(int id) { this.customerId = id; }
    public int getCustomerId() { return customerId; }
}
//setters provide controlled access to update private fields
