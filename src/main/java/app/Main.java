package app;


import app.WithObjects.Maze;
import app.WithObjects.MazeNode;
import app.WithObjects.Solver;
import app.mainTask.MazeExercise;

import java.util.HashMap;
import java.util.HashSet;

public class Main {
    static void main() {
        System.out.println("creating maze");
        MazeNode[][] mazeNodes = Maze.buildMaze();

        for (MazeNode[] row : mazeNodes) {
            for (MazeNode node : row) {
                System.out.print(node == null ? "# " : ". ");
            }
            System.out.println();
        }

        System.out.println("=== Part 1: assignment version (int[][] path, first solution) ===");
        MazeExercise.main(new String[0]);

        System.out.println();
        System.out.println("=== Part 2: extension (graph of MazeNodes, all solutions) ===");
        HashSet<HashMap<MazeNode, MazeNode>> solutions = Solver.startSolvingMaze(mazeNodes);
        SolutionPrinter.printSolutions(mazeNodes, solutions, Solver.goal);

    }
}
