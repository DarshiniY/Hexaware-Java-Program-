package com.insurance;

public class Claim {

    int claimId;

    Claim left;
    Claim right;

    public Claim(int claimId) {
        this.claimId = claimId;
        left = null;
        right = null;
    }
}