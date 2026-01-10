import java.util.Scanner;

public class Haloumi_boxes {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        for (int i = 0; i < t; i++) {
            int n = sc.nextInt();
            int k = sc.nextInt();
            int[] order = new int[n];
            for (int j = 0; j < n; j++) {
                order[j] = sc.nextInt();
            }
            if (issorted(order)) System.out.println("YES");
            else if (k >= 2) System.out.println("YES");
            else System.out.println("NO");
        }
    }

    public static Boolean issorted(int[] arr) {
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < arr[i-1] ) return false;
        }
        return true;
    }
}
