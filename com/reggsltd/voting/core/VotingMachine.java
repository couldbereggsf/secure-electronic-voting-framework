package com.reggsltd.voting.core;//import com.reggsltd.voting.models.Candidate;

/**
 * A type-safe voting machine.
 * The bound <T extends Candidate> ensures that no one can vot for a String, Integer, or invalid object.
 */
public class VotingMachine<T extends Candidate> {
    private final String location;
    private int totalVotesCast;
    private final T registeredCandidate;      //The candidate assigned to this specific machine slot.

    public VotingMachine(String location, T registeredCandidate) {
        this.location = location;
        this.registeredCandidate = registeredCandidate;
        this.totalVotesCast = 0;
    }

    //Encapsulated write operation
    public Void castVote(){
        this.totalVotesCast++;
        System.out.println("Vote cast successfully at " + location + " terminal");
        return null;
    }

    //Encapsualted read operations
    public int getTotalVotesCast() {
        return totalVotesCast;
    }

    public T  getRegisteredCandidate() {
        return registeredCandidate;
    }
}
