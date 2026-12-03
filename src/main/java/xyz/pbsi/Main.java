package xyz.pbsi;

import java.io.FileNotFoundException;

public class Main {
    static boolean verbose = false;
    public static void main(String[] args) throws FileNotFoundException {
        if(args.length >= 1)
        {
            verbose = (args[0].contains("verbose"));
        }
        DayOne.dayOne();
        DayTwo.dayTwo();
        DayThree.dayThree();
    }
}