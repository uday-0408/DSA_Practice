import java.util.*;

class Task {
    int userId;
    int taskId;
    int priority;

    public Task(int userId, int taskId, int priority) {
        this.userId = userId;
        this.taskId = taskId;
        this.priority = priority;
    }
}

class TaskManager {
    private Map<Integer, int[]> taskMap; // taskId -> [userId, priority]
    private PriorityQueue<Task> pq;

    public TaskManager(List<List<Integer>> tasks) {
        taskMap = new HashMap<>();
        pq = new PriorityQueue<>((a, b) -> {
            if (b.priority != a.priority) {
                return b.priority - a.priority; // higher priority first
            } else {
                return b.taskId - a.taskId; // higher taskId first
            }
        });

        for (List<Integer> t : tasks) {
            int userId = t.get(0);
            int taskId = t.get(1);
            int priority = t.get(2);
            taskMap.put(taskId, new int[]{userId, priority});
            pq.offer(new Task(userId, taskId, priority));
        }
    }

    public void add(int userId, int taskId, int priority) {
        taskMap.put(taskId, new int[]{userId, priority});
        pq.offer(new Task(userId, taskId, priority));
    }

    public void edit(int taskId, int newPriority) {
        int[] data = taskMap.get(taskId);
        int userId = data[0];
        taskMap.put(taskId, new int[]{userId, newPriority});
        pq.offer(new Task(userId, taskId, newPriority)); // reinsert
    }

    public void rmv(int taskId) {
        taskMap.remove(taskId);
    }

    public int execTop() {
        while (!pq.isEmpty()) {
            Task t = pq.poll();
            if (taskMap.containsKey(t.taskId)) {
                int[] data = taskMap.get(t.taskId);
                if (data[1] == t.priority) { // still valid
                    taskMap.remove(t.taskId);
                    return data[0]; // return userId
                }
            }
        }
        return -1;
    }
}
