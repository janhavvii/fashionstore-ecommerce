package fashionstore;

import fashionstore.entity.Order;
import fashionstore.entity.User;
import fashionstore.repository.OrderRepository;
import fashionstore.repository.UserRepository;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class OrderHistoryController {

    private final OrderRepository orderRepository;
    private final UserRepository userRepository;

    public OrderHistoryController(
            OrderRepository orderRepository,
            UserRepository userRepository) {

        this.orderRepository = orderRepository;
        this.userRepository = userRepository;
    }

    @GetMapping("/orders")
    public String orderHistory(
            Authentication authentication,
            Model model) {

        String email = authentication.getName();

        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        List<Order> orders =
                orderRepository.findByUserOrderByOrderDateDesc(user);

        model.addAttribute("orders", orders);

        return "orders";
    }
}