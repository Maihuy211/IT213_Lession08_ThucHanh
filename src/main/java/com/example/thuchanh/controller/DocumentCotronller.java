package com.example.thuchanh.controller;

import com.example.thuchanh.model.dto.request.DocumentRequest;
import com.example.thuchanh.service.RAGService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("api/v1/document")
public class DocumentCotronller {

    @Autowired
    private RAGService ragService;

    @GetMapping("/search")
    public String search(@RequestParam String keyword){
        return ragService.searchDocument(keyword);
    }

    @PostMapping("/add")
    public String addDocument(@ModelAttribute DocumentRequest documentRequest){
        return ragService.loadAndSaveDocument(documentRequest.getFile());
    }
}
