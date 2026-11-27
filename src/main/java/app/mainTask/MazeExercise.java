package app.mainTask;

/**
 * Backtracking solution that follows the assignment literally:
 * - int[][] path is used both to remember visited cells and to print the solution
 * - every check is done inside solveMaze for each step
 * - directions are tried in the order: down, right, up, left
 */
public class MazeExercise {

    static final int N = 6;

    // down, right, up, left
    static final int[][] DIRECTIONS = {{1, 0}, {0, 1}, {-1, 0}, {0, -1}};
    static final String[] DIRECTION_NAMES = {"down", "right", "up", "left"};

    // set to false to hide the call-stack trace
    static boolean trace = true;

    public static void main(String[] args) {
        int[][] maze = {
                {1, 0, 1, 1, 1, 0},
                {1, 1, 1, 0, 1, 0},
                {0, 0, 1, 0, 1, 1},
                {0, 1, 1, 1, 0, 1},
                {0, 1, 0, 0, 0, 1},
                {0, 1, 1, 1, 1, 1}
        };
        run(maze);
    }

    public static boolean run(int[][] maze) {
        int[][] path = new int[maze.length][maze[0].length];

        System.out.println("Call stack:");
        boolean solved = solveMaze(maze, 0, 0, path, 1, 0);
        System.out.println();

        if (solved) {
            System.out.println("Solution found (numbers show the step order):");
            printPath(maze, path);
        } else {
            System.out.println("No solution");
        }
        return solved;
    }

    /**
     * @param step  the step number this cell gets if it becomes part of the path (also the value stored in path)
     * @param depth recursion depth, only used for indenting the call-stack trace
     */
    public static boolean solveMaze(int[][] maze, int row, int col, int[][] path, int step, int depth) {
        String indent = "|  ".repeat(depth);
        log(indent + "solveMaze(" + row + "," + col + ")");

        // 1. outside the maze?
        if (row < 0 || row >= maze.length || col < 0 || col >= maze[0].length) {
            log(indent + "   x out of bounds");
            return false;
        }
        // 2. wall?
        if (maze[row][col] != 1) {
            log(indent + "   x wall");
            return false;
        }
        // 3. already part of the current path?
        if (path[row][col] != 0) {
            log(indent + "   x already on path");
            return false;
        }

        // 4. mark the cell as part of the path
        path[row][col] = step;

        // 5. goal reached? (the assignment says == 3, but the maze contains no 3 - the goal is the bottom-right corner)
        if (row == maze.length - 1 && col == maze[0].length - 1) {
            log(indent + "   * GOAL reached in " + (step - 1) + " steps");
            return true;
        }

        // 6. try the four directions one at a time
        for (int i = 0; i < DIRECTIONS.length; i++) {
            int nextRow = row + DIRECTIONS[i][0];
            int nextCol = col + DIRECTIONS[i][1];
            log(indent + "   try " + DIRECTION_NAMES[i]);
            if (solveMaze(maze, nextRow, nextCol, path, step + 1, depth + 1)) {
                return true;
            }
        }

        // 7. no direction worked: backtrack and remove the cell from the path
        path[row][col] = 0;
        log(indent + "   <- dead end, backtrack from (" + row + "," + col + ")");
        return false;
    }

    // '#' = wall, '.' = open but not on the path, number = step on the path
    public static void printPath(int[][] maze, int[][] path) {
        for (int r = 0; r < maze.length; r++) {
            StringBuilder sb = new StringBuilder();
            for (int c = 0; c < maze[0].length; c++) {
                if (maze[r][c] != 1) sb.append("  #");
                else if (path[r][c] == 0) sb.append("  .");
                else sb.append(String.format("%3d", path[r][c]));
            }
            System.out.println(sb);
        }
    }

    private static void log(String line) {
        if (trace) System.out.println(line);
    }
}
