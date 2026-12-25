//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
//    Bài 3: Tỉnh tổng các số chẵn
        System.out.println("Bài 3: Tính tổng các số chẵn");
        int n = 5;
        int ketQua = tinhTongSoChan(n);
        System.out.println("Tổng số chẵn từ 0 đến " + n + " là: " + ketQua);


//    Bài 6: Tính thuế
        System.out.println("Bài 6: Tính thuế");
        double thuNhap = 8;
        double soThue = tinhThue(thuNhap);
        System.out.println("Số thuế phải trả là: " + soThue + " triệu đồng");
    }
    public static double tinhThue(double thuNhap) {
    double thue = 0;
    if ( thuNhap <= 5 ) {
        thue = thuNhap * 0.05;
    } else if (thuNhap <= 10) {
        thue = (5 * 0.05)
                + (thuNhap - 5) * 0.1;
    } else if (thuNhap <= 18) {
        thue = (5 * 0.05)
                + (5 * 0.1)
                + (thuNhap - 10) * 0.15;
    } else if (thuNhap <= 32) {
        thue = (5 * 0.05)
                + (5 * 0.1)
                + (8 * 0.15)
                + (thuNhap - 18) * 0.2;
    } else if (thuNhap <= 52) {
        thue = (5 * 0.05)
                + (5 * 0.1)
                + (8 * 0.15)
                + (14 * 0.2)
                + (thuNhap - 32) * 0.25;
    } else if (thuNhap <= 80) {
        thue = ()
    }
    return thue;
    }

    public static int tinhTongSoChan(int n) {
    int sum = 0;
    for (int i = 0; i <= n; i++) {
        if (i % 2 == 0) {
            sum += i;
        }
    }
    return sum;
    }
}