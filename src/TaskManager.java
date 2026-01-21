import java.util.PriorityQueue;

// 1. Task class with name and integer priority
class Task implements Comparable<Task> { // 2. Implement Comparable
    String name;
    int priority;

    Task(String name, int priority) {
        this.name = name;
        this.priority = priority;
    }

    // 2. Sorting logic: lower number = higher priority
    @Override
    public int compareTo(Task other) {
        return this.priority - other.priority;
    }

    @Override
    public String toString() {
        return name + " (Priority " + priority + ")";
    }
}

public class TaskManager {
    public static void main(String[] args) {
        // 3. Create a PriorityQueue of Task objects
        PriorityQueue<Task> queue = new PriorityQueue<>();

        // 4. Add tasks with different priorities
        queue.add(new Task("Clean Room", 3));
        queue.add(new Task("Pay Bills", 1));
        queue.add(new Task("Watch TV", 5));

        // 5. Use a while loop to poll and print
        while (!queue.isEmpty()) {
            System.out.println(queue.poll());
        }
    }
}

