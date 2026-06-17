package learning;

interface OrderManagementService {
    void addOrder(Order order);
    Order[] getOrdersByUserId(int userId);
    Order[] getOrders();
}
