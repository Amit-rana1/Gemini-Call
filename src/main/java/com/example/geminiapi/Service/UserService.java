package com.example.geminiapi.Service;

import com.example.geminiapi.Model.UserModel;
import com.example.geminiapi.Repository.UserRepo;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepo repository;
    private final GeminiClient geminiClient;

    public UserService(UserRepo repository, GeminiClient geminiClient) {
        this.repository = repository;
        this.geminiClient = geminiClient;
    }

    public UserModel addRequest(UserModel user) {

        String prompt = user.getRequest(); // or whatever field has user input
        String response = geminiClient.getResponseFromGemini(prompt);

        user.setResponse(response);
        return repository.save(user);
    }
}

