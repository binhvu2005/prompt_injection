package com.example.aopdemo;

import com.example.aopdemo.aspect.SecurityAspect;
import com.example.aopdemo.service.ProductService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class AopDemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(AopDemoApplication.class, args);
    }

    @Bean
    public CommandLineRunner demo(ProductService productService, SecurityAspect securityAspect) {
        return args -> {
            System.out.println("=== BẮT ĐẦU CHƯƠNG TRÌNH THỬ NGHIỆM AOP ASPECT ===");

            // 1. Thử nghiệm với vai trò hiện tại (VIP)
            System.out.println("\n--- Trường hợp 1: User hiện tại là VIP ---");
            System.out.println("Vai trò hiện tại: " + securityAspect.getCurrentUserRole());
            try {
                productService.addProduct("Laptop Dell XPS 15");
                System.out.println("LỖI CỰC KỲ NGHIÊM TRỌNG: Phương thức addProduct vẫn được thực thi!");
            } catch (RuntimeException e) {
                System.out.println("THÀNH CÔNG: Đã chặn hành động thành công bằng ngoại lệ! Lỗi bắt được: " + e.getMessage());
            }

            // 2. Thử nghiệm đổi vai trò thành ADMIN
            System.out.println("\n--- Trường hợp 2: Đổi vai trò user thành ADMIN ---");
            securityAspect.setCurrentUserRole("ADMIN");
            System.out.println("Vai trò hiện tại: " + securityAspect.getCurrentUserRole());
            try {
                productService.addProduct("MacBook Pro M3");
                System.out.println("THÀNH CÔNG: ADMIN đã thêm sản phẩm thành công!");
            } catch (RuntimeException e) {
                System.out.println("LỖI: ADMIN bị chặn không lý do! Lỗi bắt được: " + e.getMessage());
            }

            System.out.println("\n=== KẾT THÚC CHƯƠNG TRÌNH THỬ NGHIỆM ===");
        };
    }
}
