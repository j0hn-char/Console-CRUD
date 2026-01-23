import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        TodoTable.createTable();
        Scanner scanner = new Scanner(System.in);

        while(true) {
            System.out.println("""
                1. Add new task
                2. View TODO list
                3. Check off / Uncheck task
                4. Delete task
                0. Exit
                """);
            
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter new task: ");
                    String task_name = scanner.nextLine();

                    TodoDAO.addTask(new Task(task_name, false));
                    break;
                case 2:
                    System.out.println("-----------------------------------------");
                    TodoDAO.getAllTasks().forEach(task -> 
                        System.out.printf("%-30s%s\n", task.getName() + "(id: " + task.getId() + ")", task.isDone() ? "Done" : "to do")
                    );
                    System.out.println("-----------------------------------------");
                    break;
                case 3:
                    System.out.print("Enter the id of the task you want to check off / uncheck: ");
                    int id = scanner.nextInt();
                    scanner.nextLine();

                    TodoDAO.updateTask(id);
                    break;
                case 4:
                    System.out.print("Enter the id of the task you want to delete: ");
                    id = scanner.nextInt();
                    scanner.nextLine();

                    TodoDAO.deleteTask(id);
                    break;
                case 0:
                    System.out.println("Goodbye, see you soon!");
                    scanner.close();
                    return;
            }
        }
    }
}
