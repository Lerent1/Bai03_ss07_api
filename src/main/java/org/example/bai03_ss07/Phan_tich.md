# PHÂN TÍCH BÀI 3 - CUSTOM ANNOTATION SECURITY

## 1. Input / Output

### Input

- amount
- toUser
- otp

### Output

- Thành công nếu OTP hợp lệ
- Exception nếu OTP sai hoặc rỗng

---

## 2. Vấn đề của cách làm cũ

Logic:

if (!verifyOtp(otp))

bị lặp ở nhiều method.

Điều này gây:

- Code duplication
- Khó bảo trì
- Business logic bị trộn với security logic

---

## 3. Tại sao Custom Annotation tối ưu hơn Pointcut theo tên hàm?

### Pointcut theo tên hàm

Nhược điểm:

- Phụ thuộc tên method
- Dễ sai khi đổi tên hàm
- Khó mở rộng
- Không thể hiện rõ ý nghĩa bảo mật

---

### Custom Annotation

Ưu điểm:

- Đánh dấu rõ method cần OTP
- Không phụ thuộc tên hàm
- Dễ mở rộng
- Tách biệt security và business logic
- Chỉ cần gắn annotation là có bảo mật

---

## 4. Giải pháp

Sử dụng:

- Custom Annotation @RequiresOTP
- Spring AOP @Around

để tự động xác thực OTP cho các method nhạy cảm.