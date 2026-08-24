package fashionstore;

import fashionstore.entity.Order;
import fashionstore.entity.User;
import fashionstore.repository.OrderRepository;
import fashionstore.repository.UserRepository;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import jakarta.servlet.http.HttpSession;

import java.time.LocalDateTime;

@Controller
@RequestMapping("/order")
public class OrderController {

    private final OrderRepository orderRepository;
    private final UserRepository userRepository;

    public OrderController(
            OrderRepository orderRepository,
            UserRepository userRepository) {

        this.orderRepository = orderRepository;
        this.userRepository = userRepository;
    }

    @PostMapping("/place")
    public String placeOrder(
            @RequestParam String customerName,
            @RequestParam String phone,
            @RequestParam String address,
            @RequestParam double total,
            Authentication authentication,
            HttpSession session) {

        String email = authentication.getName();

        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        Order order = new Order();

        order.setCustomerName(customerName);
        order.setPhone(phone);
        order.setAddress(address);
        order.setTotal(total);
        order.setOrderDate(LocalDateTime.now());

        // Connect order to logged-in user
        order.setUser(user);

        orderRepository.save(order);

        // Clear cart after successful order
        session.removeAttribute("cart");

        return "order-success";
    }
}