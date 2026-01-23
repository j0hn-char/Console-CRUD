import java.sql.Statement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class TodoDAO {
    public static void addTask(Task task) {
        String query = "INSERT INTO todo(task) VALUES (?)";

        try (Connection connection = Database.connect();
                PreparedStatement pst = connection.prepareStatement(query)) {

            pst.setString(1, task.getName());
            pst.executeUpdate();
            System.err.println("New task added :)");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static ArrayList<Task> getAllTasks() {
        ArrayList<Task> tasks = new ArrayList<Task>();
        String query = "SELECT * FROM todo";

        try (Connection connection = Database.connect();
                Statement stmt = connection.createStatement();
                ResultSet res = stmt.executeQuery(query)) {

            while (res.next()) {
                tasks.add(new Task(
                        res.getInt("id"),
                        res.getString("task"),
                        res.getBoolean("is_done")));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return tasks;
    }

    public static void updateTask(int id) {
        String query = "SELECT is_done FROM todo WHERE id = ?";
        boolean status = false;

        try (Connection connection = Database.connect();
                PreparedStatement pst = connection.prepareStatement(query);) {

            pst.setInt(1, id);
            ResultSet res = pst.executeQuery();

            if (res.next()) {
                status = res.getBoolean("is_done");
            } else {
                System.out.println("Invalid task id :(");
                return;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        query = "UPDATE todo SET is_done = ? WHERE id = ?";

        try (Connection connection = Database.connect();
                PreparedStatement pst = connection.prepareStatement(query);) {

            pst.setBoolean(1, !status);
            pst.setInt(2, id);
            pst.executeUpdate();
            System.err.println("Task updated succesfully.");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void deleteTask(int id) {
        String query = "SELECT * FROM todo WHERE id = ?";

        try (Connection connection = Database.connect();
                PreparedStatement pst = connection.prepareStatement(query)) {

                    pst.setInt(1, id);
                    ResultSet res = pst.executeQuery();

            if (!res.next()) {
                System.out.println("Invalid task id :(");
                return;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        query = "DELETE FROM todo WHERE id = ?";

        try (Connection connection = Database.connect();
                PreparedStatement pst = connection.prepareStatement(query)) {

            pst.setInt(1, id);
            pst.executeUpdate();
            System.err.println("Task deleted XP");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
