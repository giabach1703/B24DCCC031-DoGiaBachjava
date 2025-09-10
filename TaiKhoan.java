package LamquenJava;

public class TaiKhoan {
    private String stk;
    private String tenTk;
    private double soDu;
    private static double laiSuatNam = 0.05;

    public TaiKhoan(String stk, String tenTk, double soDu) {
        this.stk = stk;
        this.tenTk = tenTk;
        this.soDu = soDu;
    }

    public void napTien(double soTien) {
        if (soTien > 0) {
            soDu += soTien;
            System.out.println("Nạp " + soTien + " vào tài khoản " + stk);
        }
    }

    public void rutTien(double soTien) {
        if (soTien > 0 && soTien <= soDu) {
            soDu -= soTien;
            System.out.println("Rút " + soTien + " từ tài khoản " + stk);
        } else {
            System.out.println("Số dư không đủ hoặc số tiền không hợp lệ!");
        }
    }

    public void tinhLaiHangThang() {
        double lai = soDu * (laiSuatNam / 12);
        soDu += lai;
    }

    public void hienThiThongTin() {
        System.out.println("Tài khoản: " + stk +
                ", Chủ tài khoản: " + tenTk +
                ", Số dư: " + soDu);
    }

    public String getSoTaiKhoan() {
        return stk;
    }

    public double getSoDu() {
        return soDu;
    }

    public static void setLaiSuatNam(double ls) {
        laiSuatNam = ls;
    }

    public static double getLaiSuatNam() {
        return laiSuatNam;
    }
}
