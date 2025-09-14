public class twoDArray {
    public static void main(String[] args){

        int[][] a = {
                {1, 2, 3},
                {4, 5, 1}
        };
        int[][] b = {
                {4, 3, 2},
                {1, 0, 4}
        };

//        addition
        int[][] addMatrix = new int[2][3];
        for(int i = 0; i < a.length; i++) {
            for (int j = 0; j < a[0].length; j++) {
                addMatrix[i][j] = a[i][j] + b[i][j];
            }
        }

        System.out.println("Addition of Matrix:");
        for(int i = 0; i < addMatrix.length; i++) {
            for (int j = 0; j < addMatrix[0].length; j++) {
                System.out.print(addMatrix[i][j] + " ");
            }
            System.out.println();
        }

//        subtraction
        int[][] c = {
                {8, 11, 10},
                {9, 8, 16}
        };
        int[][] d = {
                {4, 3, 2},
                {1, 0, 4}
        };

        int[][] subMatrix = new int[2][3];

        for (int i =0; i < a.length; i++){
            for(int j=0; j< a[0].length; j++){
               subMatrix[i][j] = c[i][j] - d[i][j];
            }
        };


        System.out.println("Matrix Subtraction:");
        for(int i = 0; i < subMatrix.length; i++) {
            for (int j = 0; j < subMatrix[0].length; j++) {
                System.out.print(subMatrix[i][j] + " ");
            }
            System.out.println();
        }

//        multiplication

        int[][] mulMatrix = new int[2][3];
        for(int i = 0; i < a.length; i++) {
            for (int j = 0; j < a[0].length; j++) {
                mulMatrix[i][j] = a[i][j] * b[i][j];
            }
        }

        System.out.println("Multiplication of Matrix:");
        for(int i = 0; i < mulMatrix.length; i++) {
            for (int j = 0; j < mulMatrix[0].length; j++) {
                System.out.print(mulMatrix[i][j] + " ");
            }
            System.out.println();
        }

//        division
        int[][] divMatrix = new int[2][3];

        for(int i =0; i < divMatrix.length; i++){
            for(int j =0; j < divMatrix[0].length; j++){
                if(d[i][j] != 0) {
                    divMatrix[i][j] = c[i][j] / d[i][j];
                } else {
                    divMatrix[i][j] = 0;
                }
            }
        }
        System.out.println("Division of Matrix: ");
        for (int i = 0; i < divMatrix.length; i++){
            for(int j= 0; j < divMatrix[0].length; j++){
                System.out.print(divMatrix[i][j] + " ");
            }
            System.out.println();
        }

//        remainder
        int[][] remMatrix = new int[2][3];

        for(int i =0; i < remMatrix.length; i++){
            for(int j =0; j < remMatrix[0].length; j++){
                if(d[i][j] != 0) {
                    remMatrix[i][j] = c[i][j] % d[i][j];
                } else {
                    remMatrix[i][j] = 0;
                }
            }
        }

        System.out.println("Remainder of Matrix: ");
        for (int i = 0; i < remMatrix.length; i++){
            for(int j= 0; j < remMatrix[0].length; j++){
                System.out.print(remMatrix[i][j] + " ");
            }
            System.out.println();
        }


    }
}
