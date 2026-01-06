package com.example.msauth.service;

import com.example.msauth.entity.AuthEntity;
import com.example.msauth.repository.AuthRepository;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.apache.catalina.User;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
@RequiredArgsConstructor
public class AuthService {
     Map<String, LocalDateTime> tokenMap=new ConcurrentHashMap<>();
     private final AuthRepository authRepository;

     public String login(String login, String password){
         AuthEntity authEntity=authRepository.findByUsername(login);

         if (!authEntity.getPassword().equals(password)) {
             throw new RuntimeException("Invalid password");
         }

         String hash=generateHash(login,password);
         tokenMap.put(hash,LocalDateTime.now().plusMinutes(5));
         return hash;
     }


    private String generateHash(String login, String password) {
         return login + "-" + password + "-" + System.currentTimeMillis();
    }

    public boolean check(String key){
         return tokenMap.containsKey(key);
    }


    @Scheduled(fixedRate = 300000)
    public void cleanValue(){
         tokenMap.entrySet().removeIf(entry->entry
                 .getValue().isBefore(LocalDateTime.now()));
    }

}
