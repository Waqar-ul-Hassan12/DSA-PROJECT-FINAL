import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        BrowserSimulator browser = new BrowserSimulator();
        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n===== Browser Rendering & Tab Management Simulator =====");
            System.out.println("1. Open Tab");
            System.out.println("2. Close Tab");
            System.out.println("3. Reopen Tab");
            System.out.println("4. Render Page");
            System.out.println("5. Display Tabs");
            System.out.println("6. Total Memory");
            System.out.println("7. Exit");

            System.out.print("Choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Tab ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Title: ");
                    String title = sc.nextLine();

                    System.out.print("Memory(MB): ");
                    int memory = sc.nextInt();

                    browser.openTab(id, title, memory);
                    break;

                case 2:
                    System.out.print("Enter Tab ID: ");
                    browser.closeTab(sc.nextInt());
                    break;

                case 3:
                    browser.reopenTab();
                    break;

                case 4:
                    browser.renderPage();
                    break;

                case 5:
                    browser.displayTabs();
                    break;

                case 6:
                    browser.totalMemory();
                    break;

                case 7:
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice");
            }
        }
    }
}