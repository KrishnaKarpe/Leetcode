import java.util.Comparator;
import java.util.PriorityQueue;
class Solution11 {
    public int trapRainWater(int[][] hm) {
        int m = hm.length;
        int n = hm[0].length;


        if(m<3 || n<3)return 0;


        PriorityQueue<Cell> pq = new PriorityQueue<>(Comparator.comparingInt(cell -> cell.height));
        boolean[][] visited = new boolean[m][n];

        for(int i=0; i<m; i++){
            pq.offer(new Cell(i,0, hm[i][0]));
            pq.offer(new Cell(i, n-1, hm[i][n-1]));

            visited[i][0]=true;
            visited[i][n-1]=true;


        }



        for(int j=1; j<n-1; j++){
            pq.offer(new Cell(0,j, hm[0][j]));
            pq.offer(new Cell(m-1, j, hm[m-1][j]));

            visited[0][j]=true;
            visited[m-1][j]=true;


        }


        int ans=0;
int[][] dirs = {{1,0}, {-1,0}, {0,1}, {0,-1}};
        while(!pq.isEmpty()){

            Cell cell = pq.poll();

            for(int[] dir: dirs){
                int x = cell.row + dir[0];
                int y = cell.col + dir[1];
        if(x<0 || y<0 || x>=m || y>=n || visited[x][y])continue;
        visited[x][y]=true;
                ans+=Math.max(0, cell.height-hm[x][y]);

                pq.offer(new Cell(x,y,Math.max(cell.height,hm[x][y])));
            }




        }
return ans;

    }
    static class Cell{
        int row, col, height;
        Cell(int row, int col, int height) {
            this.row = row;
            this.col = col;
            this.height = height;
        }
    }
}

public class trappingrainwater2 {
    public static void main(String[] args) {
        Solution11 solution = new Solution11();
        int[][] heightMap = {
           {1,4,3,1,3,2},
           {3,2,1,3,2,4},
           {2,3,3,2,3,1}
        };
        int result = solution.trapRainWater(heightMap);
        System.out.println(result); // Expected output: 4
    }
}
