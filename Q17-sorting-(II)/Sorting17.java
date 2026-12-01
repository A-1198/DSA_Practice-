import java.util.*;

public class Sorting17 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int arr[] = new int[n];
        for(int i=0;i<n;i++) {  
            arr[i] = sc.nextInt();
        }
        //MergeSort(arr, 0, arr.length-1);
        QuickSort(arr, 0, arr.length-1);
        System.out.println(Arrays.toString(arr));
        sc.close();
    }

    static void MergeSort(int arr[], int left, int right) {
        if(left < right) {
            int mid = (left + right) / 2;
            MergeSort(arr, left, mid);
            MergeSort(arr, mid + 1, right);
            Merge(arr, left, mid, right);
        }
    }

    static void Merge (int arr[],int low,int mid,int high) {
        int left = low;
        int right = mid + 1;
        int temp[] = new int[high - low + 1];
        int k=0;
        while(left<=mid && right<=high) { 
            if(arr[left]<=arr[right]) { 
                temp[k]=arr[left];
                left++;
            } else {
                temp[k]=arr[right]; 
                right++;
            }
            k++;
        }

        while(left<=mid) { 
            temp[k]=arr[left];
            left++;
            k++;
        }

        while(right<=high) { 
            temp[k]=arr[right];
            right++;
            k++;
        }

        for(int i=low;i<=high;i++) {
            arr[i]=temp[i-low];
        }
    }




    static void QuickSort(int arr[], int low, int high) {
        if(low < high) {
            int pivotIndex = Partition(arr, low, high);
            QuickSort(arr, low, pivotIndex - 1);
            QuickSort(arr, pivotIndex + 1, high);
        }
    }

    static int Partition(int arr[],int low, int high) {
        int pivot = arr[low];
        int i = low;
        int j = high;
        while(i < j) {
            while(i < high && arr[i] <= pivot) {
                i++;
            }
            while(j > low && arr[j] > pivot) {
                j--;
            }
            if(i < j) {
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }
        int t = arr[low];
        arr[low] = arr[j];
        arr[j] = t;
        return j;
    }
}