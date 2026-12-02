package xyz.pbsi;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.HashMap;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws FileNotFoundException {
        int finalProduct = 1;
        Scanner scanner = new Scanner(new File("/advent/input1"));
        HashMap<String, Integer> numbersYay = new HashMap<>();
        while (scanner.hasNextLine()) {
            String line = scanner.nextLine();
            if(numbersYay.containsKey(line))
            {
                numbersYay.put(line, numbersYay.get(line) + 1);
            }else{
                numbersYay.put(line, 1);
            }
        }
        for (int i = 0; i < 3; i++) {
            String highestValue = "";
            int highestNumber = 0;
            for(String s : numbersYay.keySet())
            {
                if(numbersYay.get(s) > highestNumber)
                {
                    highestValue = s;
                    highestNumber = numbersYay.get(s);
                }
            }
            System.out.println("Most Common Number: " + highestValue + " Occurrences: " + highestNumber);
            finalProduct = finalProduct * Integer.parseInt(highestValue);
            numbersYay.remove(highestValue);
        }
        System.out.println("Final product " + finalProduct);
    }
}