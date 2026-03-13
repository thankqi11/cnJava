package danhSachSinhVien;

import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class Validator {
	public static String normalizeName(String name) {
        name = name.trim().replaceAll("\\s+", " ");
        String[] words = name.split(" ");
        StringBuilder sb = new StringBuilder();
        for (String w : words) {
            if (!w.isEmpty()) {
                sb.append(Character.toUpperCase(w.charAt(0)));
                sb.append(w.substring(1).toLowerCase()).append(" ");
            }
        }
        return sb.toString().trim();
    }

    public static java.sql.Date validateAndParseDate(String dateStr) {
        try {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
            LocalDate dob = LocalDate.parse(dateStr, formatter);
            int age = Period.between(dob, LocalDate.now()).getYears();
            if (age >= 15 && age <= 110) {
                return java.sql.Date.valueOf(dob);
            } else {
                System.out.println("Lỗi: Tuổi phải từ 15 đến 110 (Tuổi hiện tại: " + age + ").");
            }
        } catch (DateTimeParseException e) {
            System.out.println("Lỗi: Định dạng ngày tháng phải là dd/MM/yyyy.");
        }
        return null;
    }

    public static boolean isValidID(String id, String major) {
        if (id == null || id.length() != 10 || !id.matches("\\d{10}")) {
            System.out.println("Lỗi: Mã sinh viên phải là 10 chữ số.");
            return false;
        }
        if ("CNTT".equals(major) && !id.startsWith("455105")) {
            System.out.println("Lỗi: SV ngành CNTT mã phải bắt đầu bằng 455105.");
            return false;
        }
        if ("KTPM".equals(major) && !id.startsWith("455109")) {
            System.out.println("Lỗi: SV ngành KTPM mã phải bắt đầu bằng 455109.");
            return false;
        }
        return true;
    }
}
