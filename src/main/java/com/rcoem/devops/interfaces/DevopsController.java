package com.rcoem.devops.interfaces;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.Random;
@RestController
@RequestMapping("/devops")
public class DevopsController {

    @Value("${source.path}")
    private String path;

    @GetMapping("/env-path")
    public String getPath(){
        if ((path.equals("dev")) || (path.equals("qa")))
        {
            Random random = new Random();
            return (random.nextInt(1000))+"";
        } else if (path.equals("prod")) {
            return "Invoke in prod";
        }
        return path;
    }
    @GetMapping("/health")
    ResponseEntity<String> getHealth() {
        return ResponseEntity.ok("Online1");
    }


}
