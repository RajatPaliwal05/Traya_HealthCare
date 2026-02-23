package com.traya.onboarding;

import com.traya.onboarding.config.ConfigProperties;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.retry.annotation.EnableRetry;
import org.springframework.scheduling.annotation.EnableAsync;

@SpringBootApplication
@EnableJpaRepositories(basePackages = "com.traya.onboarding.repository.jpa")
@EntityScan("com.traya.onboarding.entity")
@EnableConfigurationProperties(ConfigProperties.class)
@EnableAsync
@EnableRetry
public class TrayaApplication extends SpringBootServletInitializer {

	@Override
	protected SpringApplicationBuilder configure(SpringApplicationBuilder application) {
		return application.sources(TrayaApplication.class);
	}

	public static void main(String[] args) {
		SpringApplication.run(TrayaApplication.class, args);
	}

}
