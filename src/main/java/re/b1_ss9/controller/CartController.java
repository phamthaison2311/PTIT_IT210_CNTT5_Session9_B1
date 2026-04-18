package re.b1_ss9.controller;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Controller
public class CartController {
    // API 1: Khách hàng bấm nút Thêm vào giỏ
    @PostMapping("/add-to-cart")
    public String addToCart(@RequestParam("productId") String productId, HttpSession session) {

        // 1. Lấy giỏ hàng từ Session thay vì Request
        List<String> cart = (List<String>) session.getAttribute("myCart");

        // 2. Nếu Session chưa có giỏ hàng thì tạo mới
        if (cart == null) {
            cart = new ArrayList<>();
        }

        // 3. Thêm sản phẩm vào danh sách
        cart.add(productId);

        // 4. Lưu ngược lại vào Session
        session.setAttribute("myCart", cart);

        // 5. Chuyển hướng sang trang thanh toán
        return "redirect:/checkout";
    }

    // API 2: Hiển thị trang thanh toán
    @GetMapping("/checkout")
    public String viewCheckout(HttpSession session, Model model) {

        // 1. Lấy giỏ hàng từ Session
        List<String> cart = (List<String>) session.getAttribute("myCart");

        // 2. Kiểm tra và hiển thị thông báo
        if (cart == null || cart.isEmpty()) {
            model.addAttribute("message", "Giỏ hàng của bạn đang trống!");
        } else {
            model.addAttribute("message", "Bạn có " + cart.size() + " sản phẩm.");
        }

        return "checkout-page";
    }

    @GetMapping("/products")
    public String viewProducts(Model model) {
        List<String> productList = Arrays.asList("iPhone 15", "Samsung S24", "Macbook M3");
        model.addAttribute("products", productList);
        return "product-list";
    }
}
