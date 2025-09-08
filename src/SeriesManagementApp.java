import java.util.ArrayList;
import java.util.Scanner;

public class SeriesManagementApp {
    // ArrayList to store series data
    private static ArrayList<SeriesModel> seriesList = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public boolean isValidAge(String age) {
        if (age == null) return false;
        try {
            int ageValue = Integer.parseInt(age);
            return ageValue >= 2 && ageValue <= 18;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    boolean isValidEpisodeCount(String episodes) {
        if (episodes == null) return false;
        try {
            int count = Integer.parseInt(episodes);
            return count > 0;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    public static void main(String[] args) {
        displayWelcomeMessage();
        launchMainMenu();
    }

    public static void displayWelcomeMessage() {
        System.out.println("LATEST SERIES - 2025");
        System.out.println("*******************************************");
        System.out.println("Enter (1) to launch menu or any other key to exit");
        String input = scanner.nextLine();

        if (!input.equals("1")) {
            System.out.println("Exiting application...");
            System.exit(0);
        }
    }

    private static void launchMainMenu() {
        while (true) {
            displayMenuOptions();
            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    captureNewSeries();
                    break;
                case "2":
                    searchForSeries();
                    break;
                case "3":
                    updateAgeRestriction();
                    break;
                case "4":
                    deleteSeries();
                    break;
                case "5":
                    printSeriesReport();
                    break;
                case "6":
                    System.out.println("Exiting application...");
                    System.exit(0);
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
    }

    private static void displayMenuOptions() {
        System.out.println("\nPlease select one of the following menu items:");
        System.out.println("(1) Capture a new series.");
        System.out.println("(2) Search for a series.");
        System.out.println("(3) Update series age restriction");
        System.out.println("(4) Delete a series.");
        System.out.println("(5) Print series report - 2025");
        System.out.println("(6) Exit Application.");
        System.out.print("Enter your choice: ");
    }

    public static void captureNewSeries() {
        System.out.println("\n--- Capture A New Series ---");
        System.out.println("********************************");

        System.out.print("Enter the series Id : ");
        String id = scanner.nextLine();

        System.out.print("Enter the series name : ");
        String name = scanner.nextLine();

        System.out.print("Enter the series age restriction (2-18): ");
        String age = scanner.nextLine();

        System.out.print("Enter the number of episodes: ");
        int episodes = Integer.parseInt(scanner.nextLine());

        // Create object using constructor
        SeriesModel series = new SeriesModel(id, name, age, episodes);

        seriesList.add(series);
        System.out.println("Series processed successfully!!!");
    }

    public static void searchForSeries() {
        System.out.println("\n--- Search for Series ---");
        System.out.print("Enter series id or name to search: ");
        String searchTerm = scanner.nextLine();

        boolean found = false;
        for (SeriesModel series : seriesList) {
            if (series.getSeriesId().equalsIgnoreCase(searchTerm) ||
                    series.getSeriesName().equalsIgnoreCase(searchTerm)) {

                System.out.println("\n--- Series Found ---");
                System.out.println("SERIES ID: " + series.getSeriesId());
                System.out.println("SERIES NAME: " + series.getSeriesName());
                System.out.println("SERIES AGE RESTRICTION: " + series.getSeriesAge());
                System.out.println("NUMBER OF EPISODES: " + series.getSeriesNumberOfEpisodes());
                System.out.println("--------------------------");

                found = true;
            }
        }

        if (!found) {
            System.out.println("No series found matching your search.");
        }
    }

    public static void updateAgeRestriction() {
        System.out.println("\n--- Update Age Restriction ---");
        System.out.print("Enter Series id to update: ");
        String seriesId = scanner.nextLine();

        boolean found = false;
        for (int i = 0; i < seriesList.size(); i++) {
            SeriesModel series = seriesList.get(i);
            if (series.getSeriesId().equalsIgnoreCase(seriesId)) {
                System.out.print("Enter new Age Restriction: ");
                String newAge = scanner.nextLine();

                // Create a new object with updated age restriction
                SeriesModel updatedSeries = new SeriesModel(
                        series.getSeriesId(),
                        series.getSeriesName(),
                        newAge,
                        series.getSeriesNumberOfEpisodes()
                );

                // Replace the old one in the list
                seriesList.set(i, updatedSeries);

                System.out.println("Age restriction updated successfully!");
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Series was not found with Id: " + seriesId);
        }
    }

    public static void deleteSeries() {
        System.out.println("\n--- Delete Series ---");
        System.out.print("Enter series id to delete: ");
        String seriesId = scanner.nextLine();

        boolean found = false;
        for (int i = 0; i < seriesList.size(); i++) {
            SeriesModel series = seriesList.get(i);
            if (series.getSeriesId().equalsIgnoreCase(seriesId)) {
                // Confirm deletion
                System.out.print("Are you sure you want to delete series "
                        + seriesId + " from the system? Yes(y) to delete: ");
                String confirm = scanner.nextLine();

                if (confirm.equalsIgnoreCase("y")) {
                    seriesList.remove(i);
                    System.out.println("Series deleted successfully!");
                } else {
                    System.out.println("Deletion cancelled.");
                }

                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Series not found with ID: " + seriesId);
        }
    }

    public static void printSeriesReport() {
        System.out.println("\n--- Series Report 2025 ---");
        System.out.println("Total Series: " + seriesList.size());

        for (int i = 0; i < seriesList.size(); i++) {
            SeriesModel series = seriesList.get(i);
            System.out.println("--------------------------");
            System.out.println("Series " + (i + 1));
            System.out.println("--------------------------");
            System.out.println("SERIES ID: " + series.getSeriesId());
            System.out.println("SERIES NAME: " + series.getSeriesName());
            System.out.println("SERIES AGE RESTRICTION: " + series.getSeriesAge());
            System.out.println("NUMBER OF EPISODES: " + series.getSeriesNumberOfEpisodes());
            System.out.println("--------------------------");
        }
    }

    public static ArrayList<SeriesModel> getSeriesList() {
        return seriesList;
    }

    public static void setSeriesList(ArrayList<SeriesModel> seriesList) {
        SeriesManagementApp.seriesList = seriesList;
    }
}

