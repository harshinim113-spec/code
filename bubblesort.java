 class bubblesort {
    public static void main(String[] args) {
        int[] arr = {90,45,23,12,34,78};
        int n = arr.length;
        int swap=0;

        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    swap++;
                }
            }
        }

        System.out.println("Sorted array:");
        for (int x : arr) {
            System.out.print(x + " ");
        }
        System.out.println("swap"+swap);
    }
}

    

