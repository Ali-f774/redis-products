package ir.maktabsharif.redisexample.controller;

import ir.maktabsharif.redisexample.mapper.CategoryMapper;
import ir.maktabsharif.redisexample.model.BaseDto;
import ir.maktabsharif.redisexample.model.Category;
import ir.maktabsharif.redisexample.model.CategoryDto;
import ir.maktabsharif.redisexample.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tools.jackson.databind.JsonNode;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/category")
public class CategoryController {

    private final CategoryService categoryService;
    private final MessageSource messageSource;

    @PostMapping
    public ResponseEntity<BaseDto<CategoryDto>> addCategory(@RequestBody JsonNode name){
        Category category = Category.builder()
                .name(String.valueOf(name.get("name")))
                .build();
        CategoryDto category1 = categoryService.addOrUpdate(category);
        return ResponseEntity
                .ok(BaseDto.<CategoryDto>builder().data(category1).message(messageSource.getMessage("success.add.category",null, LocaleContextHolder.getLocale())).build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<BaseDto<CategoryDto>> updateCategory(@PathVariable Long id, @RequestBody JsonNode name){
        CategoryDto category = categoryService.findById(id);
        category.setName(String.valueOf(name.get("name")));
        CategoryDto category1 = categoryService.addOrUpdate(CategoryMapper.toEntity(category));
        return ResponseEntity.ok(
                BaseDto.<CategoryDto>builder()
                        .data(category1)
                        .message("successfully updated")
                        .build()
        );
    }
    @GetMapping("/{id}")
    public ResponseEntity<BaseDto<CategoryDto>> getCategoryById(@PathVariable Long id){
        CategoryDto category = categoryService.findById(id);
        return ResponseEntity.ok(
                BaseDto.<CategoryDto>builder()
                        .data(category)
                        .message("this is your category")
                        .build()
        );
    }

    @GetMapping
    public ResponseEntity<BaseDto<List<CategoryDto>>> getAll(){
        return ResponseEntity.ok(
                BaseDto.<List<CategoryDto>>builder()
                        .data(categoryService.findAll())
                        .message("this is your all categories")
                        .build()
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteById(@PathVariable Long id){
        categoryService.deleteById(id);
        return ResponseEntity.ok("successfully deleted");
    }

}
