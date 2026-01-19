package CoffeeShopOrderingSystem;
public class Barista implements Runnable {
    private final CoffeeShop coffeeShop;

    // Parameterized Constructor to set the initial instance values
    public Barista(CoffeeShop coffeeShop) {
        this.coffeeShop = coffeeShop;
    }

    @Override
    public void run() {
        try {
            while (true) {
                String order = coffeeShop.prepareOrder(); // Prepare orders
                if (order == null) { // Null indicates shop closure
                    System.out.println(Thread.currentThread().getName() + " is stopping.");
                    break;
                }
                Thread.sleep((long) (Math.random() * 1000)); // Simulate preparation time
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}