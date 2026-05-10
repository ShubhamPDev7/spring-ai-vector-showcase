package com.shubham.vibematcher;

import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import org.springframework.ai.document.Document;
import java.util.List;
import java.util.Map;


@Component
public class VibeDataLoader implements CommandLineRunner {

    private final VectorStore vectorStore;

    public VibeDataLoader(VectorStore vectorStore) {
        this.vectorStore = vectorStore;
    }


    @Override
    public void run(String... args) throws Exception {
        System.out.println("Starting song ingestion...");

        List<Document> songs = List.of(
                new Document("When you try your best, but you don't succeed... Lights will guide you home.",
                        Map.of("title", "Fix You", "genre", "Rock")),

                new Document("I'm walking on sunshine, whoa! And don't it feel good!",
                        Map.of("title", "Walking on Sunshine", "genre", "Pop")),

                new Document("Wake me up when September ends. Here comes the rain again.",
                        Map.of("title", "Wake Me Up When September Ends", "genre", "Rock")),

                new Document("Just a small town girl, livin' in a lonely world...",
                        Map.of("title", "Don't Stop Believin'", "genre", "Rock")),

                new Document("I will survive! Oh, as long as I know how to love...",
                        Map.of("title", "I Will Survive", "genre", "Disco")),

                new Document("It's a beautiful day. Sky falls, you feel like it's a beautiful day.",
                        Map.of("title", "Beautiful Day", "genre", "Rock")),

                new Document("Hello darkness, my old friend. I've come to talk with you again.",
                        Map.of("title", "The Sound of Silence", "genre", "Folk")),

                new Document("Because I'm happy! Clap along if you feel like a room without a roof.",
                        Map.of("title", "Happy", "genre", "Pop")),

                new Document("I push my fingers into my eyes, it's the only thing that slowly stops the ache.",
                        Map.of("title", "Duality", "genre", "Metal")),

                new Document("Nobody said it was easy. It's such a shame for us to part.",
                        Map.of("title", "The Scientist", "genre", "Rock"))
        );

        vectorStore.add(songs);

        System.out.println("Finished ingesting songs!");
    }
}
