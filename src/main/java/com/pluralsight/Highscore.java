package com.pluralsight;

import org.w3c.dom.ls.LSOutput;

import java.util.Arrays;
import java.util.Scanner;
import java.util.regex.Pattern;

public class Highscore {
    public static void main(String[] args) {
        Scanner myScanner = new Scanner(System.in);

        System.out.println("Please enter a game score: teamOne:teamTwo|scoreOne:scoreTwo");
        String userInput = myScanner.nextLine();
        String[] newInput = userInput.split(Pattern.quote("|"));
        String[] nameSplit = newInput[0].split(":");


        String[] scores = newInput[1].split(":");

        int team1 = Integer.parseInt(scores[0]);
        int team2 = Integer.parseInt(scores[1]);

        if (team1 > team2) {
            System.out.println("Team one is winner: " + nameSplit[0]);
        } else {
            System.out.println("Team two is winner: " + nameSplit[1]);
        }




    }
}
