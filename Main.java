

public class Main{
    public static void main(String[] args) {
        int arr[] = {1,2,3,3,5,5,5,5,5,5,8};
        firstAndLastElement(arr,5);

    }
    public static void firstAndLastElement(int arr[],int target){
        //first element
        int left = 0;
        int right= arr.length-1;
        int first = -1;
        while(left<=right){
            int mid = (left+right)/2;
            if(arr[mid] == target){
              first = mid;
              right=mid-1;
            }else if(arr[mid]<target){
             left = mid+1;
            }else{
                right = mid -1;

            }
        }

        //last element logic
         left = 0;
         right= arr.length-1;
        int last = -1;
        while(left<=right){
            int mid = (left+right)/2;
            if(arr[mid] == target){
              last = mid;
              left= mid+1;
            }else if(arr[mid]<target){
             left = mid+1;
            }else{
                right = mid -1;

            }
            
        }
        System.out.println(first + " " + last );
    }
}
//time complexity:O(logn)
//space complexity:O(1)