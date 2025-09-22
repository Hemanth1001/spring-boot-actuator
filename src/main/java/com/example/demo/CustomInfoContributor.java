package com.example.demo;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.actuate.info.Info.Builder;
import org.springframework.boot.actuate.info.InfoContributor;
import org.springframework.boot.info.GitProperties;
import org.springframework.stereotype.Component;

@Component
public class CustomInfoContributor implements InfoContributor {

    private final GitProperties gitProperties;

    public CustomInfoContributor(@Autowired(required = false)GitProperties gitProperties) {
        this.gitProperties = gitProperties;
    }

    @Override
    public void contribute(Builder builder) {
        // Add app info
        builder.withDetail("app", Map.of(
                "name", "Spring Pro App",
                "version", "2.0.2",
                "description", "My sample Spring Boot project with Actuator"
        ));

        // Add Git info if available
        if (gitProperties != null) {
            builder.withDetail("git", Map.of(
                    "branch", gitProperties.getBranch(),
                    "commit", gitProperties.getShortCommitId(),
                    "buildTime", gitProperties.getCommitTime()
            ));
        }
    }
}
