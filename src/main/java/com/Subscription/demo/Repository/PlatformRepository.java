package com.Subscription.demo.Repository;

import com.Subscription.demo.Models.Platform;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PlatformRepository extends JpaRepository<Platform, Long> {
    // You can add custom queries here if needed, e.g.:
    // Optional<Platform> findByName(String name);
}
