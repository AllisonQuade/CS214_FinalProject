import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;
import java.util.TreeMap;

import java.awt.GraphicsEnvironment;
// ******************************************************************
// ******************************************************************
// TERMINAL COMMANDS TO RUN PROGRAM
// ******************************************************************
// gradle run -q --args="'<input_file>' '<output_file>' '-a'"
// ******************************************************************

/**
 * 
 * Cs214Project Main
 */
public class Cs214Project {
    /**
     * Runs program for the selected programming assignment.
     *
     * @param args command-line arguments; with no arguments, a menu is shown
     * @throws IOException
     * @throws FileNotFoundException
     */
    public static void main(String[] args) throws IOException, FileNotFoundException {
        if (args.length > 0) {
            processMenuSelection(args);
        } else {
            displayMenu();
            runMainMenu();
        }

        // if (!GraphicsEnvironment.isHeadless() && args.length > 0) {
        // new util_GUIFrame();
        // }
    }

    private static void displayMenu() {
        clearScreen();
        System.out.println("\n=== Main Menu ===");
        System.out.println("1. PA1 - Load and output song ratings");
        System.out.println("2. PA2 - Process song and user ratings");
        System.out.println("3. PA3 - Process users and songs");
        System.out.println("4. PA4 - Predict song ratings");
        System.out.println("5. PA5 - Generate personalized recommendations");
        System.out.println("6. PA6 - Generate cluster-based playlist");
        System.out.print("Select an option (1-6): ");
    }

    private static void runMainMenu() throws IOException {
        Scanner scanner = new Scanner(System.in);

        while (scanner.hasNextLine()) {
            if (!scanner.hasNextLine()) {
                break;
            }

            String choice = scanner.nextLine().trim();

            if (!choice.matches("[1-6]")) {
                System.out.println("Invalid option. Please enter a number from 1 to 6.");
                continue;
            }

            System.out.print("Input file: ");
            if (!scanner.hasNextLine()) {
                break;
            }
            String input = scanner.nextLine().trim();

    
            System.out.print("Output file: ");
            if (!scanner.hasNextLine()) {
                break;
            }
            String output = scanner.nextLine().trim();

            switch (choice) {
                case "1" -> processMenuSelection(new String[] { input, output });
                case "2" -> processMenuSelection(new String[] { input, output, "-a" });
                case "3" -> processMenuSelection(new String[] { input, output, "-u" });
                case "4" -> processMenuSelection(new String[] { input, output, "-p" });
                case "5" -> {
                    System.out.print("Liked songs (separate with commas): ");
                    if (!scanner.hasNextLine()) {
                        break;
                    }
                    String likedSongs = scanner.nextLine().trim();
                    String[] songArguments = buildSongArguments(likedSongs);
                    if (songArguments.length == 0) {
                        util_FormatOutput.printError("At least one liked song is required.");
                        break;
                    }
                    String[] menuArgs = new String[3 + songArguments.length];
                    menuArgs[0] = input;
                    menuArgs[1] = output;
                    menuArgs[2] = "-r";
                    System.arraycopy(songArguments, 0, menuArgs, 3, songArguments.length);
                    processMenuSelection(menuArgs);
                }
                case "6" -> {
                    System.out.print("Number of initial centroids (K): ");
                    if (!scanner.hasNextLine()) {
                        break;
                    }
                    String k = scanner.nextLine().trim();

                    System.out.print("Liked songs (separate with commas): ");
                    if (!scanner.hasNextLine()) {
                        break;
                    }
                    String likedSongs = scanner.nextLine().trim();
                    String[] songArguments = buildSongArguments(likedSongs);
                    if (songArguments.length == 0) {
                        util_FormatOutput.printError("At least one liked song is required.");
                        break;
                    }

                    String[] menuArgs = new String[4 + songArguments.length];
                    menuArgs[0] = input;
                    menuArgs[1] = output;
                    menuArgs[2] = "-s";
                    menuArgs[3] = k;
                    System.arraycopy(songArguments, 0, menuArgs, 4, songArguments.length);
                    processMenuSelection(menuArgs);
                }
            }
            displayMenu();
        }
        System.out.print("Program complete.");
        scanner.close();
    }

    private static void clearScreen() {
        String os = System.getProperty("os.name");
        try {
            if (os.startsWith("Windows")) // for Windows OS
            {
                new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor(); // provide commands
            } else if (os.startsWith("Linux")) // For linux users
            {
                new ProcessBuilder("clear").inheritIO().start().waitFor();
            }
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    private static String[] buildSongArguments(String likedSongs) {
        if (util_FormatOutput.isNullOrEmpty(likedSongs)) {
            return new String[0];
        }
        return Arrays.stream(likedSongs.split(","))
                .map(String::trim)
                .filter(song -> !song.isEmpty())
                .toArray(String[]::new);
    }

    private static void processMenuSelection(String[] args) {
        try { // graceful exit (no red error meassage)
            validateArguments(args);
            processPA(args);

            // Console cons = System.console();
            // if (cons != null) {
            // cons.printf("Program completed succesfully").flush();
            // }

        } catch (Exception e) {
            util_FormatOutput.printError(e.getMessage());
        }
    }

    private static void processPA(String[] args) throws IOException {
        String input = args[0]; // the input file
        String output = args[1]; // the output file

        String PASelector = args.length >= 3 ? args[2] : ""; // Which PA?

        switch (PASelector) {
            case "-a" -> {
                // PA2 PA service factory
                SongUserServicePA2 SongUserServicePA2 = new SongUserServicePA2();
                SongUserServicePA2.loadAndProcessFileData(input);
                SongUserServicePA2.outputUsersSongsRatingsCSV(output);
                // System.out.println("PA2 (-a) output file \"" + output + "\" completed
                // successfully!");
            }
            case "-u" -> {
                // PA3
                SongUserServicePA3V2 SongUserServicePA3 = new SongUserServicePA3V2();
                SongUserServicePA3.loadAndProcessData(input);
                SongUserServicePA3.outputUsersSongsRatingsCSV(output);
                // System.out.println("PA3 (-u) output file \"" + output + "\" completed
                // successfully!");
            }
            // case "-u" -> {
            // // PA4
            // SongUserServicePA4 SongUserServicePA4 = new SongUserServicePA4();
            // SongUserServicePA4.loadAndProcessDataUserSimilarity(input);
            // SongUserServicePA4.outputUsersSongsRatingsCSV(output);
            // }
            case "-p" -> {
                SongUserServicePA4V2 SongUserServicePA4V2 = new SongUserServicePA4V2();
                SongUserServicePA4V2.loadAndProcessDataPrediction(input, true);
                SongUserServicePA4V2.outputUsersSongsRatingPredictionsCSV(output);
                // System.out.println("PA4 (-p) output file \"" + output + "\" completed
                // successfully!");
            }
            case "-r" -> {
                String[] userSongSelection = new String[args.length - 3];

                // https://www.geeksforgeeks.org/java/arrays-copyof-in-java-with-examples/
                System.arraycopy(args, 3, userSongSelection, 0, args.length - 3); // copy args to userSongSelection

                SongUserServicePA5 SongUserServicePA5 = new SongUserServicePA5();
                SongUserServicePA5.loadAndProcessDataUserClustering(input, userSongSelection);
                SongUserServicePA5.outputUserChoiceRecommendations(output);
                // System.out.println("PA5 (-r) output file \"" + output + "\" completed
                // successfully!");
            }
            case "-s" -> {
                int kNumOfCentroids = Integer.parseInt(args[3]);

                String[] userSongSelection = new String[args.length - 4];

                // https://www.geeksforgeeks.org/java/arrays-copyof-in-java-with-examples/
                System.arraycopy(args, 4, userSongSelection, 0, args.length - 4); // copy args to userSongSelection

                SongUserServicePA6 SongUserServicePA6 = new SongUserServicePA6();

                SongUserServicePA6.loadAndProcessDataUserClustering(input, userSongSelection, kNumOfCentroids);
                SongUserServicePA6.outputUserChoiceRecommendations(output);
                // System.out.println("PA6 (-s) output file \"" + output + "\" completed
                // successfully!");
            }
            default -> {
                // PA1
                SongUserServicePA1 SongUserServicePA1 = new SongUserServicePA1();
                TreeMap<String, data_Song> songList = SongUserServicePA1.loadSongsandUsersFromCSV(input);
                SongUserServicePA1.outputUsersSongsRatingsCSV(output, songList);
                // System.out.println("PA1 output file \"" + output + "\" completed
                // successfully!");
            }
        }
    }

    /**
     * Calls methods to validate arguments passed in by user,
     * 
     * @param args User input.
     */
    public static void validateArguments(String[] args) {
        validateFirstTwoArguments(args);

        if (args.length == 3) {
            validateThreeArgMenu(args);
        } else if (args.length > 3) {
            validateMoreThanThreeArgMenu(args);
        }
    }

    public static void validateThreeArgMenu(String[] args) {
        if (args[2].equals("-r")) {
            throw new IllegalArgumentException("must select at least one song for recommendations");
        }

        ArrayList<String> commands = new ArrayList<>(Arrays.asList("-a", "-u", "-p", ""));
        if (!commands.contains(args[2])) {
            throw new IllegalArgumentException("\"-a\" or \"-u\" or \"-p\"  required for PA2 or PA4.");
        }
    }

    public static void validateMoreThanThreeArgMenu(String[] args) {
        ArrayList<String> commands = new ArrayList<>(Arrays.asList("-r", "-s"));
        if (!commands.contains(args[2])) {
            throw new IllegalArgumentException("\"-r\" or \"-s\" required for PA5 or PA6.");
        }

        if (args[2].equals("-s") && args.length < 5) {
            throw new IllegalArgumentException("-s requires minimum of 5 arguments." + args.length + " passed in.");
        }
    }

    /**
     * Checks if there are at least 2 or three arguments given.
     * 
     * @param args User input.
     */
    public static void validateFirstTwoArguments(String[] args) {
        if (args.length < 2) {
            throw new IllegalArgumentException(args.length + " is out of bounds. Requires at least two arguments.");
        }

        if (util_FormatOutput.isNullOrEmpty(args[0])) {
            throw new IllegalArgumentException("Arguments 1 is required. It must include file input path.");
        }

        if (util_FormatOutput.isNullOrEmpty(args[1])) {
            throw new IllegalArgumentException("Arguments 2 is required. It must include output file.");
        }
    }

}
