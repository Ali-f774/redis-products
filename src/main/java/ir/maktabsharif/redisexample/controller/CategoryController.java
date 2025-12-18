package ir.maktabsharif.redisexample.controller;

import ir.maktabsharif.redisexample.model.BaseDto;
import ir.maktabsharif.redisexample.model.Category;
import ir.maktabsharif.redisexample.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class CategoryController {

    private final CategoryService categoryService;

    @PostMapping
    public ResponseEntity<BaseDto<Category>> addCategory(@RequestBody String name){
        Category category = Category.builder()
                .name(name)
                .build();
        Category category1 = categoryService.addOrUpdate(category);
        return ResponseEntity
                .ok(BaseDto.<Category>builder().data(category1).message("successfully add").build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<BaseDto<Category>> updateCategory(@PathVariable Long id, @RequestBody String name){
        Category category = categoryService.findById(id);
        category.setName(name);
        Category category1 = categoryService.addOrUpdate(category);
        return ResponseEntity.ok(
                BaseDto.<Category>builder()
                        .data(category1)
                        .message("successfully updated")
                        .build()
        );
    }
    @GetMapping("/{id}")
    public ResponseEntity<BaseDto<Category>> getCategoryById(@PathVariable Long id){
        Category category = categoryService.findById(id);
        return ResponseEntity.ok(
                BaseDto.<Category>builder()
                        .data(category)
                        .message("this is your category")
                        .build()
        );
    }

    @GetMapping
    public ResponseEntity<BaseDto<List<Category>>> getAll(){
        return ResponseEntity.ok(
                BaseDto.<List<Category>>builder()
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
