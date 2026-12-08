class Solution {
    public List<Integer> luckyNumbers(int[][] matrix) {
        int[] rowMin = new int[matrix.length];
        int[] colMax = new int[matrix[0].length];
        ArrayList<Integer> res = new ArrayList<>();

        for (int i = 0; i < matrix.length; i++) {
             int min = matrix[i][0];
          for (int j = 0; j < matrix[0].length; j++) {
            if (matrix[i][j] < min) {
                min = matrix[i][j];
            }
          }
           rowMin[i] = min;
       }

       for (int j = 0; j < matrix[0].length; j++) {
        int max = matrix[0][j];
        for (int i = 0; i < matrix.length; i++) {
           if (matrix[i][j] > max) {
               max = matrix[i][j];
            }
         }
         colMax[j] = max;
       }

       for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[0].length; j++) {
                if (matrix[i][j] == rowMin[i] && matrix[i][j] == colMax[j]) {
                    res.add(matrix[i][j]);
                }
            }
        }
     return res;

    }
}