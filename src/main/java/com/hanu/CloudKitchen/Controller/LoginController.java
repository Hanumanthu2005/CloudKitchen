package com.hanu.CloudKitchen.Controller;

import com.hanu.CloudKitchen.Data.ApiResponse;
import com.hanu.CloudKitchen.Data.UserData;
import com.hanu.CloudKitchen.Service.UserDataService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/login")
@CrossOrigin(origins = "http://localhost:5173")
public class LoginController {

    @Autowired
    UserDataService userDataService;

    @PostMapping("/check")
    public ResponseEntity<?> loginCheck(@RequestBody UserData data) {
        if(userDataService.loginCheck(data)) {
            System.out.println("inside login check controller");
            return ResponseEntity.ok(new ApiResponse("login Success", true));
        }
        return ResponseEntity.status(401).body(new ApiResponse("login failed", false));
    }
}
