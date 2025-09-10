package LamquenJava;

public class HinhChuNhat {
    private double chieuDai;
    private double chieuRong;

    public HinhChuNhat(double chieuDai, double chieuRong) {
        this.chieuDai = chieuDai;
        this.chieuRong = chieuRong;
    }

    public double tinhChuVi() {
        return 2 * (chieuDai + chieuRong);
    }

    public double tinhDienTich() {
        return  chieuDai*chieuRong;
    }

    public void hienThiThongTin() {
        System.out.println("Hình chữ nhật: " +
                "Chiều dài = " + chieuDai +
                ", Chiều rộng = " + chieuRong +
                ", Chu vi = " + tinhChuVi() +
                ", Diện tích = " + tinhDienTich());
    }
}
