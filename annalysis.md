# 1. Xác định Input/Output

**Input:** Đối tượng `UserRegistrationDto` chứa `password` và `confirmPassword`.
- **Bẫy dữ liệu:**
  - Cả hai trường đều null (gây lỗi khi gọi `.equals()`)
  - Một trường null, một trường có giá trị

**Output:**
- Trả về `true` nếu hai chuỗi khớp nhau
- Ngược lại trả về `false` kèm thông báo lỗi gắn vào toàn bộ Form

# 2. Đề xuất 2 giải pháp kỹ thuật

## Giải pháp 1: Xử lý thủ công tại Controller
- Dùng `if (!dto.getPassword().equals(dto.getConfirmPassword()))` sau đó dùng `bindingResult.rejectValue(...)` để đẩy lỗi vào bộ nhớ đệm của Spring.

## Giải pháp 2: Custom Validation cấp độ Class (Class-Level)
- Tạo một Annotation (ví dụ: `@PasswordMatch`) gắn ngay trên đầu Class DTO. Logic so sánh sẽ nằm trong một Class Validator riêng biệt.

# Phần 2: So sánh & Lựa chọn

| Tiêu chí                  | Giải pháp 1: Controller/Service | Giải pháp 2: Class-Level Annotation |
|--------------------------|:-------------------------------:|:-----------------------------------:|
| Boilerplate Code         | Nhiều (phải lặp lại if-else ở mọi hàm đăng ký/đổi mật khẩu). | Ít (chỉ cần gắn một dòng Annotation). |
| Khả năng tái sử dụng     | Thấp                            | Rất cao (dùng được cho Form Đăng ký, Đổi mật khẩu, Quên mật khẩu). |
| Separation of Concerns   | Vi phạm (Controller phải làm cả việc kiểm tra logic dữ liệu). | Tốt (Logic validate tách rời khỏi logic điều hướng). |
| Trải nghiệm code         | Dễ viết nhưng khó bảo trì        | Chuyên nghiệp, đúng chuẩn Clean Code. |

**=> Chốt giải pháp:** Giải pháp 2 (Class-Level Annotation) là lựa chọn tối ưu nhất cho hệ thống mạng xã hội lớn.
