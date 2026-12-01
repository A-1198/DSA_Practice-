import java.util.*;

public class ArrayBasics19 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int arr[] = new int[n];
        for(int i=0;i<n;i++) {
            arr[i]=sc.nextInt();
        }
        Largest(arr);
        Secondlargest(arr);
        isSorted(arr);
        removeDuplicates(arr);
    }

static void Largest(int arr[]) {
    int largest = arr[0];
    for(int i=1;i<arr.length;i++) {
        if(arr[i]>largest) {
            largest = arr[i];
        }
    }
    System.out.println("largest is :" + largest);
}

static void Secondlargest(int arr[]) {
    int largest = arr[0];
    int slargest = -1;
    for(int i=1;i<arr.length;i++) {
        if(arr[i]>largest) {
            slargest = largest;
            largest = arr[i];
        }
        else if(arr[i]!=largest && arr[i]>slargest) {
            slargest = arr[i];
        }
    }
    System.out.println("Second largest is " + slargest);
}

static void isSorted(int arr[]) {
    int flag=0;
    for(int i=0;i<arr.length-1;i++) {
        if(arr[i]>arr[i+1]) {
          flag=1;
          break;
        }
    }
    if(flag==0) { 
        System.out.println("Sorted");
     } else 
        { 
       System.out.println("Not sorted");
     }
}

static void removeDuplicates(int arr[]) {
    if (arr.length == 0) {
        System.out.println("Unique element count is : 0");
        return;
    }

    int i = 0;
    for (int j = 1; j < arr.length; j++) {
        if (arr[j] != arr[i]) {
            arr[++i] = arr[j];
        }
    }

    System.out.println("Unique element count is : " + (i + 1));
}
}
