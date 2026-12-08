package machinelearning;

import java.util.Random;

public class KMeans {

    static class Point {
        double x;
        double y;
        int cluster;

        Point(double x, double y) {
            this.x = x;
            this.y = y;
            this.cluster = -1;
        }
    }

    private int k;
    private Point[] centroids;

    public KMeans(int k) {
        this.k = k;
        this.centroids = new Point[k];
    }

    public void fit(Point[] points, int maxIterations) {

        initializeCentroids(points);

        for (int iteration = 0; iteration < maxIterations; iteration++) {

            assignClusters(points);

            updateCentroids(points);
        }

        printResults(points);
    }

    private void initializeCentroids(Point[] points) {

        Random random = new Random();

        for (int i = 0; i < k; i++) {

            int index = random.nextInt(points.length);

            centroids[i] = new Point(
                    points[index].x,
                    points[index].y
            );
        }
    }

    private void assignClusters(Point[] points) {

        for (Point point : points) {

            double nearestDistance = Double.MAX_VALUE;
            int nearestCluster = 0;

            for (int i = 0; i < k; i++) {

                double distance = calculateDistance(
                        point,
                        centroids[i]
                );

                if (distance < nearestDistance) {

                    nearestDistance = distance;
                    nearestCluster = i;
                }
            }

            point.cluster = nearestCluster;
        }
    }

    private void updateCentroids(Point[] points) {

        for (int i = 0; i < k; i++) {

            double sumX = 0;
            double sumY = 0;
            int count = 0;

            for (Point point : points) {

                if (point.cluster == i) {

                    sumX += point.x;
                    sumY += point.y;
                    count++;
                }
            }

            if (count > 0) {

                centroids[i] = new Point(
                        sumX / count,
                        sumY / count
                );
            }
        }
    }

    private double calculateDistance(
            Point p1,
            Point p2) {

        double dx = p1.x - p2.x;
        double dy = p1.y - p2.y;

        return Math.sqrt(dx * dx + dy * dy);
    }

    private void printResults(Point[] points) {

        System.out.println("\n===== K-MEANS RESULTS =====");

        for (Point point : points) {

            System.out.println(
                    "(" + point.x + ", "
                            + point.y + ") -> Cluster "
                            + point.cluster
            );
        }

        System.out.println("\nCentroids:");

        for (int i = 0; i < k; i++) {

            System.out.println(
                    "Cluster "
                            + i
                            + ": ("
                            + centroids[i].x
                            + ", "
                            + centroids[i].y
                            + ")"
            );
        }
    }

    public static void main(String[] args) {

        Point[] farms = {

                new Point(10, 20),
                new Point(12, 18),
                new Point(15, 22),

                new Point(55, 60),
                new Point(58, 62),
                new Point(60, 58),

                new Point(95, 100),
                new Point(97, 102),
                new Point(100, 98)
        };

        KMeans kmeans = new KMeans(3);

        kmeans.fit(farms, 100);
    }
}