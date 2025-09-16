/*
 * Name: Pranav Krishnan
 * EID: PK14097
 */

// Implement your algorithms here
// Methods may be added to this file, but don't remove anything
// Include this file in your final submission

import java.util.ArrayList;

public class Program2 {
    private ArrayList<Student> students;
    private Heap minHeap;

    public Program2(int numStudents) {
        minHeap = new Heap();
        students = new ArrayList<Student>();
    }

    /**
     * Optimized Dijkstra's algorithm
     */
    public int findMinimumStudentCost(Student start, Student dest) {
        if (students.isEmpty() || start == null || dest == null) {
            return -1;
        }

        // Initialize all costs to infinity and set start to 0
        for (Student s : students) {
            s.setminCost(Integer.MAX_VALUE);
        }
        start.setminCost(0);
        
        // Use boolean array for faster visited checking
        boolean[] visited = new boolean[students.size()];
        int visitedCount = 0;

        // Build heap using all students
        minHeap.buildHeap(students);

        // Extract-min until we hit dest or process all reachable nodes
        while (visitedCount < students.size()) {
            Student u = minHeap.extractMin();
            
            if (u == null || u.getminCost() == Integer.MAX_VALUE) {
                break; // No more reachable nodes
            }
            
            int uid = u.getName();
            
            if (visited[uid]) {
                continue;
            }
            
            // Mark as visited
            visited[uid] = true;
            visitedCount++;
            
            // Check if destination reached
            if (u == dest) {
                return u.getminCost();
            }
            
            // Relax edges - only update if cost actually improves
            ArrayList<Student> neighbors = u.getNeighbors();
            ArrayList<Integer> prices = u.getPrices();
            
            for (int i = 0; i < neighbors.size(); i++) {
                Student v = neighbors.get(i);
                
                if (!visited[v.getName()]) {
                    int edgeWeight = prices.get(i);
                    int newCost = u.getminCost() + edgeWeight;
                    
                    // Only update if we found a better path
                    if (newCost < v.getminCost()) {
                        minHeap.changeKey(v, newCost);
                    }
                }
            }
        }

        return dest.getminCost();
    }

    /**
     * Optimized Prim's algorithm for MST
     */
    public int findMinimumClassCost() {
        if (students.isEmpty()) {
            return 0;
        }
        
        // Initialize all students to infinity
        for (Student s : students) {
            s.setminCost(Integer.MAX_VALUE);
        }

        // Start with first student
        Student root = students.get(0);
        root.setminCost(0);
        
        boolean[] inMST = new boolean[students.size()];
        int totalCost = 0;
        int nodesInMST = 0;

        // Build heap
        minHeap.buildHeap(students);
        
        // Process until all nodes are in MST
        while (nodesInMST < students.size()) {
            Student u = minHeap.extractMin();
            
            if (u == null || u.getminCost() == Integer.MAX_VALUE) {
                break; // Graph is disconnected
            }
            
            int uid = u.getName();
            
            if (inMST[uid]) {
                continue;
            }
            
            // Add to MST
            inMST[uid] = true;
            totalCost += u.getminCost();
            nodesInMST++;

            // Update costs of adjacent nodes
            ArrayList<Student> neighbors = u.getNeighbors();
            ArrayList<Integer> prices = u.getPrices();
            
            for (int i = 0; i < neighbors.size(); i++) {
                Student v = neighbors.get(i);
                int edgeWeight = prices.get(i);
                
                // Only update if node not in MST and edge weight is better
                if (!inMST[v.getName()] && edgeWeight < v.getminCost()) {
                    minHeap.changeKey(v, edgeWeight);
                }
            }
        }

        return totalCost;
    }
    //returns edges and prices in a string.
    public String toString() {
        String o = "";
        for (Student v : students) {
            boolean first = true;
            o += "Student ";
            o += v.getName();
            o += " has neighbors ";
            ArrayList<Student> ngbr = v.getNeighbors();
            for (Student n : ngbr) {
                o += first ? n.getName() : ", " + n.getName();
                first = false;
            }
            first = true;
            o += " with prices ";
            ArrayList<Integer> wght = v.getPrices();
            for (Integer i : wght) {
                o += first ? i : ", " + i;
                first = false;
            }
            o += System.getProperty("line.separator");

        }

        return o;
    }

///////////////////////////////////////////////////////////////////////////////
//                           DANGER ZONE                                     //
//                everything below is used for grading                       //
//                      please do not change :)                              //
///////////////////////////////////////////////////////////////////////////////

    public Heap getHeap() {
        return minHeap;
    }

    public ArrayList<Student> getAllstudents() {
        return students;
    }

    // used by Driver class to populate each Student with correct neighbors and corresponding prices
    public void setEdge(Student curr, Student neighbor, Integer price) {
        curr.setNeighborAndPrice(neighbor, price);
    }

    // used by Driver.java and sets students to reference an ArrayList of all Students
    public void setAllNodesArray(ArrayList<Student> x) {
        students = x;
    }
}
