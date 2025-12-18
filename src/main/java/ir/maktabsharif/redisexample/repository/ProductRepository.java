package ir.maktabsharif.redisexample.repository;

import ir.maktabsharif.redisexample.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product,Long> {
}
