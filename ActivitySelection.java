package greedy;

import java.util.Arrays;

public class ActivitySelection {

    static class Activity {
        int start;
        int finish;

        Activity(int s, int f) {
            start = s;
            finish = f;
        }
    }

    public void selectActivities(Activity[] activities) {

        Arrays.sort(activities,
                (a, b) -> a.finish - b.finish);

        System.out.println("Selected Activities:");

        int last = 0;

        System.out.println(
                activities[0].start + " - "
                + activities[0].finish);

        for (int i = 1; i < activities.length; i++) {

            if (activities[i].start >=
                    activities[last].finish) {

                System.out.println(
                        activities[i].start + " - "
                        + activities[i].finish);

                last = i;
            }
        }
    }

    public static void main(String[] args) {

        Activity[] acts = {
                new Activity(1,4),
                new Activity(3,5),
                new Activity(0,6),
                new Activity(5,7),
                new Activity(8,9),
                new Activity(5,9)
        };

        ActivitySelection as =
                new ActivitySelection();

        as.selectActivities(acts);
    }
}