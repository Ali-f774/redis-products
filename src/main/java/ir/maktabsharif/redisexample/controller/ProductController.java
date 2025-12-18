package ir.maktabsharif.redisexample.controller;

import ir.maktabsharif.redisexample.model.AddProductDto;
import ir.maktabsharif.redisexample.model.BaseDto;
import ir.maktabsharif.redisexample.model.Product;
import ir.maktabsharif.redisexample.service.CategoryService;
import ir.maktabsharif.redisexample.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/product")
public class ProductController {

    private final ProductService service;
    private final CategoryService categoryService;

    @PostMapping
    public ResponseEntity<BaseDto<Product>> addProduct(@RequestBody AddProductDto dto){
        Product product = Product.builder()
                .name(dto.name())
                .price(dto.price())
                .stock(dto.stock())
                .category(categoryService.findById(dto.categoryId())).build();
        Product product1 = service.addOrUpdate(product);
        return ResponseEntity
                .ok(BaseDto.<Product>builder().data(product1).message("successfully add").build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<BaseDto<Product>> updateProduct(@PathVariable Long id,@RequestBody AddProductDto dto){
        Product product = service.findById(id);
        product.setName(dto.name());
        product.setPrice(dto.price());
        product.setStock(dto.stock());
        product.setCategory(categoryService.findById(dto.categoryId()));
        Product product1 = service.addOrUpdate(product);
        return ResponseEntity.ok(
                BaseDto.<Product>builder()
                        .data(product1)
                        .message("successfully updated")
                        .build()
        );
    }
    @GetMapping("/{id}")
    public ResponseEntity<BaseDto<Product>> getProductById(@PathVariable Long id){
        Product product = service.findById(id);
        return ResponseEntity.ok(
                BaseDto.<Product>builder()
                        .data(product)
                        .message("this is your product")
                        .build()
        );
    }

    @GetMapping
    public ResponseEntity<BaseDto<List<Product>>> getAll(){
        return ResponseEntity.ok(
                BaseDto.<List<Product>>builder()
                        .data(service.findAll())
                        .message("this is your all products")
                        .build()
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteById(@PathVariable Long id){
        service.deleteById(id);
        return ResponseEntity.ok("successfully deleted");
    }


}
