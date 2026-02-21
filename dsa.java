/*import java.util.Scanner;
public class dsa{
    public static void main(String[] args) {
    int[] arr = {7,8,3,4,22,56,88,99,66,77};
    Scanner sc = new Scanner(System.in);
    System.out.println("enter the lement");
    int target = sc.nextInt();
    int ans = binarysearch(target,arr);
    System.out.println("found at index "+ ans);
    
    }
  static int binarysearch(int targ,int arr[]){
    int high,low,mid;
    low=0;
    high=arr.length;
    mid=(high+low)/2;
    int i=0;
    while(i<=arr.length){
        if(arr[mid]==targ){
           return mid;
        }
        if(targ<arr[mid]){
            high=mid;
            mid=(high+low)/2;
        }
        if(targ>arr[mid]){
            low=mid;
            mid=(low+mid)/2;
        }
    }
    return -1;
  }
}*/ 


