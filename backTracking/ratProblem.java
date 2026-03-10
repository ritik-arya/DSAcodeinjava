public class ratProblem {
    static int count=0;
    public static int totalPath( int maze[][],int i, int j, int n, int m) {
        // base case
        if (i == n - 1 && j == m - 1) {
            count++;
            return 1;
        } else if (n == i || m == j) {
            return 0;
        }

        // recursive function
        if(maze[i][j]==0){
            return 0;
        }
        // down side
        int w1 = totalPath(maze, i, j + 1, n, m);
        // right side
        int w2 = totalPath(maze,i + 1, j, n, m);
        return w1 + w2;
    }
    
    public static void  print(int maze[][]){
        for (int i = 0; i < maze.length; i++) {
            for (int j = 0; j < maze[0].length; j++) {
                System.out.print(maze[i][j]+"  ");
                
            }
            System.out.println();
            
        }
    }

    public static void main(String[] args) {
        int maze[][] = {
                { 1, 0, 0, 0 },
                { 1, 1, 0, 1 },
                { 0, 1, 0, 0 },
                { 1, 1, 1, 1 }
        };
       int Tway= totalPath(maze, 0, 0, maze.length, maze[0].length);
       System.out.println(count);
       System.out.println(Tway);
        
    }

}
