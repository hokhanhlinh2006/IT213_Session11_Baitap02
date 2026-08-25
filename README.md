# Bài 2: Quy Trình Tính Chi Phí LLM (BigDecimal) & Metadata Tagging

Dự án này là lời giải cho Bài 2 khóa học IT213 (Spring AI & LLM integration).

## Yêu cầu triển khai:
- Tiện ích tính toán chi phí sử dụng API LLM `LlmCostCalculator`
- Sử dụng chuẩn `BigDecimal` để loại bỏ hoàn toàn sai số.
- Thiết kế record `TraceMetadata` lưu trữ thông tin log kiểm toán có khả năng Map sang chuỗi JSON nhanh chóng.
- Unit testing đảm bảo kết quả chính xác 100%.

---

## Lý giải lý thuyết: Tại sao KHÔNG dùng `double` hoặc `float` cho bài toán lập trình Tài Chính?

Trong ngôn ngữ lập trình Java (và hầu hết các ngôn ngữ lập trình hiện đại), kiểu dữ liệu `double` và `float` áp dụng chuẩn **IEEE 754** để biểu diễn số thực bằng dấu phẩy động dạng nhị phân. Điều này dẫn đến những sai số nghiêm trọng khi áp dụng cho bài toán tài chính:

### 1. Lỗi biểu diễn nhị phân (Binary Representation Error)
Máy tính chỉ có thể lưu trữ số dưới định dạng cơ số 2 (nhị phân). Một số phân số thập phân có thể biểu diễn hữu hạn trong cơ số 10 (như `0.1` hay `0.075`), nhưng lại trở thành những phân số vô hạn tuần hoàn trong hệ nhị phân (giống như `1/3 = 0.333333...` trong hệ thập phân).
Và bởi vì bộ nhớ máy tính có hạn (32-bit cho float, 64-bit cho double), nó buộc phải **cắt giảm** bớt phần đuôi, gây thất thoát giá trị độ chính xác tuyệt đối.

Ví dụ kinh điển trong Java:
```java
System.out.println(0.1 + 0.2); 
// Kết quả: 0.30000000000000004 thay vì 0.3
```

### 2. Vi phạm nguyên tắc tính toán tài chính
Ngành tài chính (kế toán, kiểm toán, ngân hàng) yêu cầu các phép tính phải **Chính xác tuyệt đối 100%**. Nếu ta sử dụng `double` hoặc `float` để tính tiền lãi suất hay chi phí gọi API qua hàng tỷ giao dịch, sai số nhỏ lẻ cỡ siêu vi sẽ được dồn lên tạo thành khoản thất thoát vĩ mô, làm sai lệch báo cáo kiểm toán doanh thu.

### 3. Giải pháp: Sử dụng `BigDecimal`
Kiểu dữ liệu `java.math.BigDecimal` xử lý số thực trong bộ nhớ không khác gì một chuỗi, và cho phép quản lý độ dài (scale) linh hoạt cũng như luật làm tròn (RoundingMode). Nhờ vậy, BigDecimal không bị phụ thuộc vào chuẩn IEEE 754 và luôn đảm bảo:
* **Không mất mát độ chính xác:** `new BigDecimal("0.1")` thực sự giữ nguyên giá trị `0.1`.
* **Kiểm soát làm tròn rõ ràng:** Ví dụ sử dụng `RoundingMode.HALF_UP` cho bài toán tính toán chi phí chia nhỏ từng $0.00000001 (8 chữ số thập phân).
