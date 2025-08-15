package ma.enset.project_ai_bdcc.controllers;

import ma.enset.project_ai_bdcc.outputs.CinModel;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
@RestController
public class MultiModalController {
    private ChatClient chatClient;

    @Value("classpath:/images/cin.jpg")
    private Resource image;


    public MultiModalController(ChatClient.Builder chatClient) {
        this.chatClient = chatClient.build();

    }
    @GetMapping("/describe")
    public CinModel describeImage() {
        return chatClient.prompt()
                .system("Donne une description de l'image fournie")
                .user(U->
                        U.text("Décrire cette image")
                                .media(MediaType.IMAGE_JPEG, image)
                )
                .call()
                .entity(CinModel.class);

    }

}

