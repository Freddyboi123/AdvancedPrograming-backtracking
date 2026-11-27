package app;

import java.util.HashMap;
import java.util.HashSet;

public class Solver {

    public static MazeNode start = new MazeNode(0,0) , goal = new MazeNode(6,6);
    public static HashSet<MazeNode> visited = new HashSet<>();
    public static HashMap<MazeNode ,MazeNode> prev = new HashMap<>();

    public static void startSolvingMaze(MazeNode[][] mazeNodes){
        solveMaze(start);

    }

    static public MazeNode solveMaze(MazeNode currentNode){

        if (currentNode == goal){
            
        }

        for (MazeNode node: currentNode.getNeighbors()){
            if(!prev.containsKey(node)){
                solveMaze(node);
                prev.remove(node);
            }

        }
    }

}
