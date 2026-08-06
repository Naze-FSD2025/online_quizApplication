package com.guvi.onlinequiz.controller;

import com.guvi.onlinequiz.dto.OptionRequest;
import com.guvi.onlinequiz.dto.OptionUpdateRequest;
import com.guvi.onlinequiz.entity.Option;
import com.guvi.onlinequiz.service.OptionService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/options")
public class OptionController {

    private final OptionService optionService;

    public OptionController(
            OptionService optionService) {

        this.optionService = optionService;
    }

    @PostMapping
    public Option addOption(
            @RequestBody OptionRequest request) {

        return optionService.addOption(request);
    }

    @DeleteMapping("/{id}")
    public void deleteOption(
            @PathVariable Long id) {

        optionService.deleteOption(id);
    }

    @PutMapping("/{id}")
    public Option updateOption(

            @PathVariable Long id,

            @RequestBody
            OptionUpdateRequest request) {

        return optionService
                .updateOption(
                        id,
                        request);
    }



}