package app.WithObjects;

import java.util.HashMap;
import java.util.HashSet;

public class Solver {

    public static MazeNode start, goal;
    public static HashMap<MazeNode ,MazeNode> prev = new HashMap<>();

    public static HashSet<HashMap<MazeNode, MazeNode>> startSolvingMaze(MazeNode[][] mazeNodes) {
        start = mazeNodes[0][0];
        goal = mazeNodes[5][5];
        prev.clear();               // reset state so the solver can be run more than once
        prev.put(start, null);
        HashSet<HashMap<MazeNode, MazeNode>> solutions = solveMaze(start);
        if (solutions.isEmpty()) System.out.println("no solution");
        else System.out.println(solutions.size() + " solution(s) found");
        return solutions;
    }

    static public HashSet<HashMap<MazeNode, MazeNode>> solveMaze(MazeNode currentNode) {
        HashSet<HashMap<MazeNode, MazeNode>> solutions = new HashSet<>();

        if (currentNode == goal) {
            solutions.add(new HashMap<>(prev));   // snapshot
            return solutions;
        }

        for (MazeNode node : currentNode.getNeighbors()) {
            if (!prev.containsKey(node)) {
                prev.put(node, currentNode);      // remember where we came from
                solutions.addAll(solveMaze(node)); // keep the child's results
                prev.remove(node);                 // backtrack
            }
        }
        return solutions;
    }

}
