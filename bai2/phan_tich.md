## Trường hợp 1: Mã "VIP" thành công
- Code hiện tại: `logger.info("Áp dụng thành công cho user: {}", userId);`
- Đánh giá: ĐÚNG. Đây là luồng nghiệp vụ chạy bình thường, thành công nên sử dụng level INFO.

## 2. Trường hợp 2: Mã giảm giá hết hạn ("EXPIRED")
- Code hiện tại: `logger.warn("Mã giảm giá đã hết hạn: {}", code);`
- Đánh giá: ĐÚNG. Đây là lỗi validate/nghiệp vụ từ phía người dùng nhập sai mã, không phải lỗi hệ thống. Sử dụng level WARN là chính xác để tránh làm nhiễu log hệ thống.

## 3. Trường hợp 3: Lỗi mất kết nối DB 
- Code hiện tại: `logger.error("Lỗi mất kết nối DB khi check mã: {}", code);`
- Đánh giá: ĐÚNG. Mất kết nối cơ sở dữ liệu là lỗi nghiêm trọng ảnh hưởng đến vận hành (lỗi chết logic/database), bắt buộc phải dùng level ERROR để hệ thống giám sát có thể kích hoạt cảnh báo (alert) ngay lập tức.