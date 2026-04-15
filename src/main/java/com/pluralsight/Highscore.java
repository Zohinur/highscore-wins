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
        //Split and pattern is to turn the string into an array and split them into 2 sections using the pipe
        String[] newInput = userInput.split(Pattern.quote("|"));
        //Now we split the name section using the colon and we do this by using the idex 0 from pervious string to array
        String[] nameSplit = newInput[0].split(":");

        //Splitting the scores into 2 parts now, score[0] and score[1]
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
