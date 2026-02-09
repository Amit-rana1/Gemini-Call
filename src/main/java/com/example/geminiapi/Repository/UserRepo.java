package com.example.geminiapi.Repository;

import com.example.geminiapi.Model.UserModel;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface UserRepo extends MongoRepository<UserModel,String> {
}
