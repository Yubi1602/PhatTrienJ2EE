public class Sach {
    private int maSach;
    private String tenSach;
    private String tacGia;
    private long giaSach;

    public Sach(int maSach, String tenSach, String tacGia, long giaSach) {
        this.maSach = maSach;
        this.tenSach = tenSach;
        this.tacGia = tacGia;
        this.giaSach = giaSach;
    }

    public int getMaSach() {
        return maSach;
    }

    public String getTenSach() {
        return tenSach;
    }

    public String getTacGia() {
        return tacGia;
    }

    public long getGiaSach() {
        return giaSach;
    }

    public void setTenSach(String tenSach) {
        this.tenSach = tenSach;
    }

    public void setTacGia(String tacGia) {
        this.tacGia = tacGia;
    }

    public void setGiaSach(long giaSach) {
        this.giaSach = giaSach;
    }

    @Override
    public String toString() {
        return maSach + " | " + tenSach + " | " + tacGia + " | " + giaSach;
    }
}
