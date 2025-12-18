package ir.maktabsharif.redisexample;

import ir.maktabsharif.redisexample.model.Category;
import ir.maktabsharif.redisexample.model.Product;
import ir.maktabsharif.redisexample.service.CategoryService;
import ir.maktabsharif.redisexample.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final ProductService service;
    private final CategoryService categoryService;

    @Override
    public void run(String... args) throws Exception {
        Category category = Category.builder().name("electronics").build();
        categoryService.addOrUpdate(category);


        service.addOrUpdate(Product.builder()
                        .name("Mobile")
                        .price(50000.0)
                        .stock(15)
                        .category(category)
                .build());
        service.addOrUpdate(Product.builder()
                        .name("Tablet")
                        .price(70000.0)
                        .stock(25)
                .category(category)
                .build());
        service.addOrUpdate(Product.builder()
                        .name("LapTop")
                        .price(100000.0)
                        .stock(10)
                .category(category)
                .build());
        service.addOrUpdate(Product.builder()
                        .name("PC")
                        .price(500000.0)
                        .stock(5)
                .category(category)
                .build());
        service.addOrUpdate(Product.builder()
                        .name("TV")
                        .price(400000.0)
                        .stock(3)
                .category(category)
                .build());
    }
}
