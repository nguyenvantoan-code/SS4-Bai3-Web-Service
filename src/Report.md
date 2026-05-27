Phần 1 – Lý thuyết
So sánh @PathVariable và @RequestParam
Tiêu chí	@PathVariable	@RequestParam
Vị trí trên URL	Nằm trong path URL	Nằm sau dấu ?
Mục đích	Định danh tài nguyên cụ thể	Lọc, tìm kiếm, phân trang
Bắt buộc	Thường bắt buộc	Có thể optional
RESTful	Rất RESTful	Dùng cho query/filter
Ví dụ	/movies/M001	/movies?genre=Sci-Fi
Tình huống nào dùng gì?
Tình huống A — Xem chi tiết phim
GET /api/v1/movies/M001

✅ Dùng @PathVariable

Vì:

M001 là ID định danh duy nhất của tài nguyên Movie
URL đang chỉ đến một resource cụ thể

Ví dụ:

@GetMapping("/movies/{movieId}")
Tình huống B — Lọc theo thể loại
GET /api/v1/movies?genre=Sci-Fi

✅ Dùng @RequestParam

Vì:

genre là điều kiện lọc
Không đại diện cho tài nguyên duy nhất
Có thể có nhiều phim cùng genre

Ví dụ:

@GetMapping("/movies")
Vì sao không nên hoán đổi?
❌ Không nên dùng @RequestParam cho ID tài nguyên

Ví dụ:

/movies?id=M001

Vẫn chạy được nhưng kém RESTful hơn:

ID tài nguyên nên nằm trong path
URL không biểu diễn rõ resource
❌ Không nên dùng @PathVariable cho filter

Ví dụ:

/movies/Sci-Fi

Gây mơ hồ:

Đây là movieId?
Hay genre?
Khó mở rộng thêm nhiều điều kiện lọc
Thiết kế RESTful chuẩn
Xem chi tiết
GET /api/v1/movies/M001
Lọc dữ liệu
GET /api/v1/movies?genre=Sci-Fi