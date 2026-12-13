package vn.edu.vhu.ltdd.a13crud;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;
import org.junit.Before;
import org.junit.Test;

public class ValidateUtilTest {

    private String maHopLe;

    @Before
    public void chuanBi() {
        maHopLe = "2201234567";
    }

    @Test
    public void maSv_dungMuoiChuSo_hopLe() {
        assertNull(ValidateUtil.kiemTraMaSv(maHopLe));
    }

    @Test
    public void maSv_coKhoangTrangHaiDau_vanHopLe() {
        assertNull(ValidateUtil.kiemTraMaSv("  " + maHopLe + "  "));
    }

    @Test
    public void maSv_thieuMotChuSo_baoLoiDoDai() {
        assertEquals("Mã sinh viên phải có đúng 10 chữ số",
                ValidateUtil.kiemTraMaSv("220123456"));
    }

    @Test
    public void maSv_coChuCai_baoLoiKyTu() {
        assertEquals("Mã sinh viên chỉ gồm chữ số",
                ValidateUtil.kiemTraMaSv("22012345A7"));
    }

    @Test
    public void maSv_null_baoLoiTrong() {
        assertNotNull(ValidateUtil.kiemTraMaSv(null));
    }

    @Test
    public void hoTen_haiTuTroLen_hopLe() {
        assertNull(ValidateUtil.kiemTraHoTen("Đỗ Lê Tuấn Đạt"));
    }

    @Test
    public void hoTen_motTu_baoLoi() {
        assertNotNull(ValidateUtil.kiemTraHoTen("Đạt"));
    }

    @Test
    public void hoTen_coChuSo_baoLoi() {
        assertNotNull(ValidateUtil.kiemTraHoTen("Nguyễn Văn 2"));
    }

    @Test
    public void email_boTrongVaDungDinhDang_hopLe() {
        assertNull(ValidateUtil.kiemTraEmail(""));
        assertNull(ValidateUtil.kiemTraEmail(null));
        assertNull(ValidateUtil.kiemTraEmail("231a290089@vhu.edu.vn"));
    }

    @Test
    public void email_saiDinhDang_baoLoi() {
        assertNotNull(ValidateUtil.kiemTraEmail("an@vhu"));
        assertNotNull(ValidateUtil.kiemTraEmail("a@b@vhu.edu.vn"));
    }

    @Test
    public void diem_hopLeVaSaiDinhDang() {
        assertNull(ValidateUtil.kiemTraDiem("8,5"));
        assertNotNull(ValidateUtil.kiemTraDiem("10.5"));
        assertEquals("Điểm phải là số", ValidateUtil.kiemTraDiem("tám"));
    }
}
