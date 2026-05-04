import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

public class Storage {
    public static List<Employee> readContent() {
        try {
            return tryReadContent();
        } catch (IOException e) {
            System.err.println(e.getMessage());
            return new ArrayList<>();
        }
    }
    private static List<Employee> tryReadContent() throws IOException {
        List<Employee> employees = new ArrayList<>();

        FileInputStream fis = new FileInputStream("adat.txt");
        InputStreamReader isr = new InputStreamReader(fis, StandardCharsets.UTF_8);
        BufferedReader br = new BufferedReader(isr);

        br.readLine();
        String line;
        while((line = br.readLine()) != null) {
            String[] parts = line.split(":");
            int id = Integer.parseInt(parts[0]);
            String name = parts[1];
            String city = parts[2];
            int salary = Integer.parseInt(parts[3]);
            Employee employee = new Employee(id, name, city, salary);
            employees.add(employee);
        }
        br.close();
        return employees;
    }

    public static void writeContent(List<Employee> employees) {
        try {
            tryWriteContent(employees);
        } catch (IOException e) {
            System.err.println(e.getMessage());
        }
    }

    private static void tryWriteContent(List<Employee> employees) throws IOException {
        String content = "";
        for (Employee employee : employees) {
            content += employee.toString() + "\n";
        }
        Path path = Paths.get("adat2.txt");
        BufferedWriter bw = Files.newBufferedWriter(path, StandardCharsets.UTF_8);
        bw.write(content);
        bw.close();
    }
}
