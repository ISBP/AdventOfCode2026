package xyz.pbsi;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

import static xyz.pbsi.Main.verbose;

public class DayThree {
    static Scanner scanner;
    static {
        try {
            scanner = new Scanner(new File("inputs/Day3"));
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }
    }
    static ArrayList<String> lines = new ArrayList<>();
    static HashMap<Integer, Integer> cords = new HashMap<>();
    static ArrayList<Integer> row = new ArrayList<>();
    static ArrayList<Integer> pos = new ArrayList<>();
    static int squares = 0;

    public static void dayThree() throws FileNotFoundException {
        while (scanner.hasNextLine()) {
            String line = scanner.nextLine();
            lines.add(line);
        }

        for(int loop = 0; loop < lines.toArray().length; loop++)
        {
            String s = lines.get(loop);
            for (int i = 0; i < s.length(); i++)
            {
                if(s.toCharArray()[i] != '#') continue;
                row.add(loop);
                pos.add(i);
            }
        }
        for(int i = 0; i < row.size(); i++)
        {
            for (int f = row.get(i) + 1; f < lines.size(); f++) {
                    if(lines.get(f).toCharArray()[pos.get(i)] == '#')
                    {
                        if(verbose)
                        {
                            System.out.println("MATCH (" + f + ", " + pos.get(i) + ")" + " [Original] (" + row.get(i) + ", " + pos.get(i) + ")");

                        }
                        boolean isSquare = isSquare(row.get(i), f, pos.get(i));
                        if(verbose)
                        {
                            System.out.println(  " Is Square? " + isSquare);
                        }
                        if(isSquare)
                        {
                            squares = squares + 1;
                        }
                    }
            }
        }

        System.out.println("\nDay three (1st star) " +  squares);


    }
    private static boolean isSquare(int orgRow, int matchRow, int pos)
    {
        int difference = (matchRow - orgRow) + pos;
        String orgRowString = (lines.get(orgRow));
        String matchRowString = lines.get(matchRow);
        if(orgRowString.length() <= difference)
        {
            //We don't like array index out of bounds
            return false;
        }
        return (orgRowString.toCharArray()[difference] == '#') && (matchRowString.toCharArray()[difference] == '#');

    }

}
