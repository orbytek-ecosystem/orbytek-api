package com.github.tluccas.orbytek_api.identity.user;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
@RequestMapping("/user/me")
public class MeController {
 
    @GetMapping("/me")
    public String getMe() {
        return new String();
    }
    
}
