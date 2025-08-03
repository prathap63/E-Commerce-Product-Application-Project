package ecommerce;
import controller.ShopController;
import view.ShopView;

public class Main {
    public static void main(String[] args) {
        ShopView view = new ShopView();
        ShopController controller = new ShopController(view);
        controller.startShopping();
    }
}
