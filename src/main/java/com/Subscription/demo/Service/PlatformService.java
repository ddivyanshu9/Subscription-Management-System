package com.Subscription.demo.Service;



import com.Subscription.demo.Models.Platform;
import com.Subscription.demo.Repository.PlatformRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PlatformService {

    @Autowired
    private PlatformRepository platformRepository;

    public List<Platform> getAllPlatforms() {
        return platformRepository.findAll();
    }

    public Optional<Platform> getPlatformById(Long id) {
        return platformRepository.findById(id);
    }

    public Platform createPlatform(Platform platform) {
        return platformRepository.save(platform);
    }

    public Platform updatePlatform(Long id, Platform details) {
        return platformRepository.findById(id).map(existing -> {
            existing.setName(details.getName());
            existing.setLogoUrl(details.getLogoUrl());
            existing.setCategory(details.getCategory());
            return platformRepository.save(existing);
        }).orElseThrow(() -> new RuntimeException("Platform not found"));
    }

    public void deletePlatform(Long id) {
        platformRepository.deleteById(id);
    }
}