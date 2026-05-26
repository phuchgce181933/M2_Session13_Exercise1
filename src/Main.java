import java.util.Scanner;

public class Main {

    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        UserManager manager = new UserManager();

        while (true) {

            showMenu();

            int choice;

            try {
                System.out.print("Lựa chọn của bạn: ");
                choice = Integer.parseInt(scanner.nextLine());
            } catch (Exception e) {
                System.out.println("Vui lòng nhập số!");
                continue;
            }

            switch (choice) {

                case 1:
                    addUser(manager);
                    break;

                case 2:
                    deleteUser(manager);
                    break;

                case 3:
                    manager.displayUsers();
                    break;

                case 4:
                    System.out.println("Thoát chương trình!");
                    return;

                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }
        }
    }

    // Hiển thị menu
    public static void showMenu() {

        System.out.println("\n******** MENU QUẢN LÝ NGƯỜI DÙNG ********");
        System.out.println("1. Thêm người dùng");
        System.out.println("2. Xóa người dùng");
        System.out.println("3. Hiển thị danh sách người dùng");
        System.out.println("4. Thoát");
    }

    // Nhập thông tin người dùng
    public static void addUser(UserManager manager) {

        String name;

        do {
            System.out.print("Nhập tên người dùng: ");
            name = scanner.nextLine().trim();

            if (name.isEmpty()) {
                System.out.println("Vui lòng không để trống!");
            }

        } while (name.isEmpty());

        String email;

        do {
            System.out.print("Nhập email người dùng: ");
            email = scanner.nextLine().trim();

            if (email.isEmpty()) {
                System.out.println("Vui lòng không để trống!");
            }

        } while (email.isEmpty());

        String phone;

        do {
            System.out.print("Nhập số điện thoại người dùng: ");
            phone = scanner.nextLine().trim();

            if (phone.isEmpty()) {
                System.out.println("Vui lòng không để trống!");
            }

        } while (phone.isEmpty());

        Person person = new Person(name, email, phone);

        manager.addUser(person);
    }

    // Xóa người dùng
    public static void deleteUser(UserManager manager) {

        System.out.print("Nhập email người dùng để xóa: ");
        String email = scanner.nextLine();

        manager.deleteUser(email);
    }
}