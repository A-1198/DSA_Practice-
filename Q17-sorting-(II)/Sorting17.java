import java.util.*;

public class Sorting17 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int arr[] = new int[n];
        for(int i=0;i<n;i++) {  
            arr[i] = sc.nextInt();
        }
        MergeSort(arr, 0, arr.length-1);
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
}