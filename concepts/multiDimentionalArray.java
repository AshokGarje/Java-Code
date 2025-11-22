public class multiDimentionalArray {
    public static void main(String[] args){
        /* 
        //2D array
        int nums[][] = new int[3][4];

        for(int i = 0; i<3;i++){
            for(int j = 0;j<4;j++){
                nums[i][j] = (int)(Math.random() * 10);
            }
        }
        */

        /*
        //jagged array
        int nums[][] = new int[3][];

        nums[0] = new int[3];
        nums[1] = new int[4];
        nums[2] = new int[2];

        for(int i = 0;i<nums.length;i++){
            for(int j = 0;j<nums[i].length;j++){
                nums[i][j] = (int)(Math.random() * 10);
            }
        }
        */

        // for(int n[]:nums){
        //     for(int m:n){
        //         System.out.print(m + " ");
        //     }
        //     System.out.println();
        // }


        //3D array
        int nums[][][] = new int[3][3][3];

        for(int i = 0;i<nums.length;i++){
            for(int j = 0;j<nums[i].length;j++){
                for(int k = 0;k<nums[i][j].length;k++){
                    nums[i][j][k] = (int)(Math.random() * 10);
                }
            }
        }

        for(int n[][]:nums){
            for(int m[]:n){
                for(int e:m){
                    System.out.print(e + " ");
                }
                System.out.println();
            }
            System.out.println();
        }
    }
}
