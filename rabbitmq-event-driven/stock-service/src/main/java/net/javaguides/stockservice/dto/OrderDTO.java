package net.javaguides.stockservice.dto;

public class OrderDTO {
    private String orderId;
    private String orderName;
    private String orderQuantity;
    private double price;

    public OrderDTO() {
    }

    public OrderDTO(String orderId, String orderName, String orderQuantity, double price) {
        this.orderId = orderId;
        this.orderName = orderName;
        this.orderQuantity = orderQuantity;
        this.price = price;
    }

    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public String getOrderName() {
        return orderName;
    }

    public void setOrderName(String orderName) {
        this.orderName = orderName;
    }

    public String getOrderQuantity() {
        return orderQuantity;
    }

    public void setOrderQuantity(String orderQuantity) {
        this.orderQuantity = orderQuantity;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    @Override
    public String toString() {
        return "OrderDTO{" +
                "orderId='" + orderId + '\'' +
                ", orderName='" + orderName + '\'' +
                ", orderQuantity='" + orderQuantity + '\'' +
                ", price=" + price +
                '}';
    }
}
