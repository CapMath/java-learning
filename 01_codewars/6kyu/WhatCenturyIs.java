public class WhatCenturyIs{
    public static String whatCentury(int year) {
        int century = year / 100;
        
        if (year % 100 != 0) {
            century += 1;
        }

        int lastTwoDigits = century % 100;
        int lastDigit = century % 10;

        if (lastTwoDigits == 11 || lastTwoDigits == 12 || lastTwoDigits == 13) {
          return century + "th";
        }

        if (lastDigit == 1) {
          return century + "st";
        }

        if (lastDigit == 2) {
          return century + "nd";
        }

        if (lastDigit == 3) {
          return century + "rd";
        }

        return century + "th";
    }

    public static void main (String[] args) {
        System.out.println(whatCentury(1235));  
    }
}