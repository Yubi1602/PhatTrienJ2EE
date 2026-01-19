import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        QuanLySach ql = new QuanLySach();

        while (true) {
            System.out.println("\n===== MENU QUẢN LÝ SÁCH =====");
            System.out.println("1. Thêm sách");
            System.out.println("2. Xóa sách");
            System.out.println("3. Cập nhật sách");
            System.out.println("4. Xuất danh sách sách");
            System.out.println("5. Tìm sách có chữ 'Lập trình'");
            System.out.println("6. Lấy sách theo giá");
            System.out.println("7. Tìm sách theo tác giả");
            System.out.println("0. Thoát");
            System.out.print("Chọn: ");

            int chon = sc.nextInt();
            sc.nextLine();

            if (chon == 0) break;

            switch (chon) {
                case 1:
                    System.out.print("Mã sách: ");
                    int ma = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Tên sách: ");
                    String ten = sc.nextLine();
                    System.out.print("Tác giả: ");
                    String tg = sc.nextLine();
                    System.out.print("Giá sách: ");
                    long gia = sc.nextLong();
                    ql.themSach(new Sach(ma, ten, tg, gia));
                    break;

                case 2:
                    System.out.print("Nhập mã sách cần xóa: ");
                    ql.xoaSach(sc.nextInt());
                    break;

                case 3:
                    System.out.print("Mã sách: ");
                    ma = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Tên mới: ");
                    ten = sc.nextLine();
                    System.out.print("Tác giả mới: ");
                    tg = sc.nextLine();
                    System.out.print("Giá mới: ");
                    gia = sc.nextLong();
                    ql.capNhatSach(ma, ten, tg, gia);
                    break;

                case 4:
                    ql.xuatDanhSach();
                    break;

                case 5:
                    ql.timSachLapTrinh();
                    break;

                case 6:
                    System.out.print("Nhập K: ");
                    int k = sc.nextInt();
                    System.out.print("Nhập giá P: ");
                    long p = sc.nextLong();
                    ql.laySachTheoGia(k, p);
                    break;

                case 7:
                    sc.nextLine(); // FIX LỖI NGẦM
                    System.out.print("Nhập danh sách tác giả (cách nhau bằng dấu phẩy): ");
                    String[] arr = sc.nextLine().split(",");
                    ql.timSachTheoTacGia(Arrays.asList(arr));
                    break;
            }
        }
    }
}
