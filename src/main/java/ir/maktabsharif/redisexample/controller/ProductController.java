package ir.maktabsharif.redisexample.controller;

import ir.maktabsharif.redisexample.mapper.CategoryMapper;
import ir.maktabsharif.redisexample.mapper.ProductMapper;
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
    private final ProductMapper productMapper;

    @PostMapping
    public ResponseEntity<BaseDto<AddProductDto>> addProduct(@RequestBody AddProductDto dto){
        Product product = Product.builder()
                .name(dto.getName())
                .price(dto.getPrice())
                .stock(dto.getStock())
                .category(CategoryMapper.toEntity(categoryService.findById(dto.getCategoryId()))).build();
        AddProductDto product1 = service.addOrUpdate(product);
        return ResponseEntity
                .ok(BaseDto.<AddProductDto>builder().data(product1).message("successfully add").build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<BaseDto<AddProductDto>> updateProduct(@PathVariable Long id,@RequestBody AddProductDto dto){
        AddProductDto product = service.findById(id);
        product.setName(dto.getName());
        product.setPrice(dto.getPrice());
        product.setStock(dto.getStock());
        product.setCategoryId(dto.getCategoryId());
        AddProductDto product1 = service.addOrUpdate(productMapper.toEntity(product));
        return ResponseEntity.ok(
                BaseDto.<AddProductDto>builder()
                        .data(product1)
                        .message("successfully updated")
                        .build()
        );
    }
    @GetMapping("/{id}")
    public ResponseEntity<BaseDto<AddProductDto>> getProductById(@PathVariable Long id){
        AddProductDto product = service.findById(id);
        return ResponseEntity.ok(
                BaseDto.<AddProductDto>builder()
                        .data(product)
                        .message("this is your product")
                        .build()
        );
    }

    @GetMapping
    public ResponseEntity<BaseDto<List<AddProductDto>>> getAll(){
        return ResponseEntity.ok(
                BaseDto.<List<AddProductDto>>builder()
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
