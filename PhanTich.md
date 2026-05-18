# Phân Tích: @PathVariable vs @RequestParam

## So sánh nhanh

| Tiêu chí  | @PathVariable               | @RequestParam                       |
| --------- | --------------------------- | ----------------------------------- |
| Vị trí    | Trong path: `/movies/{id}`  | Sau dấu `?`: `/movies?genre=Sci-Fi` |
| Mục đích  | Định danh tài nguyên cụ thể | Lọc / tìm kiếm trên tập hợp         |
| Bắt buộc? | Luôn bắt buộc (thiếu → 404) | Có thể optional                     |

## Áp dụng vào bài

| Tình huống                            | Annotation      | Lý do                                                 |
| ------------------------------------- | --------------- | ----------------------------------------------------- |
| A – `GET /api/v1/movies/M001`         | `@PathVariable` | M001 là **ID duy nhất** của phim, là một phần của URI |
| B – `GET /api/v1/movies?genre=Sci-Fi` | `@RequestParam` | genre là **bộ lọc** trên danh sách phim               |

## Tại sao không hoán đổi?

- Dùng `@RequestParam` cho ID (`/movies?movieId=M001`) → tài nguyên không có URI riêng, vi phạm REST.
- Dùng `@PathVariable` cho genre (`/movies/Sci-Fi`) → nhầm lẫn với ID, không mở rộng được khi cần nhiều filter.

## Kết luận

- **Định danh** → `@PathVariable` (path segment)
- **Lọc/tìm kiếm** → `@RequestParam` (query string)
