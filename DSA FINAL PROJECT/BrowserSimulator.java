import java.util.*;

public class BrowserSimulator {

    LinkedList<Tab> tabs = new LinkedList<>();
    Queue<Tab> renderQueue = new LinkedList<>();
    Stack<Tab> closedTabs = new Stack<>();

    public void openTab(int id, String title, int memory) {
        Tab tab = new Tab(id, title, memory);
        tabs.add(tab);
        renderQueue.add(tab);
        System.out.println("Tab Opened.");
    }

    public void renderPage() {
        if (renderQueue.isEmpty()) {
            System.out.println("No page to render.");
            return;
        }

        Tab tab = renderQueue.poll();
        tab.status = "Rendered";
        System.out.println(tab.title + " Rendered.");
    }

    public void closeTab(int id) {
        Iterator<Tab> it = tabs.iterator();

        while (it.hasNext()) {
            Tab t = it.next();

            if (t.id == id) {
                closedTabs.push(t);
                it.remove();
                System.out.println("Tab Closed.");
                return;
            }
        }

        System.out.println("Tab not found.");
    }

    public void reopenTab() {
        if (closedTabs.isEmpty()) {
            System.out.println("No closed tabs.");
            return;
        }

        Tab t = closedTabs.pop();
        tabs.add(t);
        System.out.println("Tab Reopened.");
    }

    public void displayTabs() {
        if (tabs.isEmpty()) {
            System.out.println("No tabs open.");
            return;
        }

        for (Tab t : tabs) {
            System.out.println(t);
        }
    }

    public void totalMemory() {
        int total = 0;

        for (Tab t : tabs) {
            total += t.memory;
        }

        System.out.println("Total Memory: " + total + " MB");
    }
}