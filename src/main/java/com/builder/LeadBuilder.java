package com.builder;

import java.time.LocalDateTime;

public class LeadBuilder {

    String client;
    String origin;
    LocalDateTime originDate;
    int score;

    public LeadBuilder() {
    }

    public LeadBuilder withClient(String client) {
        this.client = client;
        return this;
    }

    public LeadBuilder withOrigin(String origin) {
        this.origin = origin;
        return this;
    }

    public LeadBuilder withOriginDate(LocalDateTime originDate) {
        this.originDate = originDate;
        return this;
    }

    public LeadBuilder withScore(int score) {
        this.score = score;
        return this;
    }

    public Lead build() {
        if (client == null || client.trim().isEmpty()) {
            throw new IllegalArgumentException("client must not be null or blank");
        }
        if (origin == null || origin.trim().isEmpty()) {
            throw new IllegalArgumentException("origin must not be null or blank");
        }
        if (originDate == null) {
            originDate = LocalDateTime.now();
        }
        return new Lead(this);
    }
}
