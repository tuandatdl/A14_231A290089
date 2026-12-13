package vn.edu.vhu.ltdd.a13crud;

import java.util.List;

/**
 * Lớp LOGIC THUẦN: không nhắc tới Context, View, Activity hay bất cứ thứ gì
 * của Android. Chạy trực tiếp trong unit test trên JVM (src/test/java).
 */
public final class DiemUtil {

    private DiemUtil() { }

    /** Điểm trung bình có trọng số, làm tròn 2 chữ số thập phân. */
    public static double trungBinhCoTrongSo(double[] diem, double[] trongSo) {
        if (diem == null || trongSo == null) {
            throw new IllegalArgumentException("Mảng điểm hoặc trọng số null");
        }
        if (diem.length == 0 || diem.length != trongSo.length) {
            throw new IllegalArgumentException("Hai mảng phải khác rỗng và cùng độ dài");
        }
        double tuSo = 0, mauSo = 0;
        for (int i = 0; i < diem.length; i++) {
            tuSo += diem[i] * trongSo[i];
            mauSo += trongSo[i];
        }
        if (mauSo == 0) {
            throw new IllegalArgumentException("Tổng trọng số bằng 0");
        }
        return Math.round(tuSo / mauSo * 100) / 100.0;
    }

    /** Xếp loại học lực theo thứ tự từ mốc CAO xuống mốc THẤP. */
    public static String xepLoai(double diem) {
        if (diem < 0 || diem > 10) {
            throw new IllegalArgumentException("Điểm ngoài khoảng 0-10: " + diem);
        }
        if (diem >= 9) return "Xuất sắc";
        if (diem >= 8) return "Giỏi";
        if (diem >= 7) return "Khá";
        if (diem >= 5) return "Trung bình";
        return "Yếu";
    }

    /** Đếm số sinh viên đạt (điểm >= 5), bỏ qua phần tử null. */
    public static int demDat(List<Double> dsDiem) {
        if (dsDiem == null) return 0;
        int dem = 0;
        for (Double d : dsDiem) {
            if (d != null && d >= 5) dem++;
        }
        return dem;
    }

    /** Tỉ lệ đạt (%), làm tròn 1 chữ số thập phân. Dùng 100.0 tránh chia nguyên. */
    public static double tiLeDat(List<Double> dsDiem) {
        if (dsDiem == null || dsDiem.isEmpty()) return 0;
        double tiLe = demDat(dsDiem) * 100.0 / dsDiem.size();
        return Math.round(tiLe * 10) / 10.0;
    }
}
