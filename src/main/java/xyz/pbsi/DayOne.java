package xyz.pbsi;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.HashMap;
import java.util.Scanner;

public class DayOne {
    static HashMap<String, Integer> numberPopularity = new HashMap<>();

    public static void dayOne() throws FileNotFoundException {
        Scanner scanner = new Scanner(new File("inputs/Day1"));
        while (scanner.hasNextLine()) {
            String line = scanner.nextLine();
            if(numberPopularity.containsKey(line))
            {
                numberPopularity.put(line, numberPopularity.get(line) + 1);
            }else{
                numberPopularity.put(line, 1);
            }
        }
        highestNumber();
        lowestNumber();
    }

    private static void highestNumber()
    {
        HashMap<String, Integer> copy = numberPopularity;
        int finalProduct = 1;
        for (int i = 0; i < 3; i++) {
            String highestValue = "";
            int highestNumber = 0;
            for(String s : copy.keySet())
            {
                if(copy.get(s) > highestNumber)
                {
                    highestValue = s;
                    highestNumber = copy.get(s);
                }
            }
            finalProduct = finalProduct * Integer.parseInt(highestValue);
            copy.remove(highestValue);
        }
        System.out.println("Day one (1st star) " + finalProduct);

    }
    private static void lowestNumber()
    {
        HashMap<String, Integer> copy = numberPopularity;

        int finalProduct = 1;
        for (int i = 0; i < 3; i++) {
            String lowestValue = "";
            int number = 10;
            for(String s : copy.keySet())
            {
                if(copy.get(s) < number)
                {
                    lowestValue = s;
                    number = copy.get(s);
                }
            }
            finalProduct = finalProduct * Integer.parseInt(lowestValue);
            numberPopularity.remove(lowestValue);

        }
        System.out.println("Day one (2nd star) " + finalProduct);

    }
}
