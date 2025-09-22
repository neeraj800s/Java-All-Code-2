public class Array1 {
    public static void main(String[] args) {
        // int arr[][] = new int[5][3];
        int arr [][] = {{56,76,76},{23,45,43},{34,56,23}};
        int arr2[] = {12,23,45};

        System.out.println(arr[0][0]);
        System.out.println(arr[0][1]);
        System.out.println(arr[0][2]);

        // System.out.println(arr[1][0]);
        // System.out.println(arr[1][1]);
        // System.out.println(arr[1][2]);

        // System.out.println(arr[2][0]);
        // System.out.println(arr[2][1]);
        // System.out.println(arr[2][2]);

        // System.out.println(arr.length);

        //traversing through the array
        //using for loop
        //using for each loop
        //while loop

        // for(int i=0;i<3;i++){
        //     System.out.println(arr2[i]);
        // }

        // for(int age:arr2){
        //     System.out.println(age);
        // }


        // int i=0;
        // while(i<3){
        //     System.out.println(arr2[i]);
        //     i++;
        // }

        // for(int i=0;i<3;i++){
        //     for(int j=0;j<3;j++){
        //         System.out.println(arr[i][j]);
        //     }
        // }

        int sum  = 0;
        for(int i=0;i<arr2.length;i++){
            sum += arr2[i];
        }
        System.out.println(sum);

        

    }
}
