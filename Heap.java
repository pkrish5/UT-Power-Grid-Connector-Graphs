/*
 * Name: Pranav Krishnan
 * EID: PK14097
 */

// Implement your heap here
// Methods may be added to this file, but don't remove anything
// Include this file in your final submission

import java.util.ArrayList;


public class Heap {
    private ArrayList<Student> heapArray;
    private ArrayList<Integer> positionTracker;

    public Heap() {
        heapArray = new ArrayList<Student>();
        positionTracker = new ArrayList<Integer>();
    }

    public void buildHeap(ArrayList<Student> students) {
        heapArray.clear();
        positionTracker.clear();
        
        // Pre-allocate position tracker to avoid dynamic resizing
        int maxStudentId = 0;
        for (Student s : students) {
            maxStudentId = Math.max(maxStudentId, s.getName());
        }
        
        // Initialize position tracker with proper size
        for (int i = 0; i <= maxStudentId; i++) {
            positionTracker.add(-1);
        }
        
        // Copy students and set positions
        for (int i = 0; i < students.size(); i++) {
            Student currentStudent = students.get(i);
            heapArray.add(currentStudent);
            positionTracker.set(currentStudent.getName(), i);
        }
        
        // Heapify
        int startIndexVal = (heapArray.size() / 2) - 1;
        for (int i = startIndexVal; i >= 0; i--) {
            heapifyDown(i);
        }
    }

    // Optimized changeKey - avoid unnecessary bounds checking
    public void changeKey(Student s, int newCost) {
        int studentName = s.getName();
        if (studentName >= positionTracker.size()) {
            return; // Student not in heap
        }
        
        int studentIndex = positionTracker.get(studentName);
        if (studentIndex < 0 || studentIndex >= heapArray.size()) {
            return; // Student not in heap
        }
        
        int previousCost = s.getminCost();
        s.setminCost(newCost);
        
        // Only heapify if cost actually changed
        if (newCost < previousCost) {
            heapifyUp(studentIndex);
        } else if (newCost > previousCost) {
            heapifyDown(studentIndex);
        }
    }

    // Rest of the methods remain the same...
    private void heapifyUp(int currentIndex) {
        while (currentIndex > 0) {
            int parentIndex = (currentIndex - 1) / 2;
            if (isLessThan(currentIndex, parentIndex)) {
                swapNodes(currentIndex, parentIndex);
                currentIndex = parentIndex;
            } else {
                break;
            }
        }
    }
    
    public void heapifyDown(int i) {
        int n = heapArray.size();
        while (true) {
            int min = i;
            int left = 2*i + 1;
            int right = 2*i + 2;
            
            if (left < n && isLessThan(left, min)) {
                min = left;
            }
            if (right < n && isLessThan(right, min)) {
                min = right;
            }
            if (min != i) {
                swapNodes(i, min);
                i = min;
            } else break;
        }
    }
    
    private void swapNodes(int i, int j) {
        Student si = heapArray.get(i), sj = heapArray.get(j);
        heapArray.set(i, sj);
        heapArray.set(j, si);
        positionTracker.set(si.getName(), j);
        positionTracker.set(sj.getName(), i);
    }
    
    private boolean isLessThan(int index1, int index2) {
        Student s1 = heapArray.get(index1);
        Student s2 = heapArray.get(index2);
        
        int cost1 = s1.getminCost();
        int cost2 = s2.getminCost();
        
        if (cost1 < cost2) {
            return true;
        } else if (cost1 > cost2) {
            return false;
        } else {
            return s1.getName() < s2.getName();
        }
    }

    public void insertNode(Student in) {
        heapArray.add(in);
        int idx = heapArray.size() - 1;
        
        // Ensure position tracker is large enough
        while (in.getName() >= positionTracker.size()) {
            positionTracker.add(-1);
        }
        positionTracker.set(in.getName(), idx);
        heapifyUp(idx);
    }

    public Student findMin() {
        return heapArray.isEmpty() ? null : heapArray.get(0);
    }

    public Student extractMin() {
        if (heapArray.isEmpty()) {
            return null;
        }
        Student min = heapArray.get(0);
        int lastVal = heapArray.size() - 1;
        Student last = heapArray.remove(lastVal);

        positionTracker.set(min.getName(), -1);

        if (!heapArray.isEmpty()) {
            heapArray.set(0, last);
            positionTracker.set(last.getName(), 0);
            heapifyDown(0);
        }
        return min;
    }

    public void delete(int index) {
        if (index < 0 || index >= heapArray.size()) {
            return;
        }
    
        Student deleted = heapArray.get(index);
        int lastIndex = heapArray.size() - 1;
        Student last = heapArray.remove(lastIndex);

        positionTracker.set(deleted.getName(), -1);
        if (index < heapArray.size()) {
            heapArray.set(index, last);
            positionTracker.set(last.getName(), index);
            heapifyUp(index);
            heapifyDown(index);
        }
    }

    public String toString() {
        String output = "";
        for (int i = 0; i < heapArray.size(); i++) {
            output += heapArray.get(i).getName() + " ";
        }
        return output;
    }

///////////////////////////////////////////////////////////////////////////////
//                           DANGER ZONE                                     //
//                everything below is used for grading                       //
//                      please do not change :)                              //
///////////////////////////////////////////////////////////////////////////////

    public ArrayList<Student> toArrayList() {
        return heapArray;
    }
}
