package process;

import order.Order;
import products.Product;

public class OrderProcessor<T extends Product> extends Thread {
    private final Order<T> order;

    public OrderProcessor(final Order<T> order) {
        this.order = order;
    }

    public void processOrder() {
        System.out.printf("Starting processing of the order [%s] for product [%s]...%n", order.getId(), order.getProduct().getId());

        try {
            Thread.sleep(500L);
        } catch (final InterruptedException e) {
            System.err.printf("Order processing was interrupted: %s%n", e.getMessage());
        }

        System.out.printf("Processing finished of the order [%s] for product [%s]%n", order.getId(), order.getProduct().getId());
    }
}
