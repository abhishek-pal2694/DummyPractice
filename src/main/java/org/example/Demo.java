package org.example;

import java.util.*;

public class Demo {

    // Matrix : [7, 1, 6, 8, 3]
    //          [4, 0, 2, 0, 1]
    //          [6, 9, 0, 7, 8]
    //          [3, 1, 2, 4, 5]
    //When come across a zero, we need to mark entire row and column as zero

    public static void main(String[] args) {

        int[][] matrix = {{7,1,6,8,3},{4,0,2,0,1},{6,9,0,7,8},{3,1,2,4,5}};

        Map<Integer, int[]> rowMap = new HashMap<>();
        Map<Integer, int[]> colMap = new HashMap<>();

        for(int i = 0; i< matrix.length; i++){
            rowMap.putIfAbsent(i,matrix[i]);
        }


        for(int j=0; j<matrix.length; j++){
            int[] colS = new int[matrix.length];
            for(int k=0; k< matrix.length; k++){
                colS[k] = matrix[k][j];
            }
            colMap.put(j,colS);
        }

        for(int row=0; row<matrix.length; row++){
            for(int col=0; col<matrix.length; col++){
                if(matrix[row][col]==0){
                    int[] resRow = rowMap.get(row);
                    int[] resCol = colMap.get(col);
                    Arrays.fill(resRow, 0);
                    Arrays.fill(resCol, 0);

                }
            }
        }
    }


}
