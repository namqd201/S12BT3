package ra.business;

import ra.entity.Order;
import ra.entity.OrderStatus;

import java.util.*;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

public class OrderBusiness {
    private static List<Order> orders = new ArrayList<>();

    private static final Pattern PHONE_REGEX =
            Pattern.compile("^(03|05|07|08|09)\\d{8}$");

    // Thêm đơn hàng
    public static void addOrder(Scanner scanner) {
        Order o = new Order();

        while (true) {
            o.inputData(scanner);

            if (o.getCustomerName().length() < 6 || o.getCustomerName().length() > 100) {
                System.out.println("Tên khách hàng không hợp lệ!");
                continue;
            }

            if (!PHONE_REGEX.matcher(o.getPhoneNumber()).matches()) {
                System.out.println("Số điện thoại không hợp lệ!");
                continue;
            }

            if (o.getAddress().isEmpty()) {
                System.out.println("Địa chỉ không được để trống!");
                continue;
            }

            if (o.getOrderAmount() <= 0) {
                System.out.println("Giá trị đơn hàng phải > 0!");
                continue;
            }

            break;
        }

        orders.add(o);
        System.out.println("Thêm đơn hàng thành công!");
    }

    // Hiển thị danh sách (giá trị giảm dần)
    public static void displayOrders() {
        orders.stream()
                .sorted((a, b) -> Float.compare(b.getOrderAmount(), a.getOrderAmount()))
                .forEach(System.out::println);
    }

    // Cập nhật trạng thái
    public static void updateStatus(Scanner scanner) {
        System.out.print("Nhập mã đơn hàng: ");
        int id = Integer.parseInt(scanner.nextLine());

        Optional<Order> opt = orders.stream()
                .filter(o -> o.getOrderId() == id)
                .findFirst();

        opt.ifPresentOrElse(o -> {
            if (o.getStatus() == OrderStatus.PENDING) {
                o.setStatus(OrderStatus.SHIPPED);
            } else if (o.getStatus() == OrderStatus.SHIPPED) {
                o.setStatus(OrderStatus.DELIVERED);
            } else {
                System.out.println("Đơn hàng đã Delivered, không thể cập nhật!");
                return;
            }
            System.out.println("Cập nhật trạng thái thành công!");
        }, () -> System.out.println("Không tìm thấy đơn hàng!"));
    }

    // Xóa đơn hàng (chỉ Pending)
    public static void deleteOrder(Scanner scanner) {
        System.out.print("Nhập mã đơn hàng cần xóa: ");
        int id = Integer.parseInt(scanner.nextLine());

        Optional<Order> opt = orders.stream()
                .filter(o -> o.getOrderId() == id)
                .findFirst();

        opt.ifPresentOrElse(o -> {
            if (o.getStatus() == OrderStatus.PENDING) {
                orders.remove(o);
                System.out.println("Đã xóa đơn hàng!");
            } else {
                System.out.println("Chỉ được xóa đơn hàng ở trạng thái Pending!");
            }
        }, () -> System.out.println("Không tìm thấy đơn hàng!"));
    }

    // Tìm kiếm theo tên khách hàng
    public static void searchByCustomerName(Scanner scanner) {
        System.out.print("Nhập tên khách hàng: ");
        String keyword = scanner.nextLine().toLowerCase();

        List<Order> result = orders.stream()
                .filter(o -> o.getCustomerName().toLowerCase().contains(keyword))
                .collect(Collectors.toList());

        if (result.isEmpty()) {
            System.out.println("Không tìm thấy đơn hàng!");
        } else {
            result.forEach(System.out::println);
        }
    }

    // Thống kê
    public static void statistics() {
        System.out.println("Tổng số đơn hàng: " + orders.size());

        float totalRevenue = (float) orders.stream()
                .filter(o -> o.getStatus() == OrderStatus.DELIVERED)
                .mapToDouble(Order::getOrderAmount)
                .sum();
        System.out.println("Tổng doanh thu (Delivered): " + totalRevenue);

        Map<OrderStatus, Long> countByStatus = orders.stream()
                .collect(Collectors.groupingBy(Order::getStatus, Collectors.counting()));
        countByStatus.forEach((k, v) ->
                System.out.println(k + ": " + v + " đơn"));

        orders.stream()
                .max(Comparator.comparing(Order::getOrderAmount))
                .ifPresent(o ->
                        System.out.println("Đơn hàng giá trị lớn nhất: " + o));
    }
}
