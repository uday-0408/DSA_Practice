
class Q1 {

    public int maxContainers(int n, int w, int maxWeight) {
        int total_shell = n * n;
        int max_containers = 0;
        if (total_shell * w > maxWeight) {
            max_containers = maxWeight / w;
        } else {
            max_containers = total_shell;
        }
        return max_containers;
    }

    public static void main(String[] args) {
        Q1 q1 = new Q1();
        // System.out.println(15 / 4);
        System.out.println(q1.maxContainers(3, 2, 10));
    }
}
