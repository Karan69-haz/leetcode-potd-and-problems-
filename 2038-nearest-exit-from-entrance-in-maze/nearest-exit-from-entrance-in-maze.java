class Solution {
    public int nearestExit(char[][] maze, int[] entrance) {
        int nr = maze.length;
        int nc = maze[0].length;
        Queue<int[]> q = new LinkedList<>();
        q.offer(new int[]{entrance[0], entrance[1], 0});
        maze [entrance[0]][entrance[1]] = '+';
        int[][] dir = {{0, 1}, {1, 0}, {0, -1}, {-1, 0}};
        while(!q.isEmpty()){
            int[] ele = q.poll();
            int x = ele[0];
            int y = ele[1];
            int steps = ele[2];
            for(int[] cor : dir){
                int row = x + cor[0];
                int col = y + cor[1];
                if(row >= 0 && row < nr && col >= 0 && col < nc && maze[row][col] == '.'){
                    if(row == 0 || row == nr -1 || col == 0 ||col == nc - 1){
                        return steps + 1;
                    }
                    q.offer(new int[]{row, col, steps + 1});
                    maze[row][col] = '+';
                }
            }
        }
        return -1;
       



        
    }
}