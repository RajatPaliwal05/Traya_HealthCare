package com.traya.onboarding.dbfw;

import com.traya.onboarding.connector.MongoConnector;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.stereotype.Component;

@Component
public class MongoDB {
    private final MongoTemplate mongoTemplate;

    @Autowired
    public MongoDB(MongoConnector mongoConnector) {
        this.mongoTemplate = mongoConnector.mongoTemplate();
    }

    // TODO: Implement MongoDB operations (e.g., insert, find, update, delete) using mongoTemplate
}
