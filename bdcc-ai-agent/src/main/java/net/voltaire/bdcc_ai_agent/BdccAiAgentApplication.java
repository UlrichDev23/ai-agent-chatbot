package net.voltaire.bdcc_ai_agent;

import org.springframework.ai.embedding.EmbeddingModel;
import org.springframework.ai.vectorstore.SimpleVectorStore;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class BdccAiAgentApplication {

	public static void main(String[] args) {
		SpringApplication.run(BdccAiAgentApplication.class, args);

	}

	@Bean
	public SimpleVectorStore vectorStore(EmbeddingModel embeddingModel){
		SimpleVectorStore vectorStore = SimpleVectorStore.builder(embeddingModel).build();
		return vectorStore;
	}

}
