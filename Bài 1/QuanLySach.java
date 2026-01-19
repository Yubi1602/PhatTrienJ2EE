import java.util.*;

public class QuanLySach {
    private List<Sach> danhSach = new ArrayList<>();

    // 1. Thêm sách
    public void themSach(Sach s) {
        danhSach.add(s);
        System.out.println("✅ Đã thêm sách thành công!");
    }

    // 2. Xóa sách
    public void xoaSach(int maSach) {
        boolean daXoa = danhSach.removeIf(s -> s.getMaSach() == maSach);
        if (daXoa) {
            System.out.println("🗑️ Đã xóa sách có mã: " + maSach);
        } else {
            System.out.println("⚠️ Không tìm thấy sách để xóa!");
        }
    }

    // 3. Cập nhật sách
    public void capNhatSach(int ma, String ten, String tacGia, long gia) {
        for (Sach s : danhSach) {
            if (s.getMaSach() == ma) {
                s.setTenSach(ten);
                s.setTacGia(tacGia);
                s.setGiaSach(gia);
                System.out.println("✏️ Đã cập nhật sách thành công!");
                return;
            }
        }
        System.out.println("⚠️ Không tìm thấy sách để cập nhật!");
    }

    // 4. Xuất danh sách
    public void xuatDanhSach() {
        if (danhSach.isEmpty()) {
            System.out.println("📭 Danh sách sách hiện đang trống!");
            return;
        }
        System.out.println("📄 DANH SÁCH SÁCH:");
        danhSach.forEach(System.out::println);
    }

    // 5. Tìm sách lập trình
    public void timSachLapTrinh() {
        boolean timThay = false;
        System.out.println("🔍 Kết quả tìm sách có chữ 'Lập trình':");
        for (Sach s : danhSach) {
            if (s.getTenSach().toLowerCase().contains("lập trình")) {
                System.out.println(s);
                timThay = true;
            }
        }
        if (!timThay) {
            System.out.println("⚠️ Không tìm thấy sách phù hợp!");
        }
    }

    // 6. Lấy sách theo giá
    public void laySachTheoGia(int k, long p) {
        int dem = 0;
        System.out.println("🔍 Danh sách sách có giá ≤ " + p + ":");
        for (Sach s : danhSach) {
            if (s.getGiaSach() <= p && dem < k) {
                System.out.println(s);
                dem++;
            }
        }
        if (dem == 0) {
            System.out.println("⚠️ Không có sách nào phù hợp!");
        }
    }

    // 7. Tìm theo tác giả
    public void timSachTheoTacGia(List<String> dsTacGia) {
        boolean timThay = false;
        System.out.println("🔍 Kết quả tìm theo tác giả:");
        for (Sach s : danhSach) {
            if (dsTacGia.contains(s.getTacGia())) {
                System.out.println(s);
                timThay = true;
            }
        }
        if (!timThay) {
            System.out.println("⚠️ Không tìm thấy sách của các tác giả đã nhập!");
        }
    }
}
