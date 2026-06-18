class LinearSearchExample {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5, 6, 7, 0, 6, 7, 9};
        int i = linearsearch(arr, 7);
        if (i == -1) {
            System.out.println("element not found");
        } else {
            System.out.println("element found at index " + i);
        }
    }

    private static int linearsearch(int[] arr, int target) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                return i;
            }
        }
        return -1;
    }
}