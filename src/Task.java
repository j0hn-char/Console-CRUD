public class Task {
    private int id;
    private String name;
    private boolean is_done;

    public Task(String name, boolean is_done) {
        this.name = name;
        this.is_done = is_done;
    }

    public Task(int id, String name, boolean is_done) {
        this.id = id;
        this.name = name;
        this.is_done = is_done;
    }

    public void printTask() {
        System.out.printf("%s%10s", this.name, this.is_done ? "Done" : "");
    }
}
