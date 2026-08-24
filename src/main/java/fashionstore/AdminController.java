package fashionstore;

import fashionstore.repository.OrderRepository;
import fashionstore.repository.ProductRepository;
import fashionstore.repository.UserRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AdminController {

    private final ProductRepository productRepository;
    private final OrderRepository orderRepository;
    private final UserRepository userRepository;

    public AdminController(
            ProductRepository productRepository,
            OrderRepository orderRepository,
            UserRepository userRepository) {

        this.productRepository = productRepository;
        this.orderRepository = orderRepository;
        this.userRepository = userRepository;
    }

    @GetMapping("/admin")
    public String adminDashboard(Model model) {

        model.addAttribute(
                "productCount",
                productRepository.count()
        );

        model.addAttribute(
                "orderCount",
                orderRepository.count()
        );

        model.addAttribute(
                "userCount",
                userRepository.count()
        );

        return "admin";
    }
}