package com.vote.voteapp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = {"com.vote.voteapp", "com/vote/voteapp/controllers", "com/vote/voteapp/services"})

public class VoteappApplication {

    public static void main(String[] args) {
        SpringApplication.run(VoteappApplication.class, args);
    }

}
