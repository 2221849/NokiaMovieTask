package com.nokia.movietask;

import com.nokia.movietask.commands.AddCommands;
import com.nokia.movietask.commands.DeleteCommands;
import com.nokia.movietask.commands.ListMoviesCommands;
import org.springframework.stereotype.Component;

import java.util.*;

@Component
public class ConsoleRunner {
    private final ListMoviesCommands listMoviesCommands;
    private final AddCommands addCommands;
    private final DeleteCommands deleteCommands;

    public ConsoleRunner(ListMoviesCommands listMoviesCommands, AddCommands addCommands, DeleteCommands deleteCommands) {
        this.listMoviesCommands = listMoviesCommands;
        this.addCommands = addCommands;
        this.deleteCommands = deleteCommands;
    }

    private static void checkInputSyntax(String input) {
        String[] tokens = input.split("\\s+");
        Set<String> tokenSet = new HashSet<>(Arrays.asList(tokens));

        if (input.startsWith("l")) {
            if (tokenSet.contains("-la") && tokenSet.contains("-ld")) {
                throw new IllegalArgumentException("Cannot use -la and -ld together");
            }
            String pattern = "^l(\\s+(-v|-la|-ld|-t\\s+\"[^\"]*\"|-d\\s+\"[^\"]*\"|-a\\s+\"[^\"]*\"))*$";
            if (!input.matches(pattern)) {
                throw new IllegalArgumentException("Bad list movies command syntax");
            }
            return;
        }
        if (input.startsWith("a")) {
            String pattern = "^a\\s+-[pm]$";
            if (!input.matches(pattern)) {
                throw new IllegalArgumentException("Bad add command syntax");
            }
            return;
        }
        if (input.startsWith("d")) {
            String pattern = "^d\\s+-p\\s+\"([^\"]+)\"$";
            if (!input.matches(pattern)) {
                throw new IllegalArgumentException("Bad delete command syntax");
            }
            return;
        }

        throw new IllegalArgumentException("Unknown command");
    }

    private static void printHelp() {
        System.out.println("Available commands:");
        System.out.println("l - list movies");
        System.out.println("\t-v\t\t\t- show starring actors as well");
        System.out.println("\t-t <regex>\t- filter results by the movie's title");
        System.out.println("\t-d <regex>\t- filter results by the movie's director");
        System.out.println("\t-a <regex>\t- list movies that have at least one matching actor");
        System.out.println("\t-la\t\t\t- list movies in ascending order by length");
        System.out.println("\t-ld\t\t\t- list movies in descending order by length");
        System.out.println();
        System.out.println("a - add entries");
        System.out.println("\t-p\t\t\t- add a new person");
        System.out.println("\t-m\t\t\t- add a new movie");
        System.out.println();
        System.out.println("d - delete entries");
        System.out.println("\t-p\t\t\t- delete a person from the database");
    }

    public void run() {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.print("> ");
            String input = scanner.nextLine().trim();

            if (input.isEmpty()) continue;
            if (input.equals("exit")) break;
            if (input.equals("help")) {
                printHelp();
                continue;
            }

            Set<String> basicCommands = Set.of("l", "a", "d");
            String[] tokens = input.split("\\s+");
            String basicCommand = tokens[0];

            if (!basicCommands.contains(basicCommand)) {
                System.out.println("- Unknown command: " + input);
                continue;
            }

            try {
                checkInputSyntax(input);
            } catch (Exception e) {
                System.out.println("- Bad input format: " + e.getMessage());
                continue;
            }

            // Skip the first token since it's the command
            List<String> inputArgs = Arrays.asList(tokens).subList(1, tokens.length);

            switch (basicCommand) {
                case "l" -> listMoviesCommands.execute(inputArgs);
                case "a" -> addCommands.execute(inputArgs, scanner);
                case "d" -> deleteCommands.execute(inputArgs);
            }
        }

        scanner.close();
    }
}
