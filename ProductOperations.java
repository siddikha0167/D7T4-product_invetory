public interface ProductOperations {

    void addProduct(Product p);

    void viewProducts();

    void searchProduct(int id);

    void updateProduct(int id, double price, int stock);

    void deleteProduct(int id);

    void lowStockProducts();
}