package com.example.skyscanner.repository;

import com.example.skyscanner.domain.Sky;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;

public interface SkyRepository extends JpaRepository<Sky, Long> {

    Page<Sky> findByTitleContainingOrContentContaining(String title, String content, Pageable pageable);
    Page<Sky> findAllByOrderByIdDesc(Pageable pageable);
}
