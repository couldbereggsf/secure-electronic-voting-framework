package com.reggsltd.voting.core;
//import com.reggsltd.voting.machine.VotingMachine;
//import com.reggsltd.voting.models.Delegate;
//import com.reggsltd.voting.utils.ElectionAuditUtils;


public class Main {
    public static void main(String[] args) {
        System.out.println("Initializing Reggs Ltd. Secure Voting Framework-------\n");


        //1. Initialize concrete candidates
        Delegate candidateOne = new Delegate ("Jack Sifuna", "Open Source Coalision", "Backend Architecture");
        Delegate candidateTwo = new Delegate ("Alvin Mugo", "Data Privacy Font", "Cybersecurity");

        //2. Initialize generic voting machines bounded to Delegate
        VotingMachine<Delegate>nairobiTerminalA = new VotingMachine<>("Nairobi Hub - Kiosk 1", candidateOne);
        VotingMachine<Delegate>nairobiTerminalB = new VotingMachine<>("Nairobi Hub - Kiosk 2", candidateTwo);

        //3. Simulate Votes interacting with the machines
        VotingMachine<Candidate> nairobiTermialA = null;
        nairobiTermialA.castVote();
        nairobiTermialA.castVote();
        nairobiTermialA.castVote();

        nairobiTerminalB.castVote();
        nairobiTerminalB.castVote();

        //4. Run the static wildcard audit utility
        ElectionAuditUtils.printMachineAudit(nairobiTerminalA);
        ElectionAuditUtils.printMachineAudit(nairobiTerminalB);


    }
}
