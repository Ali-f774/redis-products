package ir.maktabsharif.redisexample.mapper;

import ir.maktabsharif.redisexample.model.AddProductDto;
import ir.maktabsharif.redisexample.model.Product;
import ir.maktabsharif.redisexample.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class ProductMapper {

    private final CategoryService categoryService;

    public AddProductDto toDto(Product product){

        return new AddProductDto(product.getId(), product.getName(), product.getPrice(), product.getStock(),product.getCategory().getId());
    }

    public Product toEntity(AddProductDto dto){
        return Product.builder()
                .id(dto.getId())
                .name(dto.getName())
                .price(dto.getPrice())
                .stock(dto.getStock())
                .category(CategoryMapper.toEntity(categoryService.findById(dto.getCategoryId())))
                .build();
    }

}
