Phần 1 – Phân tích logic

Client nhận về:

[Movie@3a1b2c3d, Movie@4f2e1a0b]

thay vì JSON vì phương thức:

return movies.toString();

đang gọi toString() của List<Movie>.

Nguyên nhân gốc rễ
movies là một List<Movie>.
Khi gọi toString(), Java sẽ gọi tiếp toString() của từng object Movie.
Nhưng class Movie không override phương thức toString().
Vì vậy Java dùng toString() mặc định của Object.

Dạng mặc định là:

TênClass@địa_chỉ_bộ_nhớ

nên mới xuất hiện:

Movie@3a1b2c3d
Vì sao frontend không parse được?

Frontend cần dữ liệu dạng JSON hợp lệ như:

[
{
"movieId": "M001",
"title": "Inception",
"genre": "Sci-Fi",
"rating": 8.8
}
]

Nhưng server lại trả về chuỗi text thông thường:

[Movie@3a1b2c3d]

=> Không đúng định dạng JSON nên client không parse được.

Cách đúng trong Spring Boot

Với @RestController, chỉ cần:

return movies;

Spring Boot sẽ tự dùng Jackson để convert object Java → JSON.