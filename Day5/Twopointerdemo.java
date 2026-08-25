package Day5;

public class Twopointerdemo {
    public static void main(String[]args){
        int[]arr={10,20,30,40,50};
        int target=40;
        int left=0;
        int right=arr.length-1;
        while(left<right){
            int sum=arr[left]+arr[right];
            if(sum==target){
                System.out.println(arr[left]+"+"+arr[right]+"="+target);
                break;
            }
            if(sum<target){
                left++;

            }else{
                 right--;

            }
        }
    }
}
