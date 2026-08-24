package fashionstore.repository;

import fashionstore.entity.Product;
import fashionstore.entity.Review;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ReviewRepository extends JpaRepository<Review, Long> {

    List<Review> findByProductOrderByReviewDateDesc(Product product);
}