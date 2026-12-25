public class RegisterPage {
    String taiKhoanInput; // By trong Selenium - địa chỉ thẻ trên page
    String passInput;
    String passAgainInput;
    String hoTenInput;
    String emailInput;
    String registerBtn;

    public void goToPage() {
        System.out.println("Go to Register page");
    }

    public void register (String taikhoan, String pass, String passagain, String hoten, String email) {
        System.out.println("Fill taiKhoan: " + taikhoan);
        taiKhoanInput = taikhoan;

        System.out.println("Fill password: " + pass);
        passInput = pass;

        System.out.println("Fill passAgian: " + passagain);
        passAgainInput = passagain;

        System.out.println("Fill hoten: " + hoten);
        hoTenInput = hoten;

        System.out.println("Fill email: " + email);
        emailInput = email;

        System.out.println("Click registerBtn");
    }
    public boolean checkRegisterSuccess() {
        System.out.println("Check register success");
        return true;
    }
}
