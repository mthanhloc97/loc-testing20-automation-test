package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    public static void login() throws InterruptedException {
//        B1: mở trình duyệt chrome
        WebDriver driver = new ChromeDriver();
//        B2: phóng to cửa sổ trình duyệt
        driver.manage().window().maximize();
//        B3: mở trang web
        driver.get("https://demo5.cybersoft.edu.vn/");

//        B4: Tìm icon avatar
//        <img class="h-10" src="https://cdn-icons-png.flaticon.com/512/6596/6596121.png">
//        từ code HTML => lấy đc địa chỉ thẻ thông qua selenium
//        => dùng By để lưu trữ địa chỉ thẻ HTML (img)
        Thread.sleep(2000);
//        By avatar = By.xpath("//img[@src=\"https://cdn-icons-png.flaticon.com/512/6596/6596121.png\"]");
        By avatar = By.xpath("//img[@class=\"h-10\"]");
//        cần có đối tượng để tìm thẻ trên HTML đưa vào địa chỉ
//        WebElement để đại diện cho thẻ HTML
        WebElement avatarEle = driver.findElement(avatar);
        avatarEle.click();
        Thread.sleep(2000);

//        tìm nút Đăng nhập và click vào đó
//        <button class="block text-center px-5 w-full rounded py-2 text-sm text-gray-700 hover:bg-gray-300 ">Đăng nhập</button>
//        LƯU Ý: KHÔNG NÊN COPY TOÀN BỘ CÁC CLASS CSS VÌ NÓ RẤT DỄ THAY ĐỔI
//        GIẢI PHÁP THAY THẾ: TÌM THEO TEXT (NỘI DUNG)
        By loginMenu = By.xpath("//button[text()='Đăng nhập']");
        WebElement loginEle = driver.findElement(loginMenu);
        loginEle.click();
        Thread.sleep(2000);

//        Tìm element ô input email và điền vào
//        <input type="text" id="email" name="email" class="bg-gray-50 border border-gray-300 text-gray-900 text-sm rounded-lg focus:ring-blue-500 focus:border-blue-500 block w-full p-2.5 " placeholder="Vui lòng nhập tài khoản" value="">
        By emailInput = By.id("email");
        WebElement emailEle = driver.findElement(emailInput);
        emailEle.sendKeys("admin@gmail.com");
        Thread.sleep(2000);

        By passwordInput = By.id("password");
        WebElement passEle = driver.findElement(passwordInput);
        passEle.sendKeys("123456");
        Thread.sleep(2000);

        By loginBtn = By.xpath("//button[text() ='Đăng nhập' and @type='submit']");
        WebElement loginBtnEle = driver.findElement(loginBtn);
        loginBtnEle.click();
        Thread.sleep(2000);
//        vì selenium chạy rất nhanh
//        nên muốn dừng lại để xem kết quả
//        Thread.sleep()

//        Cuối cùng: tắt trình duyệt
        driver.quit();
    }

    public static void register() throws InterruptedException {
//        B1: tạo môi trường chrome
        WebDriver driver = new ChromeDriver();
//        B2: setup chrome: chỉnh maximum size màn hình
        driver.manage().window().maximize();
//        B3: mở trang web
        driver.get("https://demo5.cybersoft.edu.vn");
        Thread.sleep(2000);
//        B4: Click vào icon user
        By avatar = By.xpath("//img[@class=\"h-10\"]");
        WebElement avatarEle = driver.findElement(avatar);
        avatarEle.click();
        Thread.sleep(2000);
//        B5: Click nút Đăng ký
        By registerMenu = By.xpath("//button[text()='Đăng ký']");
        WebElement registerEle = driver.findElement(registerMenu);
        registerEle.click();
        Thread.sleep(2000);
//        B6: điền email vào ô input email

        driver.quit(); // PHẢI CÓ

    }

    public static void main(String[] args) throws InterruptedException {
//        login();
        register();
    }
}