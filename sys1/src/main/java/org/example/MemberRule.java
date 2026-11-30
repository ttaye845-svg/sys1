package org.example;

import java.util.List;
import java.util.NoSuchElementException;

import static org.example.BookRule.checkInteger;

public class MemberRule {

    public boolean ismemberIdOk(Member member) {
        try {
            int count = 0;
            List<String> separatedMemberId = new java.util.ArrayList<>(List.of(member.memberID().split("")));
            String FirstStringOfMemberId = separatedMemberId.removeFirst();
            for (String MemberId : separatedMemberId) {
                if (checkInteger(MemberId)) {
                    count++;
                }
            }

            return count == 4 && "M".equals(FirstStringOfMemberId);

        } catch (IllegalArgumentException | NullPointerException e) {
            System.out.println("むり");
            return false;
        } catch (NoSuchElementException e) {
            return false;
        }
    }

    public boolean isNameOk(Member member) {
        try {
            return !member.name().isEmpty();
        } catch (IllegalArgumentException | NullPointerException e) {
            System.out.println("むり");
            return false;
        }
    }

    public boolean isMemberTypeOk(Member member) {
        return member.memberType() != null;
    }

    public boolean isMemberOk(Member member) {
        return isMemberTypeOk(member) && ismemberIdOk(member) && isNameOk(member);
    }
}
