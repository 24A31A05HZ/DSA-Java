package Algorithms.Searching;


public class BinarySearchOnAnswer {

    public static boolean canMakeBouquets(
            int[] bloomDay, int m, int k, int day) {

        int bouquets = 0;
        int consecutive = 0;

        for (int bloom : bloomDay) {

            if (bloom <= day) {

                consecutive++;

                if (consecutive == k) {
                    bouquets++;
                    consecutive = 0;
                }

            } else {
                consecutive = 0;
            }

            if (bouquets >= m) {
                return true;
            }
        }

        return bouquets >= m;
    }

    public static int minDays(int[] bloomDay, int m, int k) {

        if ((long) m * k > bloomDay.length) {
            return -1;
        }

        int left = Integer.MAX_VALUE;
        int right = Integer.MIN_VALUE;

        for (int day : bloomDay) {
            left = Math.min(left, day);
            right = Math.max(right, day);
        }

        int answer = -1;

        while (left <= right) {

            int mid = left + (right - left) / 2;

            if (canMakeBouquets(bloomDay, m, k, mid)) {

                answer = mid;
                right = mid - 1;

            } else {

                left = mid + 1;
            }
        }

        return answer;
    }

    public static void main(String[] args) {

        int[] bloomDay = {1, 10, 3, 10, 2};

        System.out.println(minDays(bloomDay, 3, 1));
    }
}
