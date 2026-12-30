import java.io.*;
import java.util.*;

interface ITinhTien {
    double tinhThanhTien();
}

abstract class Sach implements ITinhTien {
    private String ma, ten, nxb;
    private int namXB, soLuong;
    private double donGia;

    public Sach() {}

    public Sach(String ma, String ten, String nxb, int namXB, double donGia, int soLuong) {
        this.ma = ma;
        this.ten = ten;
        this.nxb = nxb;
        this.namXB = namXB;
        this.donGia = donGia;
        this.soLuong = soLuong;
    }

    public String getMa() { return ma; }
    public String getTen() { return ten; }
    public String getNxb() { return nxb; }
    public int getNamXB() { return namXB; }
    public double getDonGia() { return donGia; }
    public int getSoLuong() { return soLuong; }

    public void setTen(String ten) { this.ten = ten; }
    public void setNxb(String nxb) { this.nxb = nxb; }
    public void setNamXB(int namXB) { this.namXB = namXB; }
    public void setDonGia(double donGia) { this.donGia = donGia; }
    public void setSoLuong(int soLuong) { this.soLuong = soLuong; }

    public abstract String getLoai();
    public abstract String toFileLine();

    @Override
    public String toString() {
        return getLoai() + " | " + ma + " | " + ten + " | NXB: " + nxb
                + " | Nam: " + namXB + " | Gia: " + donGia + " | SL: " + soLuong
                + " | ThanhTien: " + tinhThanhTien();
    }
}

class SachGiaoKhoa extends Sach {
    private String tinhTrang;

    public SachGiaoKhoa(String ma, String ten, String nxb, int namXB,
                        double donGia, int soLuong, String tinhTrang) {
        super(ma, ten, nxb, namXB, donGia, soLuong);
        this.tinhTrang = tinhTrang;
    }

    public String getTinhTrang() { return tinhTrang; }
    public void setTinhTrang(String tinhTrang) { this.tinhTrang = tinhTrang; }

    @Override
    public String getLoai() { return "SGK"; }

    @Override
    public double tinhThanhTien() {
        if ("moi".equalsIgnoreCase(tinhTrang.trim())) {
            return getSoLuong() * getDonGia();
        }
        return getSoLuong() * getDonGia() * 0.5;
    }

    @Override
    public String toFileLine() {
        return "SGK;" + getMa() + ";" + getTen() + ";" + getNxb() + ";"
                + getNamXB() + ";" + getDonGia() + ";" + getSoLuong() + ";" + tinhTrang;
    }

    @Override
    public String toString() {
        return super.toString() + " | TinhTrang: " + tinhTrang;
    }
}

class SachThamKhao extends Sach {
    private double thue;

    public SachThamKhao(String ma, String ten, String nxb, int namXB,
                         double donGia, int soLuong, double thue) {
        super(ma, ten, nxb, namXB, donGia, soLuong);
        this.thue = thue;
    }

    public double getThue() { return thue; }
    public void setThue(double thue) { this.thue = thue; }

    @Override
    public String getLoai() { return "STK"; }

    @Override
    public double tinhThanhTien() {
        return getSoLuong() * getDonGia() + thue;
    }

    @Override
    public String toFileLine() {
        return "STK;" + getMa() + ";" + getTen() + ";" + getNxb() + ";"
                + getNamXB() + ";" + getDonGia() + ";" + getSoLuong() + ";" + thue;
    }

    @Override
    public String toString() {
        return super.toString() + " | Thue: " + thue;
    }
}

class LoiSachException extends Exception {
    public LoiSachException(String msg) { super(msg); }
}

class DSSach {
    private ArrayList<Sach> ds = new ArrayList<>();

    private void kiemTra(int namXB, int soLuong, double donGia) throws LoiSachException {
        if (namXB < 1900 || namXB > 2026) throw new LoiSachException("Nam XB khong hop le.");
        if (soLuong <= 0 || donGia < 0) throw new LoiSachException("So luong/don gia khong hop le.");
    }

    public void them(Sach s) throws LoiSachException {
        if (s.getMa() == null || s.getMa().isEmpty()) throw new LoiSachException("Ma rong.");
        for (Sach x : ds) {
            if (x.getMa().equalsIgnoreCase(s.getMa())) throw new LoiSachException("Trung ma: " + s.getMa());
        }
        kiemTra(s.getNamXB(), s.getSoLuong(), s.getDonGia());
        ds.add(s);
    }

    public Sach tim(String ma) throws LoiSachException {
        for (Sach s : ds) {
            if (s.getMa().equalsIgnoreCase(ma)) return s;
        }
        throw new LoiSachException("Khong tim thay: " + ma);
    }

    public void sua(String ma, String ten, String nxb, int namXB, double donGia, int soLuong)
            throws LoiSachException {
        Sach s = tim(ma);
        kiemTra(namXB, soLuong, donGia);
        s.setTen(ten);
        s.setNxb(nxb);
        s.setNamXB(namXB);
        s.setDonGia(donGia);
        s.setSoLuong(soLuong);
    }

    public void xoa(String ma) throws LoiSachException {
        ds.remove(tim(ma));
    }

    public void hienThi() {
        if (ds.isEmpty()) {
            System.out.println("Danh sach rong.");
            return;
        }
        for (Sach s : ds) System.out.println(s);
    }

    public void thongKe() {
        double tongSGK = 0, tongSTK = 0, tongGiaSTK = 0;
        int demSTK = 0;
        for (Sach s : ds) {
            if (s instanceof SachGiaoKhoa) tongSGK += s.tinhThanhTien();
            else if (s instanceof SachThamKhao) {
                tongSTK += s.tinhThanhTien();
                tongGiaSTK += s.getDonGia();
                demSTK++;
            }
        }
        System.out.println("Tong SGK: " + tongSGK);
        System.out.println("Tong STK: " + tongSTK);
        System.out.println("Tong tat ca: " + (tongSGK + tongSTK));
        System.out.println("TB don gia STK: " + (demSTK == 0 ? 0 : tongGiaSTK / demSTK));
    }

    public void xuatSGKTheoNXB(String nxb) {
        boolean co = false;
        for (Sach s : ds) {
            if (s instanceof SachGiaoKhoa && s.getNxb().equalsIgnoreCase(nxb)) {
                System.out.println(s);
                co = true;
            }
        }
        if (!co) System.out.println("Khong co SGK thuoc NXB: " + nxb);
    }

    public void ghiFile(String file) throws IOException {
        BufferedWriter bw = new BufferedWriter(new FileWriter(file));
        for (Sach s : ds) {
            bw.write(s.toFileLine());
            bw.newLine();
        }
        bw.close();
    }

    public void docFile(String file) throws IOException {
        ArrayList<Sach> tam = new ArrayList<>();
        BufferedReader br = new BufferedReader(new FileReader(file));
        String line;
        while ((line = br.readLine()) != null) {
            line = line.trim();
            if (line.isEmpty()) continue;
            String[] p = line.split(";");
            if (p.length < 8) continue;
            try {
                int nam = Integer.parseInt(p[4]);
                double gia = Double.parseDouble(p[5]);
                int sl = Integer.parseInt(p[6]);
                kiemTra(nam, sl, gia);
                if ("SGK".equalsIgnoreCase(p[0])) {
                    tam.add(new SachGiaoKhoa(p[1], p[2], p[3], nam, gia, sl, p[7]));
                } else if ("STK".equalsIgnoreCase(p[0])) {
                    tam.add(new SachThamKhao(p[1], p[2], p[3], nam, gia, sl, Double.parseDouble(p[7])));
                }
            } catch (Exception ignored) {}
        }
        br.close();
        ds = tam;
    }
}

public class baicuoiki {
    static final String FILE_NAME = "SACH.TXT";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        DSSach ql = new DSSach();

        try {
            ql.them(new SachGiaoKhoa("SGK01", "Toan", "GDVN", 2024, 20000, 2, "moi"));
            ql.them(new SachThamKhao("STK01", "Java", "KHKT", 2025, 100000, 1, 5000));
        } catch (LoiSachException ignored) {}

        int chon = -1;
        do {
            System.out.println("\n1.Them  2.Sua  3.Xoa  4.Tim  5.HienThi  6.ThongKe  7.LocNXB  8.Ghi  9.Doc  0.Thoat");
            System.out.print("Chon: ");
            try {
                chon = Integer.parseInt(sc.nextLine().trim());
                switch (chon) {
                    case 1:
                        System.out.print("Loai (1:SGK, 2:STK): ");
                        int loai = Integer.parseInt(sc.nextLine().trim());
                        System.out.print("Ma: "); String ma = sc.nextLine().trim();
                        System.out.print("Ten: "); String ten = sc.nextLine().trim();
                        System.out.print("NXB: "); String nxb = sc.nextLine().trim();
                        System.out.print("Nam XB: "); int nam = Integer.parseInt(sc.nextLine().trim());
                        System.out.print("Don gia: "); double gia = Double.parseDouble(sc.nextLine().trim());
                        System.out.print("So luong: "); int sl = Integer.parseInt(sc.nextLine().trim());
                        if (loai == 1) {
                            String tt;
                            while (true) {
                                System.out.print("Tinh trang (moi/cu): ");
                                tt = sc.nextLine().trim().toLowerCase();
                                if (tt.equals("moi") || tt.equals("cu")) break;
                                System.out.println("Chi nhap moi hoac cu.");
                            }
                            SachGiaoKhoa sgk = new SachGiaoKhoa(ma, ten, nxb, nam, gia, sl, tt);
                            ql.them(sgk);
                            System.out.println("Da them: " + sgk);
                        } else if (loai == 2) {
                            System.out.print("Thue: ");
                            double thue = Double.parseDouble(sc.nextLine().trim());
                            SachThamKhao stk = new SachThamKhao(ma, ten, nxb, nam, gia, sl, thue);
                            ql.them(stk);
                            System.out.println("Da them: " + stk);
                        } else {
                            System.out.println("Loai sai.");
                        }
                        break;
                    case 2:
                        System.out.print("Ma sua: "); String maS = sc.nextLine().trim();
                        System.out.print("Ten moi: "); String tenM = sc.nextLine().trim();
                        System.out.print("NXB moi: "); String nxbM = sc.nextLine().trim();
                        System.out.print("Nam XB moi: "); int namM = Integer.parseInt(sc.nextLine().trim());
                        System.out.print("Don gia moi: "); double giaM = Double.parseDouble(sc.nextLine().trim());
                        System.out.print("SL moi: "); int slM = Integer.parseInt(sc.nextLine().trim());
                        ql.sua(maS, tenM, nxbM, namM, giaM, slM);
                        System.out.println("Da sua.");
                        break;
                    case 3:
                        System.out.print("Ma xoa: ");
                        ql.xoa(sc.nextLine().trim());
                        System.out.println("Da xoa.");
                        break;
                    case 4:
                        System.out.print("Ma tim: ");
                        System.out.println(ql.tim(sc.nextLine().trim()));
                        break;
                    case 5:
                        ql.hienThi();
                        break;
                    case 6:
                        ql.thongKe();
                        break;
                    case 7:
                        System.out.print("NXB: ");
                        ql.xuatSGKTheoNXB(sc.nextLine().trim());
                        break;
                    case 8:
                        ql.ghiFile(FILE_NAME);
                        System.out.println("Da ghi " + FILE_NAME);
                        break;
                    case 9:
                        ql.docFile(FILE_NAME);
                        System.out.println("Da doc " + FILE_NAME);
                        break;
                    case 0:
                        System.out.println("Thoat.");
                        break;
                    default:
                        System.out.println("Chon sai.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Nhap so khong hop le.");
            } catch (LoiSachException e) {
                System.out.println("Loi: " + e.getMessage());
            } catch (IOException e) {
                System.out.println("Loi file: " + e.getMessage());
            }
        } while (chon != 0);

        sc.close();
    }
}