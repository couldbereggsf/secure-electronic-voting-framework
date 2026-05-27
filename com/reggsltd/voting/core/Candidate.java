package com.reggsltd.voting.core;

public abstract class Candidate implements Auditable {
    private final String name;
    private final String partyOrAffiliation;
    private final String auitId;

    public Candidate(String name, String partyOrAffiliation){
        this.name = name;
        this.partyOrAffiliation = partyOrAffiliation;
        this.auditId = UUID.randomUUID().toString();
    }

    public String getName(){ return name;}
    public String getPartyOrAffiliation(){return partyOrAffiliation;}


    @Override
    public String generateAuditId() {
        return this.auditId;
    }

}
