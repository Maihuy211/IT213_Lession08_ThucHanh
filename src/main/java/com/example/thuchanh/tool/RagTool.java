package com.example.thuchanh.tool;

import com.example.thuchanh.service.RAGService;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Description;
import org.springframework.stereotype.Service;

@Service
public class RagTool {
    @Autowired
    private RAGService ragService;


    @Tool
    @Description("Dùng Tool này để truy xuất thông tin về cửa hàng")
    public String handleSearch(String keyword){
        return ragService.searchDocument(keyword);
    }

}