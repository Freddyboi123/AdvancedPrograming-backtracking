package app.WithObjects;


public class Maze {
    static final int ROWS = 6, COLS = 6;
    // down, right, up, left (the order required by the assignment)
    static int[][] directions = {{1,0},{0,1},{-1,0},{0,-1}};

    static public MazeNode[][] buildMaze(){
        int[][] maze = {
                {1, 0, 1, 1, 1, 0},
                {1, 1, 1, 0, 1, 0},
                {0, 0, 1, 0, 1, 1},
                {0, 1, 1, 1, 0, 1},
                {0, 1, 0, 0, 0, 1},
                {0, 1, 1, 1, 1, 1}
        };
        MazeNode[][] mazeNodes = buildMazeNodes(maze);
        addNeighbors(mazeNodes);





        return mazeNodes;
    }

    public static  void addNeighbors(MazeNode[][] mazeNodes){
        for (int r = 0; r < ROWS ; r++){
            for (int c = 0 ; c < COLS ; c++){
                if (mazeNodes[r][c] == null) continue;
                for(int[]d:directions){
                    int nr = r + d[0], nc = c + d[1];
                    if(nr >= 0 && nr < ROWS && nc >= 0 && nc < COLS && mazeNodes[nr][nc] != null){
                        mazeNodes[r][c].addNeighbor(mazeNodes[nr][nc]);
                    }
                }
            }
        }

    }

    public static MazeNode[][] buildMazeNodes(int[][] maze ){

        MazeNode[][] mazeNodes =new MazeNode[ROWS][COLS];
        for( int r = 0; r < ROWS; r++){
            for( int c = 0; c < COLS; c++){
                if(maze[r][c] == 1){
                    mazeNodes[r][c]= new MazeNode(r,c);
                }
            }
        }

        return mazeNodes;
    }
}
