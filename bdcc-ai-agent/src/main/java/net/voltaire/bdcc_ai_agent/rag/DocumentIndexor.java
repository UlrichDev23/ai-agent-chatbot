package net.voltaire.bdcc_ai_agent.rag;

import org.springframework.ai.document.Document;
import org.springframework.ai.embedding.EmbeddingModel;
import org.springframework.ai.reader.pdf.PagePdfDocumentReader;
import org.springframework.ai.transformer.splitter.TextSplitter;
import org.springframework.ai.transformer.splitter.TokenTextSplitter;
import org.springframework.ai.vectorstore.SimpleVectorStore;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.nio.file.Path;
import java.util.List;

@Component
public class DocumentIndexor {
    @Value("classpath:/pdfs/cv.pdf")
    private Resource pdfResource;
    @Value("store.json")
    private String fileStore;
    private SimpleVectorStore vectorStore;

    public DocumentIndexor(SimpleVectorStore vectorStore) {
        this.vectorStore = vectorStore;
    }


    public void getVectorStore(MultipartFile pdfFile){

        Path path = Path.of("src","main","resources","store");
        File file = new File(path.toFile(),fileStore);

        if(file.exists()){
            vectorStore.load(file);
        }
            PagePdfDocumentReader pagePdfDocumentReader = new PagePdfDocumentReader(pdfFile.getResource());
            List<Document> documents = pagePdfDocumentReader.get();
            TextSplitter textSplitter = new TokenTextSplitter();
            List<Document> chunks = textSplitter.apply(documents);
            vectorStore.add(chunks);
            vectorStore.save(file);




    }


}
