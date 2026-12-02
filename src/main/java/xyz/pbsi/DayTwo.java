package xyz.pbsi;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Scanner;

public class DayTwo {
    static char[] pattern = "roygbv".toCharArray();
    static char[] input;
    static {
        try {
            input = Files.readString(Path.of("inputs/Day2")).toCharArray();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    static char activeChar = pattern[0];
    static int activeCharIndex = 0;
    static int distance = 0;
    public static void dayTwo(){
        for (int i = 0; i < input.length; i++) {
            while (activeChar != input[i]) {
                progress();
            }
            if(input.length != i + 1 && activeChar == input[i + 1])
            {
                progress();
            }
        }
        System.out.println("Day Two Answer (1st Star): Total " +  distance);
        partTwo();
    }

    private static void progress(){
        activeCharIndex =  activeCharIndex + 1;
        if(activeCharIndex >= pattern.length)
        {
            activeCharIndex = 0;
        }
        distance = distance + 1;
        activeChar = pattern[activeCharIndex];
    }

    public static void partTwo()
    {
        //Distance between each one is six, and it's always going to lose 1 when switching between a letter
        //There's only five letters, there's no green in the input
        System.out.print("Day two (2nd Star) " );
        System.out.print((input.length * 6) - 5);
    }

}
