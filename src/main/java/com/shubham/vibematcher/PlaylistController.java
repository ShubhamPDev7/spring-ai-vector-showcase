package com.shubham.vibematcher;

import org.springframework.ai.document.Document;
import org.springframework.ai.vectorstore.SearchRequest;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class PlaylistController {

    private final VectorStore vectorStore;

    public PlaylistController(VectorStore vectorStore) {
        this.vectorStore = vectorStore;
    }

    @GetMapping("/match-vibe")
    public List<String> matchVibe(@RequestParam String feeling) {

        SearchRequest searchRequest = SearchRequest.builder()
                .query(feeling)
                .topK(2)
                .build();

        List<Document> results = vectorStore.similaritySearch(searchRequest);

        return results.stream()
                .map(doc -> (String) doc.getMetadata().get("title"))
                .toList();
    }
}
