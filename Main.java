import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ToDoList myList = new ToDoList();
        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n1. Add task");
            System.out.println("2. Delete task");
            System.out.println("3. View all tasks");
            System.out.println("4. Search task");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            choice = scanner.nextInt();
            scanner.nextLine(); // clear the newline

            switch (choice) {
                case 1:
                    System.out.print("Enter task title: ");
                    String newTask = scanner.nextLine();
                    myList.addTask(newTask);
                    break;
                case 2:
                    System.out.print("Enter task title to delete: ");
                    String deleteTask = scanner.nextLine();
                    myList.deleteTask(deleteTask);
                    break;
                case 3:
                    myList.printTasks();
                    break;
                case 4:
                    System.out.print("Enter task title to search: ");
                    String searchTask = scanner.nextLine();
                    if (myList.contains(searchTask)) {
                        System.out.println("\nTask found!");
                    } else {
                        System.out.println("\nTask not found.");
                    }
                    break;
                case 5:
                    System.out.println("\nGoodbye!");
                    break;
                default:
                    System.out.println("\nInvalid choice. Try again.");
            }

        } while (choice != 5);

        scanner.close();
    }
}