class Pair
{
    int row;
    int col;
    int unit;
    Pair(int row, int col, int unit)
    {
        this.row = row;
        this.col = col;
        this.unit = unit;
    }
}

class Solution {
    public int[][] updateMatrix(int[][] mat) {
        int m = mat.length;
        int n = mat[0].length;

        int[][] vis = new int[m][n];
        int[][] dis = new int[m][n];

        Queue<Pair> q = new LinkedList<Pair>();

        for(int i = 0; i<m; i++)
        {
            for(int j = 0; j<n; j++)
            {
                if(mat[i][j] == 0)
                {
                    q.offer(new Pair(i,j,0));
                    vis[i][j] = 1;
                }
            }
        }
        BFS(mat,vis,dis,m,n,q);

        return dis;
    }

    public void BFS(int[][] mat, int[][] vis, int[][] dis, int m , int n, Queue<Pair> q)
    {
        int []dr = {-1,0,1,0};
        int []dc = {0,1,0,-1};

        while(!q.isEmpty())
        {
            Pair curr = q.poll();
            int currRow = curr.row;
            int currCol = curr.col;
            int currDis = curr.unit;

            dis[currRow][currCol] = currDis;

            for(int i = 0; i<4; i++)
            {
                int nr = currRow + dr[i];
                int nc = currCol + dc[i];

                if(nr >= 0 && nr < m && nc >= 0 && nc < n && vis[nr][nc] != 1 )
                {
                    q.add(new Pair(nr, nc, currDis+1));
                    vis[nr][nc] = 1;
                }
            }
        }
    } 
}