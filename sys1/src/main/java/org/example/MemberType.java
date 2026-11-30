package org.example;

public enum MemberType {
    REGULAR(5, 14),
    STUDENT(10, 21);

    private final int bookingAmount;
    private final int loanPeriod;

    private MemberType(int bookingAmount, int loanPeriod) {

        this.bookingAmount = bookingAmount;
        this.loanPeriod = loanPeriod;
    }

    public int getBookingAmount() {
        return this.bookingAmount;
    }

    public int getLoanPeriod() {
        return this.loanPeriod;
    }




}
