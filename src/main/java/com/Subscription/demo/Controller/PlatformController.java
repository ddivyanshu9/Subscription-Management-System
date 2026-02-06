package com.Subscription.demo.Controller;

import com.Subscription.demo.Models.Platform;
import com.Subscription.demo.Service.PlatformService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/platforms")
public class PlatformController {

    @Autowired
    private PlatformService platformService;

    @GetMapping
    public List<Platform> getAllPlatforms() {
        return platformService.getAllPlatforms();
    }

    @PostMapping
    public Platform createPlatform(@RequestBody Platform platform) {
        return platformService.createPlatform(platform);
    }

    @PutMapping("/{id}")
    public Platform updatePlatform(@PathVariable Long id, @RequestBody Platform platform) {
        return platformService.updatePlatform(id, platform);
    }

    @DeleteMapping("/{id}")
    public void deletePlatform(@PathVariable Long id) {
        platformService.deletePlatform(id);
    }
}