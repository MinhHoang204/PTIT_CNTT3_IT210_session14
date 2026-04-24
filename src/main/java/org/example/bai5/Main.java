public class Main {
    public void menu() {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("===== RIKKEI MALL =====");
            System.out.println("1. Nạp tiền ví");
            System.out.println("2. Xem sản phẩm");
            System.out.println("3. Thanh toán đa bên");
            System.out.println("4. Thống kê");
            System.out.println("0. Thoát");

            int choice = safeInputInt(sc);

            switch (choice) {
                case 1: napTien();
                     break;
                case 2: xemSanPham();
                     break;
                case 3: thanhToan();
                     break;
                case 4: thongKe(); break;
                case 0: return;
            }
        }
    }
}