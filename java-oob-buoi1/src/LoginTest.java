public class LoginTest extends BaseTest {

    public void testLoginSuccess() {
//        LƯU Ý: VÌ CHƯA APPLY SELENIUM
//        GỌI HÀM KHỞI TẠO CỦA CLASS CHA
        LoginTest loginTest = new LoginTest();

        LoginPage loginPage = new LoginPage();
        loginPage.goToPage();
        loginPage.login("admin","admin123");
//        screenshot là hàm của class cha
        screenshot("login success");
        System.out.println(loginPage.checkLoginSuccess());

        loginTest.tearDown();
    }
}
