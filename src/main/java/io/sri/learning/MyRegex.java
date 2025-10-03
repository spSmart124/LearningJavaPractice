package io.sri.learning;

import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class MyRegex {
    private static String getInputStringOrDefault(String parameterName) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Please enter your value for " + parameterName);
        String userInput = scanner.nextLine();
        return userInput.isEmpty() ? "w3school" : userInput;
    }

    private static void printMethodNameWithLineSeparator(String className, String methodName) {
        System.out.println("===========================================================================================");
        System.out.println(className + " " + methodName + "() method example");
    }

    public static void showThisClassMethodsExample() {
        String regex = getInputStringOrDefault("regex");
        String input = getInputStringOrDefault("input");

        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(input);

        // Matcher class
        // find() method example
        printMethodNameWithLineSeparator("Matcher", "find");
        if (matcher.find()) {
            System.out.println("Match found in input: [" + input + "] for the regex: [" + regex + "]");
        } else {
            System.out.println("Match not found in input: [" + input + "] for the regex: [" + regex + "]");
        }

        // group() method example
        printMethodNameWithLineSeparator("Matcher", "group");
        System.out.println("The group used in the match is: " + matcher.group());

        // Reinitializing matcher object
        matcher = pattern.matcher(input);
        while (matcher.find()) {
            // start() method example
            printMethodNameWithLineSeparator("Matcher", "start");
            System.out.println("The start index of the match for the input: [" + input + "] using regex: [" + regex + "] is: " + matcher.start());

            // end() method example
            printMethodNameWithLineSeparator("Matcher", "end");
            System.out.println("The end index of the match for the input: [" + input + "] using regex: [" + regex + "] is: " + matcher.end());
        }

        // matches method example
        printMethodNameWithLineSeparator("Matcher", "matches");
        if (matcher.matches()) {
            System.out.println("The input: [" + input + "] matches in the entire region for the regex: [" + regex + "]");
        } else {
            System.out.println("The input: [" + input + "] does not match in the entire region for the regex: [" + regex + "]");
        }

        // groupCount() method example
        printMethodNameWithLineSeparator("Matcher", "groupCount");
        System.out.println("The count of groups in the pattern is: " + matcher.groupCount());
    }
}
