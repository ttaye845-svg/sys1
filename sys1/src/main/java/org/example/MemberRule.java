package org.example;

import java.util.List;

import static org.example.BookRule.checkInteger;

public class MemberRule {

    public boolean ismemberIdOk(Member member) {
        try {
            int count = 0;
            List<String> separatedMemberId = new java.util.ArrayList<>(List.of(member.memberID().split("")));
            String FirstStringOfMemberId = separatedMemberId.removeFirst();
            System.out.println(FirstStringOfMemberId);
            System.out.println(separatedMemberId);
            for (String MemberId : separatedMemberId) {
                if (checkInteger(MemberId)) {
                    count++;
                }
            }

            return count == 4 && "M".equals(FirstStringOfMemberId);

        } catch (IllegalArgumentException | NullPointerException e) {
            System.out.println("むり");
            return false;
        }
    }

    public boolean isNameOk(Member member) {
        return !member.name().isEmpty();
    }

    public boolean isMemberTypeOk(Member member) {
        return member.memberType() != null;
    }
}
