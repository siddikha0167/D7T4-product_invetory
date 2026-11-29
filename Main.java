import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ProductOperations dao = new ProductDAO();

        int ch;

        do {

            System.out.println("\n===== PRODUCT INVENTORY MANAGEMENT =====");
            System.out.println("1. Add Product");
            System.out.println("2. View All Products");
            System.out.println("3. Search Product");
            System.out.println("4. Update Product");
            System.out.println("5. Delete Product");
            System.out.println("6. Display Low Stock Products");
            System.out.println("7. Exit");

            System.out.println("Enter your choice:");
            ch = sc.nextInt();

            switch (ch) {

                case 1:

                    System.out.println("Enter Product ID:");
                    int id = sc.nextInt();

                    System.out.println("Enter Product Name:");
                    String name = sc.next();

                    System.out.println("Enter Category:");
                    String category = sc.next();

                    System.out.println("Enter Price:");
                    double price = sc.nextDouble();

                    System.out.println("Enter Stock Quantity:");
                    int stock = sc.nextInt();

                    Product p = new Product(id, name, category, price, stock);

                    dao.addProduct(p);

                    break;

                case 2:

                    dao.viewProducts();

                    break;

                case 3:

                    System.out.println("Enter Product ID:");
                    int searchId = sc.nextInt();

                    dao.searchProduct(searchId);

                    break;

                case 4:

                    System.out.println("Enter Product ID:");
                    int updateId = sc.nextInt();

                    System.out.println("Enter New Price:");
                    double newPrice = sc.nextDouble();

                    System.out.println("Enter New Stock Quantity:");
                    int newStock = sc.nextInt();

                    dao.updateProduct(updateId, newPrice, newStock);

                    break;

                case 5:

                    System.out.println("Enter Product ID:");
                    int deleteId = sc.nextInt();

                    dao.deleteProduct(deleteId);

                    break;

                case 6:

                    dao.lowStockProducts();

                    break;

                case 7:

                    System.out.println("Thank you!");

                    break;

                default:

                    System.out.println("Invalid choice!");

            }

        } while (ch != 7);

        sc.close();
    }
}