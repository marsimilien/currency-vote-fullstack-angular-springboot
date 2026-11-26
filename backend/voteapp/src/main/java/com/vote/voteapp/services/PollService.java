package com.vote.voteapp.services;

import com.vote.voteapp.model.OptionVote;
import com.vote.voteapp.model.Poll;
import org.springframework.stereotype.Service;
import com.vote.voteapp.repositories.PollRepository;

import java.util.List;
import java.util.Optional;

@Service
public class PollService {

    private final PollRepository pollRepository;

    public PollService(PollRepository pollRepository) {
        this.pollRepository = pollRepository;
    }

    public Poll createPoll(Poll poll) {
        return pollRepository.save(poll);
    }

    public List<Poll> gettAllPolls() {
        return pollRepository.findAll();
    }

    public Optional<Poll> getPollById(Long id) {
        return pollRepository.findById(id);
    }

    public void vote(Long pollId, int optionIndex) {
        Poll poll = pollRepository.findById(pollId).orElseThrow(() -> new RuntimeException("error"));

        List<OptionVote> options = poll.getOptions();
    }

    public Long addCurrencyAmount(Long currencyAmount) {
        Poll poll = pollRepository.findById(currencyAmount)
                .orElseThrow(() -> new RuntimeException("Poll not found"));

        poll.setCurrencyAmount(currencyAmount);
        pollRepository.save(poll);
        return currencyAmount;
    }
}

