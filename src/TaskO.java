import java.util.*;
public class TaskO {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        ArrayList<Integer> list = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            list.add(sc.nextInt());
        }
        int min = Integer.MAX_VALUE;
        int a = 0, b = 0;
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                int diff = Math.abs(list.get(i) - list.get(j));

                if (diff < min) {
                    min = diff;
                    a = i + 1;
                    b = j + 1;
                }
            }
        }

        System.out.println(min);
        System.out.println(a + " " + b);
    }
}