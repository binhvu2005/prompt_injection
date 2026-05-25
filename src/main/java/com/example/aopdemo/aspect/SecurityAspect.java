package com.example.aopdemo.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class SecurityAspect {

    private String currentUserRole = "VIP"; // Giả lập user chỉ là VIP

    @Before("execution(* com.example.aopdemo.service.ProductService.add*(..))")
    public void verifyUser(JoinPoint joinPoint) {
        if (!"ADMIN".equals(currentUserRole)) {
            // Sửa lỗi logic: Ném RuntimeException để chặn luồng chạy của chương trình ngay lập tức
            System.out.println("!! TRUY CẬP BỊ TỪ CHỐI !! User không có quyền. Đang ném ngoại lệ...");
            throw new RuntimeException("!! TRUY CẬP BỊ TỪ CHỐI !! User không có quyền.");
        }
    }

    // Thêm getter/setter (nếu cần thiết để test/demo việc thay đổi role)
    public String getCurrentUserRole() {
        return currentUserRole;
    }

    public void setCurrentUserRole(String currentUserRole) {
        this.currentUserRole = currentUserRole;
    }
}
