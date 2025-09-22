import java.util.ArrayList;

public class Recursion16 {

    static ArrayList<Integer> allIndexes(int arr[],int target,int index){
        if(index>=arr.length){
            return new ArrayList<Integer>();//return empty list
        }

        ArrayList<Integer> ans  = new ArrayList<>();

        if(arr[index]==target){
            ans.add(index);
        }
        ArrayList<Integer> smallAns =  allIndexes(arr, target, index+1);

        ans.addAll(smallAns);

        return ans;
    }
    public static void main(String args[]){
        int arr[] = {1,2,4,4,5,4};
        int target = 4;
        int index = 0;
        ArrayList<Integer> ans = allIndexes(arr, target, index);
        for(Integer i : ans){
            System.out.println(i);
        }
    }
}
