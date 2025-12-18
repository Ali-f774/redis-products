package ir.maktabsharif.redisexample.mapper;

import ir.maktabsharif.redisexample.model.Category;
import ir.maktabsharif.redisexample.model.CategoryDto;

public class CategoryMapper {

    public static CategoryDto toDto(Category category){
        return new CategoryDto(category.getId(), category.getName());
    }
    public static Category toEntity(CategoryDto dto){
        return Category.builder()
                .id(dto.getId())
                .name(dto.getName())
                .build();
    }

}
