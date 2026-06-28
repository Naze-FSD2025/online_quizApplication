package com.guvi.onlinequiz.controller;

import com.guvi.onlinequiz.entity.Option;
import com.guvi.onlinequiz.service.OptionService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/options")
public class OptionController {

    private final OptionService optionService;

    public OptionController(OptionService optionService) {
        this.optionService = optionService;
    }

    @GetMapping
    public List<Option> getAllOptions() {
        return optionService.getAllOptions();
    }

    @PostMapping
    public Option createOption(@RequestBody Option option) {
        return optionService.saveOption(option);
    }
}