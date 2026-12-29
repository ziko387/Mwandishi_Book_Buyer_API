package com.example.mwandishi_book_buyer.GenerateRegistration;

import com.example.mwandishi_book_buyer.Choice.Roles;
import com.nimbusds.oauth2.sdk.Role;

import java.time.Year;
import java.util.UUID;

public class GenerateRegistration {
    public static  String generate (Roles roles){
        String prefix= switch (roles){
            case Reader -> "RED";
            case Publisher -> "PUB";
            case Reviewer -> "REV";
        };
        String year =String.valueOf(Year.now().getValue());
        String randomReg = UUID.randomUUID()
                .toString()
                .substring(0,30)
                .toUpperCase();
        return prefix + "-" + year +"-" +randomReg;


    }
}
