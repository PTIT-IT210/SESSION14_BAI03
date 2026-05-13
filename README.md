Phân tích bài toán (I/O): Định nghĩa rõ dữ liệu đầu vào (Input) và kết quả mong đợi (Output)
Đề xuất giải pháp: Trình bày ý tưởng để ngăn chặn việc bán lố (Ví dụ: "Sử dụng @Version để Optimistic Lock" hoặc "Sử dụng Pessimistic Write Lock để khóa dòng dữ liệu")
Thiết kế các bước: Vẽ sơ đồ luồng (Flowchart) hoặc gạch đầu dòng tuần tự các bước từ lúc bắt đầu Transaction đến khi kết thúc

Input
customerId
productId
quantity

Output
Tạo Order thành công
Trừ stock sản phẩm
Trả về: Đặt hàng thành công

hết hàng
Không tạo Order
Không trừ stock
Trả về: "Hết hàng"

nhiều người mua cùng lúc: Không được bán quá số lượng tồn kho

Trường hợp bán lố:
Nếu ko có dùng transaction và lock dữ liệu, có thể đọc cùng 1 giá trị stock

Giải pháp:
Dùng pressimistic Write Lock: 1 trans xử lý product A, các trans khác phải chờ

Luồng:
Mở transaction
Khoá product
Check product có tồn tại hay ko 
Check stock
 - ko đủ rollback -> ko tạo order -> trả hết hàng 
Đủ hàng -> tạo order
trừ stock
Lưu order và product 
commit 
Trả đặt hàng thành công