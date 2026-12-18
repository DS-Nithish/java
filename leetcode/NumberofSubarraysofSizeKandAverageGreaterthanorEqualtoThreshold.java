/**
 * NumberofSubarraysofSizeKandAverageGreaterthanorEqualtoThreshold
 */
public class NumberofSubarraysofSizeKandAverageGreaterthanorEqualtoThreshold {

  public static void main(String[] args) {
    int[] arr = { 2, 2, 2, 2, 5, 5, 5, 8 };
    int k = 3;
    int t = 4;
    Solution.numOfSubarrays(arr, k, t);
  }

  class Solution {
    public static int numOfSubarrays(int[] arr, int k, int t) {
      int sum = 0;
      for (int i = 0; i < k; i++) {
        sum = sum + arr[i];
      }
      int average = sum / k;
      int l = 1;
      int r = k;
      int count = 0;
      while (r < arr.length) {
        sum = sum + arr[r] - arr[l];
        average = sum / k;

        if (average >= t) {
          count++;
        }
        l++;
        r++;

      }
      System.out.println(count);
      return count;

    }
  }
}
