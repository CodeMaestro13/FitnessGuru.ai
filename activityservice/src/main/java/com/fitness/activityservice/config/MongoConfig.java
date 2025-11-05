package com.fitness.activityservice.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.data.mongodb.config.EnableMongoAuditing;

// this is the configuration of mongodb
// problem of created date and updated date is solved with this
@Configuration
@EnableMongoAuditing
public class MongoConfig {

}
