package com.product.service;

import com.product.model.Product;
import java.util.HashMap;
import java.util.Scanner;

public class ProductService {
    private HashMap<Integer, Product> productMap = new HashMap<>();
    private Scanner scanner = new Scanner(System.in);



    public void addProduct() {
        System.out.print("Nhập ID: ");
        int id = Integer.parseInt(scanner.nextLine());

        if (productMap.containsKey(id)) {
            System.out.println("Lỗi: ID này đã tồn tại trong hệ thống!");
            return;
        }

        System.out.print("Nhập tên sản phẩm: ");
        String name = scanner.nextLine();
        System.out.print("Nhập giá sản phẩm: ");
        double price = Double.parseDouble(scanner.nextLine());

        productMap.put(id, new Product(id, name, price));
        System.out.println("Thêm thành công!");
    }

    public void updateProduct() {
        System.out.print("Nhập ID : ");
        int id = Integer.parseInt(scanner.nextLine());

        if (!productMap.containsKey(id)) {
            System.out.println("Lỗi: Không tìm thấy sản phẩm có ID = " + id);
            return;
        }

        Product currentProduct = productMap.get(id);
        System.out.print("Nhập tên mới: ");
        String newName = scanner.nextLine();
        if (!newName.trim().isEmpty()) {
            currentProduct.setName(newName);
        }

        System.out.print("Nhập giá mới: ");
        double newPrice = Double.parseDouble(scanner.nextLine());
        if (newPrice != -1) {
            currentProduct.setPrice(newPrice);
        }

        System.out.println("Cập nhật  thành công!");
    }

    public void deleteProduct() {

        System.out.print("Nhập ID : ");
        int id = Integer.parseInt(scanner.nextLine());

        if (productMap.containsKey(id)) {
            productMap.remove(id);
            System.out.println("Đã xóa sản phẩm có ID = " + id + " thành công!");
        } else {
            System.out.println("Lỗi: Không tìm thấy sản phẩm có ID = " + id);
        }
    }

    public void showProducts() {
        System.out.println("\n--- DANH SÁCH TOÀN BỘ SẢN PHẨM ---");
        if (productMap.isEmpty()) {
            System.out.println("Danh sách trống.");
            return;
        }
        productMap.values().forEach(p->System.out.println(p));
    }

    public void filterProductsByPrice() {
        System.out.println("\n--- DANH SÁCH SẢN PHẨM CÓ GIÁ > 100 ---");
        long count = productMap.values().stream()
                .filter(p -> p.getPrice() > 100)
                .peek(System.out::println)
                .count();

        if (count == 0) {
            System.out.println("Không có sản phẩm nào có giá lớn hơn 100.");
        }
    }

    public void calculateTotalValue() {
        System.out.println("\n--- TỔNG GIÁ TRỊ TOÀN BỘ KHO HÀNG ---");
        double totalSum = productMap.values().stream()
                .mapToDouble(p->p.getPrice())
                .sum();

        System.out.printf("Tổng giá trị tất cả các sản phẩm hiện tại: %,.2f\n", totalSum);
    }
}