package org.example;

public enum MemberType {
    REGULAR("一般"),
    STUDENT("学生");

    private final String memberType;

    private MemberType(String memberType) {
        this.memberType = memberType;
    }

    public String getMemberType() {
        return memberType;
    }




}
