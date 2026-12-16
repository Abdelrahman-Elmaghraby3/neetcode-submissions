 public class Solution {
        public int[] twoSum(int[] nums, int target) {
          int[][] arr = new int[nums.length][2];
            for (int i = 0; i < nums.length; i++) {
                arr[i][0] = nums[i];
                arr[i][1] = i;
            }
            Arrays.sort(arr ,Comparator.comparingInt( a->a[0]));
            int j = nums.length-1 , i=0;

            while (i<j){
                if (arr[i][0] + arr[j][0] == target){
                    return new int[]{Math.min(arr[i][1],arr[j][1]),Math.max(arr[i][1],arr[j][1])};
                } else if (arr[i][0] + arr[j][0] > target) {
                    j--;
                }else {
                    i++;
                }
            }

            return new int[0];
        }
    }