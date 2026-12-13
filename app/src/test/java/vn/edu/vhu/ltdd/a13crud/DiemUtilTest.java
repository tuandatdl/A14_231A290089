package vn.edu.vhu.ltdd.a13crud;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThrows;
import org.junit.Test;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class DiemUtilTest {

    private static final double SAI_SO = 0.001;

    @Test
    public void trungBinh_truongHopThuong_tinhDung() {
        double[] diem = {8.0, 6.0};
        double[] ts = {0.3, 0.7};
        assertEquals(6.6, DiemUtil.trungBinhCoTrongSo(diem, ts), SAI_SO);
    }

    @Test
    public void trungBinh_trongSoKhongCong1_vanChiaDung() {
        double[] diem = {10.0, 0.0};
        double[] ts = {3, 1};
        assertEquals(7.5, DiemUtil.trungBinhCoTrongSo(diem, ts), SAI_SO);
    }

    @Test
    public void trungBinh_mangNull_nemNgoaiLe() {
        assertThrows(IllegalArgumentException.class,
                () -> DiemUtil.trungBinhCoTrongSo(null, new double[]{1}));
    }

    @Test
    public void trungBinh_mangRong_nemNgoaiLe() {
        assertThrows(IllegalArgumentException.class,
                () -> DiemUtil.trungBinhCoTrongSo(new double[]{}, new double[]{}));
    }

    @Test
    public void trungBinh_khacDoDai_nemNgoaiLe() {
        assertThrows(IllegalArgumentException.class,
                () -> DiemUtil.trungBinhCoTrongSo(new double[]{5}, new double[]{1, 1}));
    }

    @Test
    public void trungBinh_tongTrongSoBang0_nemNgoaiLe() {
        assertThrows(IllegalArgumentException.class,
                () -> DiemUtil.trungBinhCoTrongSo(new double[]{5, 5}, new double[]{0, 0}));
    }

    @Test
    public void xepLoai_tungMocBien_dungNhan() {
        assertEquals("Xuất sắc", DiemUtil.xepLoai(10));
        assertEquals("Xuất sắc", DiemUtil.xepLoai(9));
        assertEquals("Giỏi", DiemUtil.xepLoai(8.99));
        assertEquals("Giỏi", DiemUtil.xepLoai(8));
        assertEquals("Khá", DiemUtil.xepLoai(7.99));
        assertEquals("Khá", DiemUtil.xepLoai(7));
        assertEquals("Trung bình", DiemUtil.xepLoai(6.99));
        assertEquals("Trung bình", DiemUtil.xepLoai(5));
        assertEquals("Yếu", DiemUtil.xepLoai(4.99));
        assertEquals("Yếu", DiemUtil.xepLoai(0));
    }

    @Test
    public void xepLoai_ngoaiKhoang_nemNgoaiLe() {
        assertThrows(IllegalArgumentException.class, () -> DiemUtil.xepLoai(10.1));
        assertThrows(IllegalArgumentException.class, () -> DiemUtil.xepLoai(-0.1));
    }

    @Test
    public void demDat_coNullTrongDanhSach_boQuaNull() {
        List<Double> ds = new ArrayList<>(Arrays.asList(8.0, null, 4.0, 5.0));
        assertEquals(2, DiemUtil.demDat(ds));
    }

    @Test
    public void demDat_danhSachNull_traVeKhong() {
        assertEquals(0, DiemUtil.demDat(null));
    }

    @Test
    public void tiLeDat_batHetChiaNguyenVaDanhSachRong() {
        List<Double> ds = Arrays.asList(8.0, 4.0, 4.0);
        assertEquals(33.3, DiemUtil.tiLeDat(ds), SAI_SO);
        assertEquals(0.0, DiemUtil.tiLeDat(Collections.emptyList()), SAI_SO);
    }
}
