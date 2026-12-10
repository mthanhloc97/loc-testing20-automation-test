import java.util.Scanner;


//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
//  tên class trùng với tên file
public class Main {
//    tên main không được sửa
//    vì đây là nơi jave sẽ chạy code
    public static void main(String[] args) {
//        đây là comment code
//        java sẽ không đi qua những comment code này
//        Ctrl + ? - windows
//        Cmd + ? - mac
//        làm quen in dữ liệu ra màn hình terminal
        System.out.println("Hello world");

        System.out.println("Tôi tên là Lộc");
        System.out.println("Tôi học khóa Fullstack Testing");

//        1. học khai báo biến
//        số ( số nguyên, số thực, chuỗi, ký tự)
//        <kiểu dữ liệu> <tên biến>;
//        <kiểu dữ liệu> <tên biến> = <giá trị mặc định>;
        int soTestCase = 10;
        String ten = "Nguyễn Văn A";
        double thoiGian = 10.5;
        boolean isTrue = true;
        System.out.println(soTestCase);
        System.out.println(ten);
        System.out.println(thoiGian);
        System.out.println(isTrue);

//        ép kiểu
//        số thực -> số nguyên
        int a = (int) 10.5;
//        chuỗi -> số
        int timeout = Integer.parseInt("10");
//        số -> chuỗi
        String num = String.valueOf(10);

//        hằng số - biến lưu trữ giá trị không đổi
//        BASE_URL, TIMEOUT, USERNAME, TOKEN,...
        final String BASE_URL = "https://demo5.cybersoft.edu.vn";

//        in chuột - 150000 - true
        String tenSanPham ="Chuột";
        int giaTien = 150000;
        boolean isThanhToan = true;
        System.out.println(tenSanPham + " - " + giaTien + " - " + isThanhToan);

//        nhập dữ liệu từ bàn phím
//        => Scanner
//        B1: tạo đối tượng Scanner
        Scanner scanner = new Scanner(System.in);
//        nhập dữ liệu từ bàn phím => label,thông báo cho user biết là nhập cái gì
//        System.out.println("Mời bạn nhập số:");
//        int number1 = Integer.parseInt(scanner.nextLine());
//        System.out.println(number1);
//
//        System.out.println("Mời bạn nhập họ tên: ");
//        String name = scanner.nextLine();
//        System.out.println(name);
//        LƯU Ý: Nếu vừa nhập số vừa nhập chữ
//        - dùng nextLine() để nhập chữ
//        - nơi nào dùng kiểu dữ liệu => convert về kiểu tương ứng
//        VD: Integer.parseInt(scanner.nextLine());
//        Double.parseDouble(scanner.nextLine());
//        Boolean.parseBoolean(scanner.nextLine());
//        System.out.println("Mời bạn nhập số thực: ");
//        double number2 = Double.parseDouble(scanner.nextLine());
//        System.out.println(number2);

//        Toán tử: + - * /(chia lấy nguyên) %(chia lấy dư)
        int num3 = 10;
        int num4 = 11;
        int sum = num3 + num4;
        System.out.println("Tổng 2 số num3 và num4 là " + sum);
//        cách 2: không bạo biến sum, gán trực tiếp trong println
        System.out.println("Tổng 2 số num3 và num4 là " + (num3)+(num4));
        num3 +=1; // num3 = num3 + 1
        num3 +=10; // num3 = num3 + 10
        num3++; //num3 = num3 + 1
        ++num3; // num3 = num3 + 1

        int num5 = 10;
        int num6 = num5++; // gán giá trị num5(10) cho num6 (10), tăng num5
//        lên 1 đơn vị
        System.out.println(num5); // 11
        System.out.println(num6); // 10

        int num7 = ++num5; // tăng num5 lên 1 đơn vị sau đó mới gán cho num7
//        phép trừ tương tự
//        LƯU Ý: phép nhân và phép chia không có (**, //, %% => sai)
//        num7*= 2, num7 /=, num7 %= 2

//        phép toán logic
        int expected = 200;
        int actual = 404;
        boolean result1 = expected == actual; // false
        boolean result2 = expected != actual; // true
//        LƯU Ý: CÁC PHÉP TOÁN SO SÁNH LUÔN ĐI KÈM VỚI CONDITION STATEMENT
//        VÀ TOÁN TỬ BA NGÔI (BẢN RÚT GỌN CỦA IF-ELSE)
//        nối nhiều điều kiện (&&, ||)
//        &&: chỉ TRUE khi các điều kiện đều là TRUE
//        true && true = true, false && true = false, true && false = false, false && false = false
//        ||: chỉ FALSE khi các điều kiện đều là FALSE
//        true || true = true, false || true = true, true || false = true, false || false = false
//        ! (phủ định) => làm gọn code
//        if (expected == false) => if (!expected)

//        if-else statement
//        bài 1: kiểm tra tính chẵn lẻ của số nguyên
        int soNguyen = 11;
        kiemTraChanLe(soNguyen);

//        bài 2: xếp loại học lực của học sinh dựa vào điểm trung bình
//        9 <= diemTB <= 10 => XUẤT SẮC
//        8 <= diemTB < 9 => GIỎI
//        6.5 <= diemTB < 8 => KHÁ
//        5 <= diemTB < 6.5 => TRUNG BÌNH
//        diemTB < 5 => YẾU
//        Cách 1: IF - ELSE IF -...- ELSE
        double diemTB = 7.6;
//        TH1: 9 -> 10
//        LƯU Ý: JAVA KHÔNG HỖ TRỢ VIẾT 9 <= diemTB <= 10
//        => tách thành 2 điều kiện. Do cần thỏa cả 2 điều kiên
//        => dùng && để nối 2 điều kiện
//        TESTER cần phải kiểm tra 0 <= diem trung bình <= 10
//        nếu ngoài range trên báo lỗi

        xepLoaiHocLuc(diemTB);
//        bài 3: tìm số lớn nhất trong 3 số nguyên
        int so1 = 5;
        int so2 = 11;
        int so3 = 10;
//        maximum = 10
//        gán 1 số bất kỳ làm số "lớn nhất"
//        lấy số này và so sánh các số còn lại
//        nếu số đang xét > số "lớn nhất" => gán số đang xét là số "lớn nhất"
//        ngược lại => bỏ qua và xét tiếp các số còn lại
//        cách này sẽ dùng cho việc duyệt mảng số....
        int maximum = soLonNhat(so1, so2,so3);
        System.out.println("Số lớn nhất là: " + maximum);

//        VIẾT HÀM
//        HIỆN TẠI: trong hàm main có quá nhiều dòng code, muốn chạy dòng code
//        nào thì phải comment code ở chỗ khác,...
//        => quá cồng kềnh, phức tạp, khó đọc
//        Giải quyết: Tách nhỏ các dòng code thành từng hàm riêng lẻ
//        muốn dùng thì gọi hàm
//        Cú pháp
//        <phạm vi truy cập: public (hay dùng), private, protected> <kiểu dữ liệu hàm> <tên hàm>(<chứa các tham số>) {
//        logic code
//    }

//        Cách 2: SWITCH CASE
        String browser = "chrome";
        switch (browser) {
            case "chrome":
                System.out.println("Mời bạn dùng trình duyệt Chrome");
                break;
            case "firefox":
                System.out.println("Mời bạn dùng trình duyệt Firefox");
                break;
            default:
                System.out.println("Mời bạn dùng trình duyệt khác");
        }
    }

//    bài 1: viết hàm kiểm tra tính chẵn lẽ của một số nguyên
//    nguyên tắc mô hình 3 khối
//    input - output - process
//    input: số nguyên -> int soNguyen -> tham số của hàm
//    output: tùy yêu cầu
//      - in true/false => boolean -> kiểu dữ liệu của hàm
//      - in thông báo => void
//    process:
//      soNguyen % 2 == 0 => số chẵn
//    ngược lại => số lẻ
    public static void kiemTraChanLe(int soNguyen) {
        if(soNguyen % 2 == 0) {
            System.out.println("Số " + soNguyen + " là số chẵn");
        } else {
            System.out.println("Số " + soNguyen + " là số lẻ");
        }
    }

//    bài 2: tìm số lớn nhất trong 3 số
//    input: 3 số nguyên, int so1, int so2, int so3
//    output: số lớn nhất => kiểu dữ liệu: int
//    process: ....
    public static int soLonNhat(int so1, int so2, int so3) {
        int maximum = so1;
        if (so2 > maximum) {
            maximum = so2;
        }
        if (so3 > maximum) {
            maximum = so3;
        }
        return maximum;
    }

//    bài 3: xếp loại học lực học sinh dựa vào điểm trung bình
//    input: double diemTB
//    output: in ra học lực => void
//    process:
    public static void xepLoaiHocLuc(double diemTB) {
        if (9 <= diemTB && diemTB <= 10) {
            System.out.println("XUẤT SẮC");
        } else if (8 <= diemTB && diemTB <= 9) {
            System.out.println("GIỎI");
        } else if (6.5 <= diemTB && diemTB < 8) {
            System.out.println("KHÁ");
        } else if (5 <= diemTB && diemTB < 6.5) {
            System.out.println("TRUNG BÌNH");
        } else { //dùng cho điều kiện sau cùng
            System.out.println("YẾU");
        }
    }
}