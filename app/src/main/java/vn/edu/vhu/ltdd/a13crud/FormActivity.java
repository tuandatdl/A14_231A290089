package vn.edu.vhu.ltdd.a13crud;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class FormActivity extends AppCompatActivity {

    private static final String TAG = "A14_231A290089";
    public static final String EXTRA_SINH_VIEN = "extra_sinh_vien";

    public static Intent intentThemMoi(Context ctx) {
        return new Intent(ctx, FormActivity.class);
    }

    public static Intent intentSua(Context ctx, SinhVien sv) {
        Intent i = new Intent(ctx, FormActivity.class);
        i.putExtra(EXTRA_SINH_VIEN, sv);
        return i;
    }

    private SinhVienDao dao;
    private SinhVien dangSua; // null = thêm mới
    private EditText edtMaSv, edtHoTen, edtLop, edtDiem, edtEmail;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_form);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.form_root), (v, insets) -> {
            Insets bars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(bars.left, bars.top, bars.right, bars.bottom);
            return insets;
        });

        dao = new SinhVienDao(this);
        edtMaSv = findViewById(R.id.edtMaSv);
        edtHoTen = findViewById(R.id.edtHoTen);
        edtLop = findViewById(R.id.edtLop);
        edtDiem = findViewById(R.id.edtDiem);
        edtEmail = findViewById(R.id.edtEmail);
        TextView tvTieuDe = findViewById(R.id.tvTieuDe);
        Button btnLuu = findViewById(R.id.btnLuu);
        Button btnHuy = findViewById(R.id.btnHuy);

        Object nhan = getIntent().getSerializableExtra(EXTRA_SINH_VIEN);
        if (nhan instanceof SinhVien) {
            dangSua = (SinhVien) nhan;
            tvTieuDe.setText(R.string.tieu_de_sua);
            btnLuu.setText(R.string.nut_cap_nhat);
            dienLenMan(dangSua);
        } else {
            tvTieuDe.setText(R.string.tieu_de_them);
            btnLuu.setText(R.string.nut_them);
        }

        btnLuu.setOnClickListener(v -> luu());
        btnHuy.setOnClickListener(v -> {
            setResult(RESULT_CANCELED);
            finish();
        });
    }

    private void dienLenMan(SinhVien sv) {
        edtMaSv.setText(sv.getMaSv());
        edtHoTen.setText(sv.getHoTen());
        edtLop.setText(sv.getLop());
        edtDiem.setText(sv.diemHienThi());
        edtEmail.setText(sv.getEmail() == null ? "" : sv.getEmail());
    }

    private void luu() {
        String maSv = edtMaSv.getText().toString().trim();
        String hoTen = edtHoTen.getText().toString().trim();
        String lop = edtLop.getText().toString().trim();
        String sDiem = edtDiem.getText().toString().trim();
        String email = edtEmail.getText().toString().trim();

        if (maSv.isEmpty()) {
            baoLoi(edtMaSv, getString(R.string.loi_ma_trong));
            return;
        }
        if (maSv.length() > 12) {
            baoLoi(edtMaSv, "Mã sinh viên tối đa 12 ký tự");
            return;
        }
        String loiTen = ValidateUtil.kiemTraHoTen(hoTen);
        if (loiTen != null) {
            baoLoi(edtHoTen, loiTen);
            return;
        }

        String loiDiem = ValidateUtil.kiemTraDiem(sDiem);
        if (loiDiem != null) {
            baoLoi(edtDiem, loiDiem);
            return;
        }
        double diem;
        try {
            diem = Double.parseDouble(sDiem.replace(',', '.'));
        } catch (NumberFormatException e) {
            Log.w(TAG, "Lỗi parse điểm: " + sDiem, e);
            baoLoi(edtDiem, getString(R.string.loi_diem_khong_phai_so));
            return;
        }

        String loiEmail = ValidateUtil.kiemTraEmail(email);
        if (loiEmail != null) {
            baoLoi(edtEmail, loiEmail);
            return;
        }

        long idHienTai = (dangSua == null) ? -1 : dangSua.getId();
        if (dao.trungMaSv(maSv, idHienTai)) {
            baoLoi(edtMaSv, getString(R.string.loi_ma_trung));
            return;
        }

        String emailLuu = email.isEmpty() ? null : email;

        if (dangSua == null) {
            SinhVien moi = new SinhVien(maSv, hoTen, lop, diem, emailLuu);
            long id = dao.themMoi(moi);
            if (id == -1) {
                baoLoi(edtMaSv, getString(R.string.loi_ma_trung));
                return;
            }
            Log.d(TAG, "Thêm sinh viên mới: maSv=" + maSv + ", id=" + id);
        } else {
            dangSua.setMaSv(maSv);
            dangSua.setHoTen(hoTen);
            dangSua.setLop(lop);
            dangSua.setDiem(diem);
            dangSua.setEmail(emailLuu);
            int soDong = dao.capNhat(dangSua);
            if (soDong == 0) {
                baoLoi(edtMaSv, getString(R.string.loi_khong_con));
                return;
            }
            Log.d(TAG, "Cập nhật sinh viên: id=" + dangSua.getId() + ", maSv=" + maSv);
        }

        setResult(RESULT_OK);
        finish();
    }

    private void baoLoi(EditText o, String thongBao) {
        o.setError(thongBao);
        o.requestFocus();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        dao.dong();
    }
}
