package com.builder;

import java.time.LocalDateTime;

public class Lead {

    private final String client;
    private final String origin;
    private final LocalDateTime originDate;
    private final int score;

    Lead(LeadBuilder builder) {
        this.client = builder.client;
        this.origin = builder.origin;
        this.originDate = builder.originDate;
        this.score = builder.score;
    }

    public String getClient() {
        return client;
    }

    public String getOrigin() {
        return origin;
    }

    public LocalDateTime getOriginDate() {
        return originDate;
    }

    public int getScore() {
        return score;
    }
}
