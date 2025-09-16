package com.example.Olet.utils;


import java.math.BigInteger;
import java.util.UUID;

public final class Utils {
    private Utils(){}

    public static String generateTransactionId(){
        return UUID.randomUUID().toString();
    }

    public static boolean isBalanceEnough(BigInteger balance,BigInteger amount){
        return balance!=null && amount!=null && balance.compareTo(amount)==0;
    }

    public static BigInteger calculateDiscount(BigInteger percentage, BigInteger amount, BigInteger maxDiscount) {
        BigInteger discount = amount.multiply(percentage).divide(BigInteger.valueOf(100));
        return (maxDiscount != null && discount.compareTo(maxDiscount) > 0)
                ? maxDiscount
                : discount;
    }
}

