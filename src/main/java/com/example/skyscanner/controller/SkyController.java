package com.example.skyscanner.controller;

import com.example.skyscanner.dto.SkyRequest;
import com.example.skyscanner.dto.SkyResponse;
import com.example.skyscanner.service.SkyService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/sky")
public class SkyController {

    private final SkyService skyService;

    @PostMapping
    public ResponseEntity<Long> write(@RequestBody SkyRequest request){
        return ResponseEntity.ok(skyService.write(request));
    }

    @GetMapping("/{id}")
    public ResponseEntity<SkyResponse> detail(@PathVariable Long id){
        return ResponseEntity.ok(skyService.findById(id));
    }

    @GetMapping
    public ResponseEntity<Page<SkyResponse>> list(
            @PageableDefault(size=10, sort = "id", direction = Sort.Direction.DESC) Pageable pageable
    ){
        return ResponseEntity.ok(skyService.findAll(pageable));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Void> update(@PathVariable Long id, @RequestBody SkyRequest request){
        skyService.update(id, request);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id){
        skyService.delete(id);
        return ResponseEntity.ok().build();
    }
}
