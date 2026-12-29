class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
        if (matrix.length == 0 || matrix[0].length == 0) {
            return new ArrayList<>();
        }
        List<Integer> order = new ArrayList<>();
        int top = 0;
        int bot = matrix.length - 1;
        int l = 0;
        int r = matrix[0].length - 1;
        while (top <= bot && l <= r) {
            for (int i = l; i <= r; i++) {
                order.add(matrix[top][i]);
            }
            top++;
            for (int i = top; i <= bot; i++) {
                order.add(matrix[i][r]);
            }
            r--;
            if (top <= bot) {
                for (int i = r; i >= l; i--) {
                    order.add(matrix[bot][i]);
                }
                bot--;
            }
            if (l <= r) {
                for (int i = bot; i >= top; i--) {
                    order.add(matrix[i][l]);
                }
                l++;
            }
        }
        return order;
    }
}
