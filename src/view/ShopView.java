package view;

import model.Product;
import model.CartItem;

import java.util.List;
import java.util.Scanner;

public class ShopView {
    private Scanner scanner = new Scanner(System.in);

    public void displayProducts(List<Product> products) {
        System.out.println("\n--- Available Products ---");
        for (Product p : products) {
            System.out.println(p);
        }
    }

    public int getProductChoice() {
        System.out.print("Enter product ID to add to cart (0 to checkout): ");
        return scanner.nextInt();
    }

    public int getQuantity() {
        System.out.print("Enter quantity: ");
        return scanner.nextInt();
    }

    public void showCart(List<CartItem> cart) {
        System.out.println("\n--- Your Cart ---");
        if (cart.isEmpty()) {
            System.out.println("Cart is empty.");
            return;
        }
        double total = 0;
        for (CartItem item : cart) {
            System.out.println(item);
            total += item.getTotalPrice();
        }
        System.out.println("Total Amount: ₹" + total);
    }

    public void showMessage(String msg) {
        System.out.println(msg);
    }
}
