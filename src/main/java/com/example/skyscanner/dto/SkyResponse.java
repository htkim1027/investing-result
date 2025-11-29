package com.example.skyscanner.dto;

import com.example.skyscanner.domain.Sky;

import java.time.LocalDateTime;

public record SkyResponse(
        Long id,
        String title,
        String content,
        String author,
        int viewCount,
        LocalDateTime createdAt,
        LocalDateTime modifiedAt) {

        public static SkyResponse from(Sky sky){
            return new SkyResponse(
                    sky.getId(), sky.getTitle(), sky.getContent(),
                    sky.getAuthor(), sky.getViewCount(),
                    sky.getCreatedAt(), sky.getModifiedAt()
            );
        }
}
