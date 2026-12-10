import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Scanner;

interface IThanhtien {
    public double tinhThanhTien();
}

abstract class SachT10 implements IThanhtien {
    protected String maSach;
    protected String tieuDe;
    protected String tacGia;
    protected int namXuatBan;
    protected int soLuong;
    protected double donGia;

    public SachT10() {
    }

    public SachT10(String maSach, String tieuDe, String tacGia, int namXuatBan, int soLuong, double donGia) {
        this.maSach = maSach;
        this.tieuDe = tieuDe;
        this.tacGia = tacGia;
        setNamXuatBan(namXuatBan);
        setSoLuong(soLuong);
        setDonGia(donGia);
    }

    public String getMaSach() {
        return maSach;
    }

    public void setMaSach(String maSach) {
        this.maSach = maSach;
    }

    public String getTieuDe() {
        return tieuDe;
    }

    public void setTieuDe(String tieuDe) {
        this.tieuDe = tieuDe;
    }

    public String getTacGia() {
        return tacGia;
    }

    public void setTacGia(String tacGia) {
        this.tacGia = tacGia;
    }

    public int getNamXuatBan() {
        return namXuatBan;
    }

    public void setNamXuatBan(int namXuatBan) {
        int currentYear = LocalDate.now().getYear();
        if (namXuatBan > 0 && namXuatBan <= currentYear) {
            this.namXuatBan = namXuatBan;
        } else {
            this.namXuatBan = 0;
        }
    }

    public int getSoLuong() {
        return soLuong;
    }

    public void setSoLuong(int soLuong) {
        if (soLuong >= 0) {
            this.soLuong = soLuong;
        } else {
            this.soLuong = 0;
        }
    }

    public double getDonGia() {
        return donGia;
    }

    public void setDonGia(double donGia) {
        if (donGia >= 0) {
            this.donGia = donGia;
        } else {
            this.donGia = 0;
        }
    }

    public void hienThiThongTin() {
        System.out.println("Ma sach      : " + maSach);
        System.out.println("Tieu de      : " + tieuDe);
        System.out.println("Tac gia      : " + tacGia);
        System.out.println("Nam xuat ban : " + namXuatBan);
        System.out.println("So luong     : " + soLuong);
        System.out.println("Don gia      : " + donGia);
    }
}

class SachGKT10 extends SachT10 {
    private String tinhTrang;

    public SachGKT10() {
    }

    public SachGKT10(String maSach, String tieuDe, String tacGia, int namXuatBan, int soLuong, double donGia, String tinhTrang) {
        super(maSach, tieuDe, tacGia, namXuatBan, soLuong, donGia);
        this.tinhTrang = tinhTrang;
    }

    public String getTinhTrang() {
        return tinhTrang;
    }

    public void setTinhTrang(String tinhTrang) {
        this.tinhTrang = tinhTrang;
    }

    @Override
    public double tinhThanhTien() {
        if (tinhTrang != null && tinhTrang.equalsIgnoreCase("moi")) {
            return soLuong * donGia;
        }
        return soLuong * donGia * 0.5;
    }

    @Override
    public void hienThiThongTin() {
        System.out.println("Loai sach    : Sach giao khoa");
        super.hienThiThongTin();
        System.out.println("Tinh trang   : " + tinhTrang);
        System.out.println("Thanh tien   : " + tinhThanhTien());
    }
}

class SachTKT10 extends SachT10 {
    private double thue;

    public SachTKT10() {
    }

    public SachTKT10(String maSach, String tieuDe, String tacGia, int namXuatBan, int soLuong, double donGia, double thue) {
        super(maSach, tieuDe, tacGia, namXuatBan, soLuong, donGia);
        setThue(thue);
    }

    public double getThue() {
        return thue;
    }

    public void setThue(double thue) {
        if (thue >= 0) {
            this.thue = thue;
        } else {
            this.thue = 0;
        }
    }

    @Override
    public double tinhThanhTien() {
        return soLuong * donGia + thue;
    }

    @Override
    public void hienThiThongTin() {
        System.out.println("Loai sach    : Sach tham khao");
        super.hienThiThongTin();
        System.out.println("Thue         : " + thue);
        System.out.println("Thanh tien   : " + tinhThanhTien());
    }
}

public class bttuan10 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<SachT10> danhSachSach = new ArrayList<>();

        System.out.print("Nhap so luong sach can them: ");
        int n = scanner.nextInt();
        scanner.nextLine();

        for (int i = 0; i < n; i++) {
            System.out.println("\n--- Nhap thong tin sach thu " + (i + 1) + " ---");
            System.out.print("Chon loai sach (1: Sach giao khoa, 2: Sach tham khao): ");
            int loai = scanner.nextInt();
            scanner.nextLine();

            System.out.print("Nhap ma sach: ");
            String maSach = scanner.nextLine();

            System.out.print("Nhap tieu de: ");
            String tieuDe = scanner.nextLine();

            System.out.print("Nhap tac gia: ");
            String tacGia = scanner.nextLine();

            System.out.print("Nhap nam xuat ban: ");
            int namXuatBan = scanner.nextInt();

            System.out.print("Nhap so luong: ");
            int soLuong = scanner.nextInt();

            System.out.print("Nhap don gia: ");
            double donGia = scanner.nextDouble();
            scanner.nextLine();

            if (loai == 1) {
                System.out.print("Nhap tinh trang (moi / cu): ");
                String tinhTrang = scanner.nextLine();
                danhSachSach.add(new SachGKT10(maSach, tieuDe, tacGia, namXuatBan, soLuong, donGia, tinhTrang));
            } else {
                System.out.print("Nhap thue: ");
                double thue = scanner.nextDouble();
                scanner.nextLine();
                danhSachSach.add(new SachTKT10(maSach, tieuDe, tacGia, namXuatBan, soLuong, donGia, thue));
            }
        }

        double tongTien = 0;
        System.out.println("\n=== DANH SACH SACH TRONG THU VIEN ===");
        for (int i = 0; i < danhSachSach.size(); i++) {
            System.out.println("\nSach thu " + (i + 1) + ":");
            danhSachSach.get(i).hienThiThongTin();
            tongTien += danhSachSach.get(i).tinhThanhTien();
        }

        System.out.println("\n------------------------------------");
        System.out.println("Tong tien tat ca sach trong thu vien: " + tongTien);

        scanner.close();
    }
}