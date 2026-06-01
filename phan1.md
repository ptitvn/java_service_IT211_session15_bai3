Phần 1 – Phân tích logic
Vì sao /products truy cập được mà không cần đăng nhập?  
Ứng dụng Spring Boot hiện tại chưa tích hợp Spring Security. Khi không có dependency spring-boot-starter-security, mọi
request đi thẳng vào controller, không qua bước xác thực. Do đó, bất kỳ ai có URL đều gọi được API và nhận dữ liệu.

Nguyên nhân gốc rễ:

Không có cơ chế bảo mật mặc định.

Không có filter chặn request.

Không có user/password để xác thực.
→ Hậu quả: dữ liệu kho hàng bị lộ cho mọi người.