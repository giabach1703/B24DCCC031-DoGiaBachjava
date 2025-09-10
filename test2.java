package LamquenJava;

import java.util.ArrayList;

public class test2 {
    static void main() {
        ArrayList<TaiKhoan> dsTaiKhoan = new ArrayList<>();
        TaiKhoan tk1 = new TaiKhoan("001", "Nguyen Van A", 5000);
        TaiKhoan tk2 = new TaiKhoan("002", "Tran Thi B", 10000);
        TaiKhoan tk3 = new TaiKhoan("003", "Le Van C", 7000);

        dsTaiKhoan.add(tk1);
        dsTaiKhoan.add(tk2);
        dsTaiKhoan.add(tk3);


        tk1.napTien(2000);
        tk2.rutTien(3000);
        tk3.tinhLaiHangThang();


        System.out.println("\n--- Danh sách tài khoản ---");
        for (TaiKhoan tk : dsTaiKhoan) {
            tk.hienThiThongTin();
        }


        String timSo = "002";
        System.out.println("\n--- Tìm tài khoản có số " + timSo + " ---");
        for (TaiKhoan tk : dsTaiKhoan) {
            if (tk.getSoTaiKhoan().equals(timSo)) {
                tk.hienThiThongTin();
            }
        }


        dsTaiKhoan.sort((a, b) -> Double.compare(b.getSoDu(), a.getSoDu()));
        System.out.println("\n--- Danh sách sau khi sắp xếp theo số dư giảm dần ---");
        for (TaiKhoan tk : dsTaiKhoan) {
            tk.hienThiThongTin();
        }
    }
}

