package net.voltaire.bdcc_ai_agent.tools;

import org.springframework.ai.document.Document;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.ai.vectorstore.SearchRequest;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class AgentTools {
    private VectorStore vectorStore;

    public AgentTools(VectorStore vectorStore) {
        this.vectorStore = vectorStore;
    }

    @Tool(description = "Get info about an employee")
    public EmployeeInfo getEmployeeInfo(@ToolParam(description = "Employee Name") String employeeName){
        return new EmployeeInfo(employeeName, 13000, 5);
    }
    @Tool(description = "Chercher des informations concernant le CV d'une personne")
    public List<String> getContext(String query){
        List<Document> documents = vectorStore.similaritySearch(SearchRequest.builder()
                .query(query)
                .topK(4)
                .build());
        return documents.stream().map(Document::getText).collect(Collectors.toList());
    }

    public record EmployeeInfo (String employeeName, double salary, int seniority){}
}
