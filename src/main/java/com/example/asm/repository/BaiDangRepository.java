package com.example.asm.repository;

import com.example.asm.model.BaiDang;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface BaiDangRepository extends JpaRepository<BaiDang, Integer> {
    // Lọc bài đăng theo ID danh mục
    List<BaiDang> findByDanhMuc_Id(Long danhMucId);

    @Query("""
                SELECT b FROM BaiDang b
                WHERE (:keyword IS NULL OR b.tieuDe LIKE %:keyword%)
                  AND (:minPrice IS NULL OR b.gia >= :minPrice)
                  AND (:maxPrice IS NULL OR b.gia <= :maxPrice)
                  AND (:categoryId IS NULL OR b.danhMuc.id = :categoryId)
            """)
    Page<BaiDang> filterPosts(@Param("keyword") String keyword,
                              @Param("minPrice") Integer minPrice,
                              @Param("maxPrice") Integer maxPrice,
                              @Param("categoryId") Long categoryId,
                              Pageable pageable);

}
