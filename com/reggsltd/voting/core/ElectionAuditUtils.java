package com.reggsltd.voting.core;
//import com.reggsltd.voting.machine.VotingMachine;
//import com.reggsltd.voting.models.Candidate;

public class ElectionAuditUtils {
    /**
     * Static Generic Method utilizing a Wildcard.
     * ? extends Candidate means this method can consume ANY votingMachine
     * as long as its generic type is a subclass of Candidate
     */

    public static void printMachineAudit(VotingMachine<? extends Candidate> machine){
        System.out.println("\n --Official Audit Report--");

        //Reading is perfectly safe thanks to the wildcard bound
        Candidate candidate=machine.getRegisteredCandidate();

        //utilizing the interface default method!
        boolean isSecure=candidate.verifyIntegrity(candidate.generateAuditId());

        if(isSecure){
            System.out.println("Candidate: " + candidate.getName());
            System.out.println("Total Valid Votes: " + machine.getTotalVotesCast());
        }else {
            System.out.println("AUDIT FAILED: Data corruption detected.");
        }
        System.out.println("-------------------------------------------\n");
    }
}
