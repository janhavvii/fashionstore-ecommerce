package fashionstore;

import fashionstore.entity.Category;
import fashionstore.entity.Product;
import fashionstore.repository.CategoryRepository;
import fashionstore.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataLoader {

    @Bean
    CommandLineRunner loadData(
            CategoryRepository categoryRepository,
            ProductRepository productRepository) {

        return args -> {
            if (productRepository.count() > 0) {
                return;
            }

            Category women = new Category("Women");
            Category men = new Category("Men");
            Category shoes = new Category("Shoes");
            Category accessories = new Category("Accessories");
            Category beauty = new Category("Beauty");

            women = categoryRepository.save(women);
            men = categoryRepository.save(men);
            shoes = categoryRepository.save(shoes);
            accessories = categoryRepository.save(accessories);
            beauty = categoryRepository.save(beauty);

            productRepository.save(new Product(
                    "Floral Dress",
                    "Beautiful floral dress for women.",
                    1299,
                    "floral-dress.jpg",
                    women
            ));

            productRepository.save(new Product(
                    "Denim Jeans",
                    "Stylish blue denim jeans.",
                    1599,
                    "denim-jeans.jpg",
                    women
            ));

            productRepository.save(new Product(
                    "Classic T-Shirt",
                    "Comfortable cotton classic t-shirt.",
                    799,
                    "classic-tshirt.jpg",
                    men
            ));

            productRepository.save(new Product(
                    "White Sneakers",
                    "Stylish white sneakers for everyday use.",
                    1999,
                    "white-sneakers.jpg",
                    shoes
            ));

            productRepository.save(new Product(
                    "Leather Handbag",
                    "Elegant handbag for everyday fashion.",
                    1499,
                    "handbag.jpg",
                    accessories
            ));

            productRepository.save(new Product(
                    "Crop Top",
                    "Trendy crop top for women.",
                    699,
                    "crop-top.jpg",
                    women
            ));

            productRepository.save(new Product(
                    "Matte Lipstick",
                    "Long-lasting matte lipstick.",
                    499,
                    "lipstick.jpg",
                    beauty
            ));

            productRepository.save(new Product(
                    "Stylish Sunglasses",
                    "Modern sunglasses for a stylish look.",
                    899,
                    "sunglasses.jpg",
                    accessories
            ));

            productRepository.save(new Product(
                    "Casual Shirt",
                    "Comfortable casual shirt for men.",
                    999,
                    "casual-shirt.jpg",
                    men
            ));

            productRepository.save(new Product(
                    "High Heels",
                    "Elegant high heels for special occasions.",
                    1799,
                    "high-heels.jpg",
                    shoes
            ));

            productRepository.save(new Product(
                    "Fashion Hoodie",
                    "Comfortable hoodie for casual wear.",
                    1299,
                    "hoodie.jpg",
                    men
            ));

            productRepository.save(new Product(
                    "Elegant Earrings",
                    "Beautiful earrings for a fashionable look.",
                    399,
                    "earrings.jpg",
                    accessories
            ));

            System.out.println("12 products added successfully!");

            System.out.println("Sample products added successfully!");
        };
    }
}