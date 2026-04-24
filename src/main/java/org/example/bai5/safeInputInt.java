public safeInputInt {
    private int safeInputInt (Scanner sc){
        while (true) {
            try {
                int val = Integer.parseInt(sc.nextLine());
                if (val < 0) throw new Exception();
                return val;
            } catch (Exception e) {
                System.out.println("Nhập sai, vui lòng nhập lại!");
            }
        }
    }
}