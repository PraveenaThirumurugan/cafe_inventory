import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Product[] products = new Product[10];
        int count = 0;

        while (true) {
            System.out.println("\n--- Campus Cafe Inventory ---");
            System.out.println("1. Add product");
            System.out.println("2. Display all products");
            System.out.println("3. Total stock value");
            System.out.println("4. Average price");
            System.out.println("5. Restock a product");
            System.out.println("6. Duplicate a product");
            System.out.println("0. Exit");
            Integer choice = readInt(sc, "Choose: ");
            if (choice == null || choice == 0) {
                break;
            }

            switch (choice) {
                case 1:
                    System.out.print("Name: ");
                    if (!sc.hasNextLine()) {
                        System.out.println("\nInput ended.");
                        break;
                    }
                    String name = sc.nextLine();
                    Double price = readDouble(sc, "Price: ");
                    if (price == null) {
                        break;
                    }
                    Integer quantity = readInt(sc, "Quantity: ");
                    if (quantity == null) {
                        break;
                    }
                    if (count == products.length) {
                        System.out.println("Inventory is full.");
                    } else if (!Double.isFinite(price) || price <= 0 || quantity < 0) {
                        System.out.println("Invalid product: price must be positive and finite, and quantity cannot be negative.");
                    } else {
                        products[count] = new Product(name, price, quantity);
                        count++;
                        System.out.println("Product added.");
                    }
                    break;
                case 2:
                    if (count == 0) {
                        System.out.println("No products in inventory.");
                    } else {
                        for (int i = 0; i < count; i++) {
                            System.out.print((i + 1) + ". ");
                            products[i].display();
                        }
                    }
                    break;
                case 3:
                    if (count == 0) {
                        System.out.println("No products in inventory.");
                    } else {
                        double total = 0;
                        for (int i = 0; i < count; i++) {
                            total += products[i].stockValue();
                        }
                        System.out.println("Total stock value: Rs " + total);
                    }
                    break;
                case 4:
                    if (count == 0) {
                        System.out.println("No products in inventory.");
                    } else {
                        double totalPrices = 0;
                        for (int i = 0; i < count; i++) {
                            totalPrices += products[i].price;
                        }
                        double average = totalPrices / count;
                        System.out.println("Average price: Rs " + average);
                        System.out.println("Rounded down: " + (int) average);
                    }
                    break;
                case 5:
                    Integer num = readInt(sc, "Product number: ");
                    if (num == null) {
                        break;
                    }
                    Integer extra = readInt(sc, "Quantity to add: ");
                    if (extra == null) {
                        break;
                    }
                    if (num < 1 || num > count || extra <= 0) {
                        System.out.println("Invalid product number or restock quantity.");
                    } else if (extra > Integer.MAX_VALUE - products[num - 1].quantity) {
                        System.out.println("Restock quantity is too large.");
                    } else {
                        products[num - 1].quantity += extra;
                        System.out.println("Product restocked.");
                    }
                    break;
                case 6:
                    Integer n = readInt(sc, "Product number: ");
                    if (n == null) {
                        break;
                    }
                    if (n < 1 || n > count) {
                        System.out.println("Invalid product number.");
                    } else if (count == products.length) {
                        System.out.println("Inventory is full.");
                    } else {
                        Product copy = new Product(products[n - 1]);
                        copy.name = copy.name + " (copy)";
                        products[count] = copy;
                        count++;
                        System.out.println("Product duplicated.");
                    }
                    break;
                default:
                    System.out.println("Invalid choice, try again.");
            }
        }
        System.out.println("Goodbye!");
        System.out.println("Products created in total: " + Product.totalProducts);
        sc.close();
    }

    private static Integer readInt(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            if (!sc.hasNextLine()) {
                System.out.println("\nInput ended.");
                return null;
            }
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid whole number.");
            }
        }
    }

    private static Double readDouble(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            if (!sc.hasNextLine()) {
                System.out.println("\nInput ended.");
                return null;
            }
            try {
                return Double.parseDouble(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }
}
