package ra.entity;

import java.util.Scanner;

public class Order {
    private static int autoId = 1;

    private int orderId;
    private String customerName;
    private String phoneNumber;
    private String address;
    private float orderAmount;
    private OrderStatus status;

    public Order() {
        this.orderId = autoId++;
        this.status = OrderStatus.PENDING;
    }

    public Order(String customerName, String phoneNumber,
                 String address, float orderAmount) {
        this.orderId = autoId++;
        this.customerName = customerName;
        this.phoneNumber = phoneNumber;
        this.address = address;
        this.orderAmount = orderAmount;
        this.status = OrderStatus.PENDING;
    }

    public int getOrderId() {
        return orderId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public float getOrderAmount() {
        return orderAmount;
    }

    public void setOrderAmount(float orderAmount) {
        this.orderAmount = orderAmount;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public void setStatus(OrderStatus status) {
        this.status = status;
    }

    // Nhập dữ liệu
    public void inputData(Scanner scanner) {
        System.out.print("Nhập tên khách hàng: ");
        this.customerName = scanner.nextLine();

        System.out.print("Nhập số điện thoại: ");
        this.phoneNumber = scanner.nextLine();

        System.out.print("Nhập địa chỉ giao hàng: ");
        this.address = scanner.nextLine();

        System.out.print("Nhập giá trị đơn hàng: ");
        this.orderAmount = Float.parseFloat(scanner.nextLine());
    }

    @Override
    public String toString() {
        return "OrderID: " + orderId +
                " | Customer: " + customerName +
                " | Phone: " + phoneNumber +
                " | Address: " + address +
                " | Amount: " + orderAmount +
                " | Status: " + status;
    }
}
