package com.example.msauth.controller;

import com.example.msauth.dto.AuthResponseDto;
import com.example.msauth.service.AuthService;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.NoSuchAlgorithmException;

@RestController
@Data
@RequiredArgsConstructor
@RequestMapping("/auths")
public class AuthController {
    private final AuthService authService;

    @PostMapping("/login")
    public String login(@RequestHeader String username,@RequestHeader String password){
       return authService.login(username,password);
    }

    @GetMapping("/check")
    public String check(@RequestHeader String key){
        if(authService.check(key)){
            return "successful";
        }else {
            return "failed";
        }
    }


}
