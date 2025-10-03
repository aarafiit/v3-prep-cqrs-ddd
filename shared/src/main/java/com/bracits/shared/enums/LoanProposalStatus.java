package com.bracits.shared.enums;

public enum LoanProposalStatus {
    PENDING(1, "Pending"),
    REJECTED(2, "Rejected"),
    APPROVED(3, "Approved"),
    DISBURSED(4, "Disbursed");

    private int id;
    private String type;

    LoanProposalStatus(int id, String type) {
        this.id = id;
        this.type = type;
    }

    public int getId() {
        return id;
    }

    public String getType() {
        return type;
    }
}
