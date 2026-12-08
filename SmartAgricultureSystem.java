package agriculture;

import java.util.*;

public class SmartAgricultureSystem {

    private static Scanner scanner =
            new Scanner(System.in);

    private static double[] soilMoisture = {
            45.2,
            30.8,
            62.1,
            21.5,
            55.4
    };

    private static int[] farmIds = {
            101,
            102,
            103,
            104,
            105
    };

    public static void main(String[] args) {

        while(true) {

            System.out.println("\n================");
            System.out.println("SMART AGRICULTURE");
            System.out.println("================");

            System.out.println("1. Sort Sensor Readings");
            System.out.println("2. Search Farm Records");
            System.out.println("3. Transportation Route");
            System.out.println("4. Resource Optimization");
            System.out.println("5. Farm Clustering");
            System.out.println("6. Exit");

            System.out.print("Choice: ");

            int choice =
                    scanner.nextInt();

            switch(choice) {

                case 1:
                    sortSensors();
                    break;

                case 2:
                    searchFarm();
                    break;

                case 3:
                    shortestRoute();
                    break;

                case 4:
                    optimizeResources();
                    break;

                case 5:
                    clusterFarms();
                    break;

                case 6:
                    System.exit(0);

                default:
                    System.out.println(
                            "Invalid Choice");
            }
        }
    }

    private static void sortSensors() {

        double[] data =
                soilMoisture.clone();

        Arrays.sort(data);

        System.out.println(
                "Sorted Moisture Readings:");

        for(double d : data)
            System.out.println(d);
    }

    private static void searchFarm() {

        Arrays.sort(farmIds);

        System.out.print(
                "Enter Farm ID: ");

        int key =
                scanner.nextInt();

        int index =
                Arrays.binarySearch(
                        farmIds,
                        key);

        if(index >= 0)
            System.out.println(
                    "Farm Found");

        else
            System.out.println(
                    "Farm Not Found");
    }

    private static void shortestRoute() {

        int[][] graph = {

                {0,4,0,0,0},

                {4,0,6,2,0},

                {0,6,0,3,5},

                {0,2,3,0,2},

                {0,0,5,2,0}
        };

        int source = 0;

        int[] distance =
                new int[5];

        boolean[] visited =
                new boolean[5];

        Arrays.fill(
                distance,
                Integer.MAX_VALUE);

        distance[source] = 0;

        for(int i=0;i<4;i++) {

            int u = -1;

            int min =
                    Integer.MAX_VALUE;

            for(int j=0;j<5;j++) {

                if(!visited[j]
                        &&
                        distance[j]
                                < min) {

                    min =
                            distance[j];

                    u = j;
                }
            }

            visited[u] = true;

            for(int v=0;v<5;v++) {

                if(graph[u][v] > 0
                        &&
                        distance[u]
                        + graph[u][v]
                        < distance[v]) {

                    distance[v] =
                            distance[u]
                            + graph[u][v];
                }
            }
        }

        System.out.println(
                "\nShortest Routes");

        for(int i=0;i<distance.length;i++) {

            System.out.println(
                    "Farm "
                            + i
                            + " : "
                            + distance[i]);
        }
    }

    private static void optimizeResources() {

        int[] values = {
                60,
                100,
                120
        };

        int[] weights = {
                10,
                20,
                30
        };

        int capacity = 50;

        int n =
                values.length;

        int[][] dp =
                new int[n+1]
                        [capacity+1];

        for(int i=0;i<=n;i++) {

            for(int w=0;
                w<=capacity;
                w++) {

                if(i==0 || w==0) {

                    dp[i][w] = 0;
                }

                else if(
                        weights[i-1]
                                <= w) {

                    dp[i][w] =
                            Math.max(

                                    values[i-1]
                                    +
                                    dp[i-1][
                                            w
                                            -
                                            weights[i-1]
                                            ],

                                    dp[i-1][w]
                            );
                }

                else {

                    dp[i][w] =
                            dp[i-1][w];
                }
            }
        }

        System.out.println(
                "Optimal Resource Value: "
                        +
                        dp[n][capacity]);
    }

    private static void clusterFarms() {

        double[][] farms = {

                {10,20},
                {12,18},
                {15,22},

                {60,65},
                {58,62},
                {64,60}
        };

        System.out.println(
                "\nFarm Clusters");

        for(double[] farm : farms) {

            int cluster =
                    farm[0] < 30
                            ? 1
                            : 2;

            System.out.println(
                    "Farm("
                            + farm[0]
                            + ","
                            + farm[1]
                            + ")"
                            +
                            " -> Cluster "
                            + cluster);
        }
    }
}