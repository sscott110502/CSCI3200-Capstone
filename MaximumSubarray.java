package divideconquer;

public class MaximumSubarray {

    public int maxSubArray(int[] arr, int left, int right) {

        if (left == right)
            return arr[left];

        int mid = (left + right) / 2;

        int leftMax = maxSubArray(arr, left, mid);
        int rightMax = maxSubArray(arr, mid + 1, right);

        int crossMax = maxCrossing(arr, left, mid, right);

        return Math.max(Math.max(leftMax, rightMax), crossMax);
    }

    private int maxCrossing(int[] arr, int left,
                            int mid, int right) {

        int sum = 0;
        int leftSum = Integer.MIN_VALUE;

        for (int i = mid; i >= left; i--) {

            sum += arr[i];

            leftSum = Math.max(leftSum, sum);
        }

        sum = 0;

        int rightSum = Integer.MIN_VALUE;

        for (int i = mid + 1; i <= right; i++) {

            sum += arr[i];

            rightSum = Math.max(rightSum, sum);
        }

        return leftSum + rightSum;
    }

    public static void main(String[] args) {

        int[] arr = {-2,1,-3,4,-1,2,1,-5,4};

        MaximumSubarray ms = new MaximumSubarray();

        System.out.println(
            ms.maxSubArray(arr, 0, arr.length - 1)
        );
    }
}