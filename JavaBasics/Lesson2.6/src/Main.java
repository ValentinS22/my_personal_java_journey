public class Main {
    public static void main(String[] args) {
        int[][] testPeFive = {{1, 2, 3}, {10, 20, 30}};
        int[] testPeFiveTotals = columnTotals(testPeFive);
        for(int x: testPeFiveTotals) {
            System.out.println(x);
        }

        int[][] testPeNine = {{1, 5}, {5, 2, 8}, {7, 5}};
        boolean peNineResult = everyRowContains(testPeNine, 2);
        System.out.println("peNineResult: " + peNineResult);
    }

    static void peOne() {
        /*
            create
            1 2 3
            4 5 6
         */
        int[][] matrix = {{1,2,3}, {4,5,6}};
    }

    static void peFour() {
        // Use nested indexed loops to print every value in a 2D array.
        int[][] matrix = {{10, 20, 30}, {40, 50, 60}};

        for(int i=0; i < matrix.length; i++) {
            for(int j=0; j <matrix[i].length; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }
    }

    /*
        peFive
        It returns a new array with the total of every column.
        Assume a rectangular array with at least one row.
     */
    static int[] columnTotals(int[][] values) {
        int columnLength = values[0].length;
        int[] totals = new int[columnLength];
        for(int i=0; i < columnLength; i++) {
            for(int j=0; j < values.length; j++) {
                totals[i] += values[j][i];
            }
        }
        return totals;
    }

    /*
        peNine
        It returns true only if every row contains target at least once.
     */
    static boolean everyRowContains(int[][] values, int target) {
        boolean[] rowsContainingTarget = new boolean[values.length];
        for(int row=0; row < values.length; row++) {
            for(int cell: values[row]) {
                if(cell == target) {
                    rowsContainingTarget[row] = true;
                }
            }
        }
        boolean anyRowFalse = false;
        for(boolean rowResult : rowsContainingTarget) {
            if(!rowResult) {
                anyRowFalse = true;
                break;
            }
        }
        return !anyRowFalse;
    }
}
