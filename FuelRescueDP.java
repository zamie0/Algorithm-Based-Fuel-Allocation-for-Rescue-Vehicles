import java.util.*;

public class FuelRescueDP {
    static class Location {
        String name;
        int fuelRequired;
        int urgency;

        Location(String name, int fuelRequired, int urgency) {
            this.name = name;
            this.fuelRequired = fuelRequired;
            this.urgency = urgency;
        }
    }

    public static void main(String[] args) {
        int[] fuelLimits = {100, 200, 300}; // Test with different fuel limits
        int runs = 5; // Number of runs for average timing

        Location[] locations = {
            new Location("Kota Bharu", 5, 24), new Location("Pasir Mas", 3, 36),
            new Location("Tumpat", 15, 71), new Location("Bachok", 15, 14),
            new Location("Tanah Merah", 1, 33), new Location("Pasir Puteh", 9, 18),
            new Location("Machang", 17, 56), new Location("Kuala Krai", 10, 73),
            new Location("Gua Musang", 3, 100), new Location("Jeli", 18, 52),
            new Location("Rantau Panjang", 16, 73), new Location("Pengkalan Chepa", 19, 68),
            new Location("Wakaf Bharu", 2, 26), new Location("Ketereh", 19, 67),
            new Location("Melor", 1, 14), new Location("Peringat", 13, 47),
            new Location("Kubang Kerian", 5, 11), new Location("Salor", 17, 16),
            new Location("Kok Lanas", 19, 66), new Location("Temangan", 6, 61),
            new Location("Bukit Bunga", 4, 71), new Location("Manek Urai", 13, 16),
            new Location("Chiku", 13, 20), new Location("Dabong", 20, 35),
            new Location("Kuala Balah", 20, 60), new Location("Kampung Raja", 12, 10),
            new Location("Cherang Ruku", 15, 49), new Location("Tok Bali", 8, 31),
            new Location("Jelawat", 2, 61), new Location("Gunong", 3, 80),
            new Location("Pulai Chondong", 11, 88), new Location("Labok", 19, 84),
            new Location("Meranti", 18, 57), new Location("Bukit Panau", 20, 51),
            new Location("Bukit Tuku", 20, 83), new Location("Bukit Jawa", 4, 39),
            new Location("Bukit Abal", 19, 88), new Location("Bukit Marak", 17, 61),
            new Location("Bukit Sireh", 9, 30), new Location("Bukit Yong", 15, 34),
            new Location("Bukit Kecil", 12, 20), new Location("Bukit Besar", 5, 96),
            new Location("Bukit Gading", 18, 78), new Location("Bukit Perah", 2, 35),
            new Location("Bukit Puteri", 9, 18)
        };

        for (int fuelLimit : fuelLimits) {
            int n = locations.length;
            double totalTime = 0;
            int finalUrgency = 0;
            int finalFuelUsed = 0;
            List<Location> finalSelected = new ArrayList<>();

            for (int run = 0; run < runs; run++) {
                long startTime = System.nanoTime();

                int[][] dp = new int[n + 1][fuelLimit + 1];

                for (int i = 1; i <= n; i++) {
                    int fuel = locations[i - 1].fuelRequired;
                    int urgency = locations[i - 1].urgency;
                    for (int f = 0; f <= fuelLimit; f++) {
                        if (fuel <= f) {
                            dp[i][f] = Math.max(dp[i - 1][f], dp[i - 1][f - fuel] + urgency);
                        } else {
                            dp[i][f] = dp[i - 1][f];
                        }
                    }
                }

                int w = fuelLimit;
                int totalFuel = 0;
                List<Location> selected = new ArrayList<>();

                for (int i = n; i > 0 && w > 0; i--) {
                    if (dp[i][w] != dp[i - 1][w]) {
                        selected.add(locations[i - 1]);
                        totalFuel += locations[i - 1].fuelRequired;
                        w -= locations[i - 1].fuelRequired;
                    }
                }

                long endTime = System.nanoTime();
                totalTime += (endTime - startTime) / 1_000_000.0;

                // Save result from last run to display
                if (run == runs - 1) {
                    finalSelected = selected;
                    finalUrgency = dp[n][fuelLimit];
                    finalFuelUsed = totalFuel;
                }
            }

            double avgTime = totalTime / runs;

            // Print results
            System.out.println("\nSelected Locations:");
            System.out.printf("%-30s %-12s %-10s%n", "Location", "Fuel (L)", "Urgency");
            System.out.println("-------------------------------------------------------------");
            for (Location loc : finalSelected) {
                System.out.printf("%-30s %-12d %-10d%n", loc.name, loc.fuelRequired, loc.urgency);
            }

            System.out.println("\n----------------------------------------------------------------------------------------------");
            System.out.printf("| %-15s | %-30s | %-20s | %-16s |%n",
                    "Fuel Limit", "Average Execution Time (ms)",
                    "Total Urgency Score", "Total Fuel Used");
            System.out.println("----------------------------------------------------------------------------------------------");
            System.out.printf("| %-15d | %-30f | %-20d | %-16d |%n",
                    fuelLimit, avgTime, finalUrgency, finalFuelUsed);
            System.out.println("----------------------------------------------------------------------------------------------\n");
        }
    }
}
