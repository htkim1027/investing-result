package com.example.skyscanner.controller;

import com.example.skyscanner.dto.SkyResponse;
import com.example.skyscanner.service.SkyService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequiredArgsConstructor
@RequestMapping("/sky")
public class SkyViewController {

    private final SkyService skyService;

    @GetMapping({"","/"})
    public String list(@RequestParam(defaultValue = "") String keyword,
                       @PageableDefault(size=10, sort = "id", direction = Sort.Direction.DESC)Pageable pageable,
                       Model model){
        Page<SkyResponse> page = keyword.isBlank() ?
                skyService.findAll(pageable) :
                skyService.search(keyword, pageable);
        model.addAttribute("page", page);
        return "sky/list";
    }

    @GetMapping("/new")
    public String writeForm(){
        return "sky/form";
    }

    @GetMapping("/{id:\\d+}")
    public String detail(@PathVariable Long id, Model model){
        model.addAttribute("sky", skyService.findById(id));
        return "sky/detail";
    }

    @GetMapping("/{id:\\d+}/edit")
    public String editForm(@PathVariable Long id, Model model){
        model.addAttribute("sky", skyService.findById(id));
        return "sky/form";
    }
}
