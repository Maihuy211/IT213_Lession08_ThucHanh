package com.example.thuchanh.service;

import org.springframework.ai.document.Document;
import org.springframework.ai.reader.tika.TikaDocumentReader;
import org.springframework.ai.transformer.splitter.TokenTextSplitter;
import org.springframework.ai.vectorstore.SearchRequest;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class RAGService {
    @Autowired
    private VectorStore vectorStore;

    public String loadAndSaveDocument(MultipartFile file){
        try {
            Resource resource = file.getResource();
            TikaDocumentReader tikaDocumentReader = new TikaDocumentReader(resource);

            List<Document> documents = tikaDocumentReader.get();

            TokenTextSplitter tokenTextSplitter = TokenTextSplitter.builder().build();
            List<Document> chunkDocuments = tokenTextSplitter.split(documents);

            vectorStore.add(chunkDocuments);
            return "Thêm văn bản thành công vào database";
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public String searchDocument(String keyword){
        List<Document> documents = vectorStore.similaritySearch(
                SearchRequest
                        .builder()
                        .topK(3)
                        .query(keyword)
                        .build()
        );
        return documents.stream().map(document -> document.getText()).collect(Collectors.joining("\n"));
    }
}
