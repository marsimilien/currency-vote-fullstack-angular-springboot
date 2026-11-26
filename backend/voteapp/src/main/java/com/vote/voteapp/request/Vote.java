package com.vote.voteapp.request;

import lombok.Data;

@Data
public class Vote {
    private Long pollId;
    private int optionIndex;
}
