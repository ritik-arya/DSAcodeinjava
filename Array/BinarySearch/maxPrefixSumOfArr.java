package BinarySearch;

public class maxPrefixSumOfArr {
    public static void SubAttay(int arr[]) {
        int currSum = 0;
        int max = Integer.MIN_VALUE;
        int prefix[] = new int[arr.length];
        prefix[0] = arr[0];
        for (int i = 1; i < prefix.length; i++) {
            prefix[i] = prefix[i - 1] + arr[i];

        }

        for (int i = 0; i < arr.length; i++) {
            int start = i;
            for (int j = i; j < arr.length; j++) {
                int end = j;
                currSum = start == 0 ? prefix[end] : prefix[end] - prefix[start - 1];
                System.out.print(currSum + "  ");
                if (currSum > max) {
                    max = currSum;
                }

            }
            System.out.println();

        }
        System.out.println(" Max is : " + max);

    }

    public static void kadanesAlgo(int arr[]) {
        int currSum = 0;
        int maxS = Integer.MIN_VALUE;
        for (int i = 0; i < arr.length; i++) {
            currSum = currSum + arr[i];
            if (currSum < 0) {

                currSum = 0;
            }
            maxS = Math.max(currSum, maxS);

        }
        System.out.println("max is:  " + maxS);

    }

    public static void kadanesAlgoToNigative(int arr[]) {
        int currSum = 0;
        int maxS = Integer.MIN_VALUE;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] < 0) {
                currSum = currSum + arr[i];
                maxS = Math.max(currSum, maxS);
            }else{
                 maxS = Math.max(currSum, arr[i]);
            }

        }
        System.out.println("max is:  " + maxS);

    }

    public static void main(String[] args) {
        int arr[] = {  -3, -5, -7,  };
        // SubAttay(arr);
        // kadanesAlgo(arr);
        kadanesAlgoToNigative(arr);
    }

}
