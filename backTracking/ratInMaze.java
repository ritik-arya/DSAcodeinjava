
import java.util.ArrayList;

public class ratInMaze {
    static int n;
    static ArrayList<String> paths = new ArrayList<>();

    public static void findPath(int[][] maze, int i, int j, boolean[][] visited, String path) {// this is responsible for finding path

        // base case
        if (i == n - 1 && j == n - 1) {
            paths.add(path);
            return;
        }

        // recursive function

        visited[i][j] = true;  // if cell is visited then value of cell is true
        // down -> D
        if (isSafe(maze, i + 1, j, visited)) {
            findPath(maze, i + 1, j, visited, path + "D");
        }

        // UP-> U
        if (isSafe(maze, i - 1, j, visited)) {
            findPath(maze, i - 1, j, visited, path + "U");
        }

        // for Left-> L
        if (isSafe(maze, i, j - 1, visited)) {
            findPath(maze, i, j - 1, visited, path + "L");
        }

        // for the Right -> R
        if (isSafe(maze, i, j + 1, visited)) {
            findPath(maze, i, j + 1, visited, path + "R");
        }

        visited[i][j] = false;// backtracking
    }

    public static boolean isSafe(int maze[][], int i, int j, boolean[][] visited) {// it check of safe mode like 0< i and j<n and equal to 1 and also check visited or not 
        return (i >= 0 && j >= 0 && i < n && j < n && maze[i][j] == 1 && !visited[i][j]);
    }

    public static ArrayList<String> ratInMaze(int[][] maze) {
        n = maze.length;

        paths.clear();
        if (maze[0][0] == 0)// if starting cell 0
            return paths;
        boolean[][] visited = new boolean[n][n];  // this is decleard for visiting if cell visite initialize to true othe wise false
        findPath(maze, 0, 0, visited, "");

        return paths;

    }

    public static void main(String[] args) {  // my initial Rat grid
        int maze[][] = {
                { 1, 1, 0, 0 }, // only 1 is reating path (like open ) 0 is means block the path
                { 0, 1, 0, 0 },// And we can move Top Down left Right
                { 0, 1, 0, 0 },
                { 1, 1, 1, 1 }
        };

        ArrayList<String> result = ratInMaze(maze); // wanted to output int string formate 
        System.out.println(result);
    }

}
