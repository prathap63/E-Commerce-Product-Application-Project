package controller;

import model.Product;
import model.CartItem;
import view.ShopView;

import java.util.*;

public class ShopController {
    private List<Product> products = new ArrayList<>();
    private List<CartItem> cart = new ArrayList<>();
    private ShopView view;

    public ShopController(ShopView view) {
        this.view = view;
        seedProducts();
    }

    private void seedProducts() {
        products.add(new Product(1, "T-Shirt", 499));
        products.add(new Product(2, "Jeans", 999));
        products.add(new Product(3, "Shoes", 1499));
        products.add(new Product(4, "Backpack", 799));
    }

    public void startShopping() {
        while (true) {
            view.displayProducts(products);
            int productId = view.getProductChoice();

            if (productId == 0) {
                view.showCart(cart);
                view.showMessage("Thank you for shopping!");
                break;
            }

            Product selectedProduct = findProductById(productId);
            if (selectedProduct == null) {
                view.showMessage("Invalid Product ID.");
                continue;
            }

            int qty = view.getQuantity();
            if (qty <= 0) {
                view.showMessage("Invalid quantity.");
                continue;
            }

            cart.add(new CartItem(selectedProduct, qty));
            view.showMessage("Product added to cart.");
        }
    }

    private Product findProductById(int id) {
        for (Product p : products) {
            if (p.getId() == id)
                return p;
        }
        return null;
    }
}
