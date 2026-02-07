package net.voltaire.bdcc_ai_agent.Controllers;

import net.voltaire.bdcc_ai_agent.agents.AIAgent;
import net.voltaire.bdcc_ai_agent.rag.DocumentIndexor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import reactor.core.publisher.Flux;

@RestController
@CrossOrigin("*")
public class AgentController {
    private AIAgent aiAgent;
    private DocumentIndexor indexor;

    public AgentController(AIAgent aiAgent, DocumentIndexor indexor) {
        this.aiAgent = aiAgent;
        this.indexor = indexor;
    }

    @GetMapping(value = "/askAgent", produces = MediaType.TEXT_PLAIN_VALUE)
    public Flux<String> askAgent(@RequestParam(defaultValue = "hello") String query){
        return aiAgent.onQuery(query);
    }

    @PostMapping(value = "/loadFile", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public void loadFile(@RequestParam("file") MultipartFile file){
        indexor.getVectorStore(file);
    }
}
