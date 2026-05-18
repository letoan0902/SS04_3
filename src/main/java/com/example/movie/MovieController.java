package com.example.movie;

import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * ====================================================================
 * PHẦN 1 – LÝ THUYẾT: So sánh @PathVariable và @RequestParam
 * ====================================================================
 *
 * ┌────────────────┬──────────────────────────────────┬──────────────────────────────────┐
 * │  Tiêu chí      │  @PathVariable                   │  @RequestParam                   │
 * ├────────────────┼──────────────────────────────────┼──────────────────────────────────┤
 * │ Vị trí trên URL│ Nằm trong path segment           │ Nằm sau dấu "?" (query string)  │
 * │                │ VD: /api/v1/movies/{movieId}      │ VD: /api/v1/movies?genre=Sci-Fi  │
 * ├────────────────┼──────────────────────────────────┼──────────────────────────────────┤
 * │ Mục đích       │ Định danh (identify) một tài     │ Lọc, tìm kiếm, phân trang trên  │
 * │                │ nguyên cụ thể, duy nhất          │ một tập hợp tài nguyên           │
 * ├────────────────┼──────────────────────────────────┼──────────────────────────────────┤
 * │ Ví dụ thực tế  │ GET /api/v1/movies/M001          │ GET /api/v1/movies?genre=Sci-Fi  │
 * │                │ → Lấy phim có ID = M001          │ → Lọc danh sách phim Sci-Fi     │
 * └────────────────┴──────────────────────────────────┴──────────────────────────────────┘
 *
 * ► Tại sao dùng @PathVariable cho định danh tài nguyên?
 *   - Theo chuẩn REST, mỗi tài nguyên có một URI duy nhất (unique identifier).
 *     /movies/M001 nghĩa là "tài nguyên phim có ID là M001" — nó là một phần
 *     không thể thiếu của đường dẫn, bỏ đi thì URL không còn ý nghĩa.
 *
 * ► Tại sao dùng @RequestParam cho lọc/tìm kiếm?
 *   - Query parameter là tùy chọn (optional), dùng để thu hẹp kết quả trên
 *     một collection. /movies?genre=Sci-Fi nghĩa là "trong tập hợp movies,
 *     lọc ra những phim có genre = Sci-Fi". Bỏ query param đi, URL /movies
 *     vẫn hợp lệ (trả về toàn bộ phim).
 *
 * ► Tại sao không thể hoán đổi cho nhau?
 *   - Nếu dùng @RequestParam cho ID: GET /api/v1/movies?movieId=M001
 *     → Vi phạm REST vì tài nguyên không có URI riêng, khó cache, khó bookmark.
 *   - Nếu dùng @PathVariable cho genre: GET /api/v1/movies/Sci-Fi
 *     → Gây nhầm lẫn với việc truy cập phim có ID = "Sci-Fi",
 *       không thể kết hợp nhiều tiêu chí lọc (genre + year + rating...).
 *
 * ► Thiết kế URL chuẩn RESTful:
 *   - Định danh tài nguyên → Path Variable:  GET /api/v1/movies/{id}
 *   - Lọc/tìm kiếm collection → Query Param: GET /api/v1/movies?genre=xxx
 * ====================================================================
 */

/**
 * PHẦN 2 – THỰC THI: MovieController
 */
@RestController
@RequestMapping("/api/v1/movies")
public class MovieController {

    private final MovieService movieService;

    public MovieController(MovieService movieService) {
        this.movieService = movieService;
    }

    /**
     * Tình huống A — Xem chi tiết phim theo ID
     * Sử dụng: @PathVariable
     * Lý do: movieId là định danh duy nhất của tài nguyên, nằm trong path segment.
     *
     * Request: GET /api/v1/movies/M001
     * Response: Thông tin chi tiết phim có movieId = M001
     */
    @GetMapping("/{movieId}")
    public Movie getMovieById(@PathVariable String movieId) {
        return movieService.findById(movieId);
    }

    /**
     * Tình huống B — Lọc danh sách phim theo thể loại
     * Sử dụng: @RequestParam
     * Lý do: genre là tiêu chí lọc (filter) trên collection, nằm trong query
     * string.
     *
     * Request: GET /api/v1/movies?genre=Sci-Fi
     * Response: Danh sách tất cả phim thuộc thể loại Sci-Fi
     */
    @GetMapping
    public List<Movie> getMoviesByGenre(@RequestParam String genre) {
        return movieService.findByGenre(genre);
    }
}
