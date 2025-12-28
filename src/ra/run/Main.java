package ra.run;

import ra.business.OrderBusiness;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            System.out.println("******************** QUẢN LÝ ĐƠN HÀNG ********************");
            System.out.println("1. Thêm đơn hàng");
            System.out.println("2. Hiển thị danh sách đơn hàng");
            System.out.println("3. Cập nhật trạng thái đơn hàng");
            System.out.println("4. Xóa đơn hàng");
            System.out.println("5. Tìm kiếm theo tên khách hàng");
            System.out.println("6. Thống kê");
            System.out.println("9. Thoát");
            System.out.print("Lựa chọn của bạn: ");

            choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {
                case 1 -> OrderBusiness.addOrder(scanner);
                case 2 -> OrderBusiness.displayOrders();
                case 3 -> OrderBusiness.updateStatus(scanner);
                case 4 -> OrderBusiness.deleteOrder(scanner);
                case 5 -> OrderBusiness.searchByCustomerName(scanner);
                case 6 -> OrderBusiness.statistics();
                case 9 -> System.out.println("Thoát chương trình!");
                default -> System.out.println("Lựa chọn không hợp lệ!");
            }
        } while (choice != 9);
    }
}
