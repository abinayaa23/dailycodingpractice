
public class Day7 {
    public static void main(String[] args) {

        ArrayList<String> students = new ArrayList<>();

        students.add("Abi");
        students.add("Priya");
        students.add("Kavi");
        students.add("Divya");

        System.out.println("Student Names:");

        for (String name : students) {
            System.out.println(name);
        }

        System.out.println("Total Students: " + students.size());
    }
}
