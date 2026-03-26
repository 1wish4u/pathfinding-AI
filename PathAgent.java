package path.agent;

import java.awt.Point;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.PriorityQueue;

import path.PathFinderApp;
import path.level.Level;
//fvalue matters in here

//configured w comparater 


/**
 * in Greedy Best First Search, we only need to modify node prioritization with
 * a priority queue instead of a regular queue. 
 * 
 * Unlike the FIFO queue we used in breadth
 * we use Fvalue as it is crucial 
 * 
 * New function "Heuristic" which is used to determine the distance from our goal.
 * 
 */
public class GreedyBestFirstSearch extends PathAgent{

	public GreedyBestFirstSearch(Level lvl) {
		super(lvl);
	}

	@Override
	public List<Point> findPath() {
		assert start != null;
		assert goal!= null;
		
		
		//based on heuristic distance 
		PriorityQueue<Node>fringe = new PriorityQueue<>((n1,n2) -> Double.compare(n1.getFval(), n2.getFval()));
		HashSet<Point>visited = new HashSet<>();
		
		//initializing root node, where the search will start
		Node root = new Node(start,null,null);
		root.setFval(heuristic(start,goal));
		
		fringe.add(root);
		visited.add(start);
		
		while(!fringe.isEmpty()) {
			Node current = fringe.poll();
			
			//trouble shoot
			System.out.println("Current =" +current.getState());
			
			//verify if we are at our current goal
			if(current.getState().equals(goal)) {
				System.out.println("Goal found = " + goal);
				path = pathFromNode(current);//found
				return path;
			}
			
			
			//N,S,E,W actions 
			for (Action action : Action.values()) {
                Point neighbor = getNeighbor(current.getState(), action); //create neighbor 

                
                //if loop makes sure neighbor node is valid, not inside anything on the GUI 
                if (neighbor != null && !visited.contains(neighbor) && level.isValid(neighbor)) {
                    System.out.println(neighbor);
                    visited.add(neighbor);
                    
                    Node child = new Node(neighbor, current, action);
                    child.setFval(heuristic(neighbor, goal)); // heuristic priority 
                    
                    current.getChildren().add(child);
                    fringe.add(child);
                }
		
			}
		}
		System.out.println("empty");
		return Collections.emptyList();
	}
	
	/**
	 * this function simply estimates the distance to the goal 
	 * @param p1
	 * @param p2
	 * @return
	 */
	
	private double heuristic(Point p1,Point p2) {
		return Math.abs(p1.x-p2.x)+ Math.abs(p1.y - p2.y);
	}
	
	
	/**
	 * this function helps determine the next point from the current action 
	 * @param state
	 * @param action
	 * @return
	 */
	
	private Point getNeighbor(Point state, Action action) {
        int x = state.x;
        int y = state.y;

        switch (action) {
            case N: return new Point(x, y - PathFinderApp.STRIDE);
            case S: return new Point(x, y + PathFinderApp.STRIDE);
            case E: return new Point(x + PathFinderApp.STRIDE, y);
            case W: return new Point(x - PathFinderApp.STRIDE, y);
            default: return null;
        }
    }
	
	@Override
	public String toString() {
		return "Greedy Best First Agent";
	}

}
