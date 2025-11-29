package com.example.skyscanner.service;

import com.example.skyscanner.domain.Sky;
import com.example.skyscanner.dto.SkyRequest;
import com.example.skyscanner.dto.SkyResponse;
import com.example.skyscanner.repository.SkyRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class SkyService {

    private final SkyRepository skyRepository;

    @Transactional
    public Long write(SkyRequest request){
        Sky sky = new Sky();
        sky.setTitle(request.title());
        sky.setContent(request.content());
        sky.setAuthor(request.author());
        return skyRepository.save(sky).getId();
    }

    public SkyResponse findById(Long id){
        Sky sky = skyRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("없는 글"));
        sky.setViewCount(sky.getViewCount() + 1);
        return SkyResponse.from(sky);
    }

    public Page<SkyResponse> findAll(Pageable pageable){
        return skyRepository.findAllByOrderByIdDesc(pageable)
                .map(SkyResponse::from);
    }

    @Transactional
    public void update(Long id, SkyRequest request){
        Sky sky = skyRepository.findById(id).orElseThrow();
        sky.setTitle(request.title());
        sky.setContent(request.content());
    }

    @Transactional
    public void delete(Long id){
        skyRepository.deleteById(id);
    }

    public Page<SkyResponse> search(String keyword, Pageable pageable){
        return skyRepository.findByTitleContainingOrContentContaining(keyword, keyword, pageable)
                .map(SkyResponse::from);
    }
}
