package com.product.main;

import com.product.service.ProductService;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ProductService productService = new ProductService();

        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n========= HỆ THỐNG QUẢN LÝ SẢN PHẨM =========");
            System.out.println("1. Thêm sản phẩm mới");
            System.out.println("2. Sửa thông tin sản phẩm");
            System.out.println("3. Xóa sản phẩm");
            System.out.println("4. Hiển thị toàn bộ danh sách");
            System.out.println("5. Lọc sản phẩm có giá > 100");
            System.out.println("6. Tính tổng giá trị tất cả sản phẩm");
            System.out.println("0. Thoát chương trình");
            System.out.print("Mời bạn chọn chức năng (0-6): ");

            int choice;
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Vui lòng nhập vào một số nguyên hợp lệ!");
                continue;
            }

            switch (choice) {
                case 1: productService.addProduct(); break;
                case 2: productService.updateProduct(); break;
                case 3: productService.deleteProduct(); break;
                case 4: productService.showProducts(); break;
                case 5: productService.filterProductsByPrice(); break;
                case 6: productService.calculateTotalValue(); break;
                case 0:
                    System.out.println("Cảm ơn bạn đã sử dụng chương trình. Tạm biệt!");
                    System.exit(0);
                default:
                    System.out.println("Chức năng không tồn tại. Vui lòng chọn lại.");
            }
        }
    }
}