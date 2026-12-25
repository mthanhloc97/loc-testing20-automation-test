public class BaseTest {
//    thuộc tính chung
    String browser;
    String browserWait;

    public BaseTest() {
        System.out.println("Setup môi trường test");
        System.out.println("Setup browser");
        System.out.println("Setup browserWait");
        System.out.println("Setup driver");
        System.out.println("Kích thước màn hình");
        browser = "Chrome";
        browserWait = "60";
    }

    public void highlight(String element) {
        System.out.println("highlight: " + element);
    }

//    chụp màn hình qua mỗi step
    public void screenshot(String name) {
        System.out.println("screenshot: " + name);
    }

//    sau khi chạy xong test case phải clear môi trường
    public void tearDown() {
        System.out.println("tearDown");
    }
}
