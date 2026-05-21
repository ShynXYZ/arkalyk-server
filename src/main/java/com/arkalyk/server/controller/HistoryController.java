package com.arkalyk.server.controller;

import com.arkalyk.server.dto.ApiResponse;
import com.arkalyk.server.model.History;
import com.arkalyk.server.repository.HistoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/history")
@RequiredArgsConstructor
public class HistoryController {

    private final HistoryRepository historyRepository;

    @GetMapping
    public ResponseEntity<ApiResponse<List<History>>> getHistory() {
        return ResponseEntity.ok(ApiResponse.ok(historyRepository.findAll()));
    }
}
