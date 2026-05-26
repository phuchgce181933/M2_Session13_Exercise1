import java.util.LinkedList;

public class UserManager {

    private LinkedList<Person> userList = new LinkedList<>();

    // Thêm người dùng
    public void addUser(Person person) {
        userList.add(person);
        System.out.println("Người dùng đã được thêm thành công.");
    }

    // Xóa người dùng theo email
    public void deleteUser(String email) {

        Person foundPerson = null;

        for (Person person : userList) {
            if (person.getEmail().equalsIgnoreCase(email)) {
                foundPerson = person;
                break;
            }
        }

        if (foundPerson != null) {
            userList.remove(foundPerson);
            System.out.println("Người dùng đã được xóa thành công.");
        } else {
            System.out.println("Không tìm thấy người dùng!");
        }
    }

    // Hiển thị danh sách người dùng
    public void displayUsers() {

        if (userList.isEmpty()) {
            System.out.println("Danh sách người dùng trống!");
            return;
        }

        System.out.println("\nDanh sách người dùng:");

        for (Person person : userList) {
            System.out.println(person);
        }
    }
}