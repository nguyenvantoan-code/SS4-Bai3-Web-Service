Phần 1 – Lý thuyết
So sánh POST và PUT
Tiêu chí	POST	PUT
Mục đích	Tạo tài nguyên mới	Cập nhật hoặc thay thế tài nguyên
Idempotent	❌ Không	✅ Có
Gọi nhiều lần	Tạo nhiều dữ liệu mới	Kết quả vẫn như nhau
Server sinh ID	Thường có	Thường client cung cấp ID
Khi nào dùng	Create	Update/Replace
Idempotent là gì?

Idempotent nghĩa là:

Gửi cùng một request nhiều lần → kết quả trên server vẫn giống nhau.

Ví dụ PUT
PUT /api/v1/orders/100

Gửi 10 lần:

đơn hàng 100 vẫn chỉ có 1
dữ liệu bị ghi đè giống nhau

=> PUT là idempotent.

Ví dụ POST
POST /api/v1/orders

Gửi 10 lần:

tạo 10 đơn hàng mới
mỗi đơn có ID khác nhau

=> POST không idempotent.

Đồng nghiệp nào đúng?
Đồng nghiệp B đúng.

Vì:

Ta đang tạo mới Order
orderId do server tự sinh
Client không biết trước ID
Đây là hành vi chuẩn của HTTP POST
Endpoint đúng
POST /api/v1/orders