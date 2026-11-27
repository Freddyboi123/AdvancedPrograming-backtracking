package app;

import app.WithObjects.MazeNode;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class SolutionPrinter {

    // Walks the prev-map backwards from goal to start and returns the path start -> goal
    public static List<MazeNode> buildPath(Map<MazeNode, MazeNode> prev, MazeNode goal) {
        List<MazeNode> path = new ArrayList<>();
        for (MazeNode node = goal; node != null; node = prev.get(node)) {
            path.add(node);
        }
        Collections.reverse(path);
        return path;
    }

    public static void printSolutions(MazeNode[][] mazeNodes, Set<? extends Map<MazeNode, MazeNode>> solutions, MazeNode goal) {
        int i = 1;
        for (Map<MazeNode, MazeNode> prev : solutions) {
            List<MazeNode> path = buildPath(prev, goal);
            System.out.println("Solution " + i++ + " (" + (path.size() - 1) + " steps):");
            printGrid(mazeNodes, path);
            printCoordinates(path);
            System.out.println();
        }
    }

    // '#' = wall, '.' = open, '*' = path, 'S' = start, 'G' = goal
    public static void printGrid(MazeNode[][] mazeNodes, List<MazeNode> path) {
        Set<MazeNode> onPath = new HashSet<>(path);
        MazeNode start = path.get(0);
        MazeNode goal = path.get(path.size() - 1);

        for (MazeNode[] row : mazeNodes) {
            StringBuilder sb = new StringBuilder();
            for (MazeNode node : row) {
                char ch;
                if (node == null) ch = '#';
                else if (node == start) ch = 'S';
                else if (node == goal) ch = 'G';
                else if (onPath.contains(node)) ch = '*';
                else ch = '.';
                sb.append(ch).append(' ');
            }
            System.out.println(sb);
        }
    }

    public static void printCoordinates(List<MazeNode> path) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < path.size(); i++) {
            MazeNode n = path.get(i);
            if (i > 0) sb.append(" -> ");
            sb.append('(').append(n.getRow()).append(',').append(n.getCol()).append(')');
        }
        System.out.println(sb);
    }
}
