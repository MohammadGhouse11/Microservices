package net.javaguides.emailservice.dto;

public class OrderEventDTO {

    private String status;
    private String message;
    private OrderDTO orderDTO;

    public OrderEventDTO() {
    }

    public OrderEventDTO(String status, String message, OrderDTO orderDTO) {
        this.status = status;
        this.message = message;
        this.orderDTO = orderDTO;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public OrderDTO getOrderDTO() {
        return orderDTO;
    }

    public void setOrderDTO(OrderDTO orderDTO) {
        this.orderDTO = orderDTO;
    }

    @Override
    public String toString() {
        return "OrderEventDTO{" +
                "status='" + status + '\'' +
                ", message='" + message + '\'' +
                ", orderDTO=" + orderDTO +
                '}';
    }
}
