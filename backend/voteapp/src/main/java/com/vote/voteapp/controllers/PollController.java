package com.vote.voteapp.controllers;


import com.vote.voteapp.model.Poll;
import com.vote.voteapp.request.Vote;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.vote.voteapp.services.PollService;

import java.util.List;

@RestController
@RequestMapping("/api/polls")
@CrossOrigin(origins = "http://localhost:4200/")
public class PollController {
    private final PollService pollService;

    public PollController(PollService pollService) {
        this.pollService = pollService;
    }

    @PostMapping
    public Poll createPoll(@RequestBody Poll poll) {
        return pollService.createPoll(poll);
    }

    @GetMapping
    public List<Poll> getAllPolls() {
        return pollService.gettAllPolls();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Poll> getPolls(@PathVariable Long id) {
        return pollService.getPollById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/vote")
    public void vote(@RequestBody Vote vote) {
        pollService.vote(vote.getPollId(), vote.getOptionIndex());
    }


    @PostMapping("/currency")
    public Long currencyAmount(@RequestBody Long currencyAmount) {
        return pollService.addCurrencyAmount(currencyAmount);
    }
}

