package com.reggsltd.voting.core;

public class Delegate extends Candidate {
    private final String technicalSpeciality;

    public Delegate(String name, String partyOrAffiliation, String technicalSpeciality) {
        super(name, partyOrAffiliation);
        this.technicalSpeciality = technicalSpeciality;
    }

    public String getTechnicalSpeciality() {return technicalSpeciality;}

    @Override
    public String toString() {
        return getName() + "(" + getPartyOrAffiliation() + ")-" + getTechnicalSpeciality();
    }
}
