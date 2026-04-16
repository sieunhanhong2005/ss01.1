// 1. Đoạn code sai:

public RechargeService() {
    this.gateway = new InternalPaymentGateway(); // ĐÂY LÀ DÒNG CODE SAI
}
// 2. nguyên nhân :

// Vi phạm tính Loose Coupling (Gắn kết lỏng): Việc sử dụng từ khóa new trực tiếp bên trong Constructor khiến lớp RechargeService bị phụ thuộc cứng vào InternalPaymentGateway. Nếu muốn đổi sang Momo hay ZaloPay, ta buộc phải sửa mã nguồn của chính lớp này.

// Vi phạm nguyên lý IoC (Inversion of Control): RechargeService đang tự giành quyền khởi tạo phụ thuộc (Dependency) thay vì nhường quyền đó cho Spring Container. Điều này làm mất đi khả năng "đảo ngược điều khiển", khiến hệ thống không thể linh hoạt thay đổi các cổng thanh toán thông qua cấu hình.

// Khó khăn khi Unit Test: Không thể thay thế cổng thanh toán thật bằng một đối tượng giả lập (Mock) vì nó đã bị "đóng đinh" ngay khi khởi tạo đối tượng.