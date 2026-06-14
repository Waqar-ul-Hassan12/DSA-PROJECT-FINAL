public class Tab {
    int id;
    String title;
    String status;
    int memory;

    public Tab(int id, String title, int memory) {
        this.id = id;
        this.title = title;
        this.memory = memory;
        this.status = "Loading";
    }

    @Override
    public String toString() {
        return id + " | " + title + " | " + status + " | " + memory + "MB";
    }
}