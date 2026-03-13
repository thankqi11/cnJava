package danhSachSinhVien;

import java.sql.*;
import java.util.Scanner;

public class Main {
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n--- CHƯƠNG TRÌNH QUẢN LÝ SINH VIÊN ---");
            System.out.println("1. Thêm sinh viên");
            System.out.println("2. Sửa thông tin sinh viên");
            System.out.println("3. Xóa sinh viên");
            System.out.println("0. Thoát");
            System.out.print("Chọn chức năng: ");
            int choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {
                case 1: addStudent(); break;
                case 2: updateStudent(); break;
                case 3: deleteStudent(); break;
                case 0:
                    System.out.println("Đã thoát chương trình!");
                    System.exit(0);
                default: System.out.println("Lựa chọn không hợp lệ!");
            }
        }
    }

    private static void addStudent() {
        System.out.println("\n--- THÊM SINH VIÊN ---");
        System.out.print("Nhập ngành đào tạo (CNTT / KTPM): ");
        String major = scanner.nextLine().toUpperCase();
        if (!major.equals("CNTT") && !major.equals("KTPM")) {
            System.out.println("Ngành đào tạo không hợp lệ!");
            return;
        }

        System.out.print("Nhập mã sinh viên (10 số): ");
        String id = scanner.nextLine();
        if (!Validator.isValidID(id, major)) return;

        System.out.print("Nhập họ tên: ");
        String name = Validator.normalizeName(scanner.nextLine());

        System.out.print("Nhập ngày sinh (dd/MM/yyyy): ");
        java.sql.Date dob = Validator.validateAndParseDate(scanner.nextLine());
        if (dob == null) return;

        System.out.print("Nhập điểm trung bình [0.0 - 10.0]: ");
        double gpa = Double.parseDouble(scanner.nextLine());
        if (gpa < 0.0 || gpa > 10.0) {
            System.out.println("Điểm không hợp lệ!");
            return;
        }

        System.out.print("Nhập lớp sinh hoạt: ");
        String homeroom = scanner.nextLine().toUpperCase();

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement("INSERT INTO students VALUES (?, ?, ?, ?, ?, ?)")) {
            pstmt.setString(1, id);
            pstmt.setString(2, name);
            pstmt.setDate(3, dob);
            pstmt.setString(4, major);
            pstmt.setDouble(5, gpa);
            pstmt.setString(6, homeroom);
            
            int rows = pstmt.executeUpdate();
            if (rows > 0) System.out.println("Thêm sinh viên thành công!");
        } catch (SQLException e) {
            System.out.println("Lỗi CSDL: " + e.getMessage());
        }
    }

    private static void updateStudent() {
        System.out.print("Nhập mã sinh viên cần sửa: ");
        String id = scanner.nextLine();
        
        System.out.print("Nhập điểm TB mới: ");
        double gpa = Double.parseDouble(scanner.nextLine());
        if (gpa < 0.0 || gpa > 10.0) {
            System.out.println("Điểm không hợp lệ!");
            return;
        }

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement("UPDATE students SET gpa = ? WHERE student_id = ?")) {
            pstmt.setDouble(1, gpa);
            pstmt.setString(2, id);
            int rows = pstmt.executeUpdate();
            if (rows > 0) System.out.println("Cập nhật thành công!");
            else System.out.println("Không tìm thấy sinh viên với mã " + id);
        } catch (SQLException e) {
            System.out.println("Lỗi CSDL!");
        }
    }

    private static void deleteStudent() {
        System.out.print("Nhập mã sinh viên cần xóa: ");
        String id = scanner.nextLine();

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement("DELETE FROM students WHERE student_id = ?")) {
            pstmt.setString(1, id);
            int rows = pstmt.executeUpdate();
            if (rows > 0) System.out.println("Xóa thành công!");
            else System.out.println("Không tìm thấy sinh viên với mã " + id);
        } catch (SQLException e) {
            System.out.println("Lỗi CSDL!");
        }
    }
}