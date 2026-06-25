public class ActivitySelection {
    void select(int start[], int finish[]) {
        System.out.println("Selected deliveries:");
        int i = 0;
        System.out.print(i + " ");

        for (int j = 1; j < start.length; j++) {
            if (start[j] >= finish[i]) {
                System.out.print(j + " ");
                i = j;
            }
        }
    }
}